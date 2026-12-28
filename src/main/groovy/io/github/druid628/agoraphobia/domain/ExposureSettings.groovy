// SPDX-License-Identifier: MPL-2.0

package io.github.druid628.agoraphobia.domain

import groovy.transform.CompileStatic

@CompileStatic
record ExposureSettings(double dayDamage, int dayIntervalTicks,
                        double nightDamage, int nightIntervalTicks) {
    ExposureSettings {
        if (dayDamage < 0.0d || nightDamage < 0.0d) {
            throw new IllegalArgumentException('Daytime and night-time exposure damage must be at least 0 health points.')
        }
        if (dayIntervalTicks < 1 || nightIntervalTicks < 1) {
            throw new IllegalArgumentException('Daytime and night-time exposure intervals must be at least 1 tick.')
        }
    }
}
