package io.github.druid628.agoraphobia.domain

import groovy.transform.CompileStatic

@CompileStatic
record ExposureSettings(double dayDamage, int dayIntervalTicks,
                        double nightDamage, int nightIntervalTicks) {
    ExposureSettings {
        if (dayDamage < 0.0d || nightDamage < 0.0d) {
            throw new IllegalArgumentException('Damage cannot be negative')
        }
        if (dayIntervalTicks < 1 || nightIntervalTicks < 1) {
            throw new IllegalArgumentException('Intervals must be positive')
        }
    }
}
