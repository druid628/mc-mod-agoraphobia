// SPDX-License-Identifier: MPL-2.0

package io.github.druid628.agoraphobia.domain

import spock.lang.Specification

class ExposureTrackerSpec extends Specification {
    private final tracker = new ExposureTracker()
    private final policy = new ExposurePolicy()
    private final settings = new ExposureSettings(1.0d, 60, 1.0d, 120)
    private final player = UUID.randomUUID()

    def 'at noon, damage occurs every 60 ticks of continuous exposure'() {
        when:
        def results = (1..120).collect { tracker.tick(player, true, 6_000, settings, policy) }

        then:
        results.findIndexValues { it.shouldDamage() } == [59L, 119L]
        results[59].damage() == 1.0d
    }

    def 'at midnight, the first hit occurs after 120 ticks of continuous exposure'() {
        expect:
        (1..119).every { !tracker.tick(player, true, 18_000, settings, policy).shouldDamage() }
        tracker.tick(player, true, 18_000, settings, policy).damage() == 1.0d
    }

    def 'taking shelter clears elapsed exposure before the next hit'() {
        given:
        59.times { tracker.tick(player, true, 6_000, settings, policy) }

        when:
        def covered = tracker.tick(player, false, 6_000, settings, policy)
        59.times { tracker.tick(player, true, 6_000, settings, policy) }

        then:
        covered.exposedTicks() == 0
        tracker.ticksFor(player) == 59
        tracker.tick(player, true, 6_000, settings, policy).shouldDamage()
    }

    def 'nightfall preserves elapsed exposure and applies the longer interval'() {
        given:
        59.times { tracker.tick(player, true, 11_999, settings, policy) }

        expect:
        !tracker.tick(player, true, 12_000, settings, policy).shouldDamage()
        tracker.ticksFor(player) == 60
        59.times { !tracker.tick(player, true, 12_000, settings, policy).shouldDamage() }
        tracker.tick(player, true, 12_000, settings, policy).shouldDamage()
    }

    def 'sunrise applies the shorter interval and a hit resets elapsed exposure'() {
        given:
        90.times { tracker.tick(player, true, 23_999, settings, policy) }

        expect:
        tracker.tick(player, true, 24_000, settings, policy).damage() == 1.0d
        !tracker.tick(player, true, 24_001, settings, policy).shouldDamage()
        tracker.ticksFor(player) == 1
    }

    def 'each player accumulates exposure independently'() {
        given:
        def other = UUID.randomUUID()
        59.times { tracker.tick(player, true, 6_000, settings, policy) }

        expect:
        tracker.tick(player, true, 6_000, settings, policy).shouldDamage()
        !tracker.tick(other, true, 6_000, settings, policy).shouldDamage()
        tracker.ticksFor(other) == 1
    }

    def 'a zero-damage interval resets elapsed exposure without a hit'() {
        given:
        def disabledDay = new ExposureSettings(0.0d, 2, 1.0d, 120)

        expect:
        !tracker.tick(player, true, 0, disabledDay, policy).shouldDamage()
        !tracker.tick(player, true, 0, disabledDay, policy).shouldDamage()
        tracker.ticksFor(player) == 0
    }
}
