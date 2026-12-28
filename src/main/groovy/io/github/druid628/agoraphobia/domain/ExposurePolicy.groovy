// SPDX-License-Identifier: MPL-2.0

package io.github.druid628.agoraphobia.domain

import groovy.transform.CompileStatic

@CompileStatic
final class ExposurePolicy {
    static final long TICKS_PER_DAY = 24_000L
    static final long NIGHT_START = 12_000L

    ExposurePeriod periodAt(long dayTime) {
        long normalized = Math.floorMod(dayTime, TICKS_PER_DAY)
        normalized < NIGHT_START ? ExposurePeriod.DAY : ExposurePeriod.NIGHT
    }

    int intervalAt(long dayTime, ExposureSettings settings) {
        periodAt(dayTime) == ExposurePeriod.DAY ? settings.dayIntervalTicks() : settings.nightIntervalTicks()
    }

    double damageAt(long dayTime, ExposureSettings settings) {
        periodAt(dayTime) == ExposurePeriod.DAY ? settings.dayDamage() : settings.nightDamage()
    }
}
