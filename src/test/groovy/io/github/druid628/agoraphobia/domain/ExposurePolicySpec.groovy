// SPDX-License-Identifier: MPL-2.0

package io.github.druid628.agoraphobia.domain

import spock.lang.Specification
import spock.lang.Unroll

class ExposurePolicySpec extends Specification {
    private final policy = new ExposurePolicy()
    private final settings = new ExposureSettings(1.0d, 60, 1.0d, 120)

    @Unroll
    def 'clock tick #time falls in the #expected exposure period'() {
        expect:
        policy.periodAt(time) == expected

        where:
        time   || expected
        0      || ExposurePeriod.DAY
        11_999 || ExposurePeriod.DAY
        12_000 || ExposurePeriod.NIGHT
        23_999 || ExposurePeriod.NIGHT
        24_000 || ExposurePeriod.DAY
        -1     || ExposurePeriod.NIGHT
    }

    def 'the current exposure period determines the interval and damage'() {
        given:
        def custom = new ExposureSettings(2.0d, 3, 0.5d, 7)

        expect:
        policy.intervalAt(time, custom) == interval
        policy.damageAt(time, custom) == damage

        where:
        time   | interval | damage
        6_000  | 3        | 2.0d
        18_000 | 7        | 0.5d
    }

    def 'settings reject negative damage and intervals below one tick'() {
        when:
        new ExposureSettings(dayDamage, dayInterval, nightDamage, nightInterval)

        then:
        thrown IllegalArgumentException

        where:
        dayDamage | dayInterval | nightDamage | nightInterval
        -1.0d     | 60          | 1.0d        | 120
        1.0d      | 0           | 1.0d        | 120
        1.0d      | 60          | -1.0d       | 120
        1.0d      | 60          | 1.0d        | 0
    }
}
