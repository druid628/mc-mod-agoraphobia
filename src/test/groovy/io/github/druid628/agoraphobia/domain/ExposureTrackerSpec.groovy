package io.github.druid628.agoraphobia.domain

import spock.lang.Specification

class ExposureTrackerSpec extends Specification {
    private final tracker = new ExposureTracker()
    private final policy = new ExposurePolicy()
    private final settings = new ExposureSettings(1.0d, 60, 1.0d, 120)
    private final player = UUID.randomUUID()

    def 'noon damage starts on tick 60 and repeats'() {
        when:
        def results = (1..120).collect { tracker.tick(player, true, 6_000, settings, policy) }

        then:
        results.findIndexValues { it.shouldDamage() } == [59L, 119L]
        results[59].damage() == 1.0d
    }

    def 'midnight damage starts on tick 120'() {
        expect:
        (1..119).every { !tracker.tick(player, true, 18_000, settings, policy).shouldDamage() }
        tracker.tick(player, true, 18_000, settings, policy).damage() == 1.0d
    }

    def 'cover immediately clears progress and leaving starts fresh'() {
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

    def 'day-night transition retains progress and uses current interval'() {
        given:
        59.times { tracker.tick(player, true, 11_999, settings, policy) }

        expect:
        !tracker.tick(player, true, 12_000, settings, policy).shouldDamage()
        tracker.ticksFor(player) == 60
        59.times { !tracker.tick(player, true, 12_000, settings, policy).shouldDamage() }
        tracker.tick(player, true, 12_000, settings, policy).shouldDamage()
    }

    def 'sunrise applies the shorter interval immediately and resets progress'() {
        given:
        90.times { tracker.tick(player, true, 23_999, settings, policy) }

        expect:
        tracker.tick(player, true, 24_000, settings, policy).damage() == 1.0d
        !tracker.tick(player, true, 24_001, settings, policy).shouldDamage()
        tracker.ticksFor(player) == 1
    }

    def 'players have independent histories'() {
        given:
        def other = UUID.randomUUID()
        59.times { tracker.tick(player, true, 6_000, settings, policy) }

        expect:
        tracker.tick(player, true, 6_000, settings, policy).shouldDamage()
        !tracker.tick(other, true, 6_000, settings, policy).shouldDamage()
        tracker.ticksFor(other) == 1
    }

    def 'zero damage still resets the completed interval without damage'() {
        given:
        def disabledDay = new ExposureSettings(0.0d, 2, 1.0d, 120)

        expect:
        !tracker.tick(player, true, 0, disabledDay, policy).shouldDamage()
        !tracker.tick(player, true, 0, disabledDay, policy).shouldDamage()
        tracker.ticksFor(player) == 0
    }
}
