// SPDX-License-Identifier: MPL-2.0

package io.github.druid628.agoraphobia.domain

import groovy.transform.CompileStatic

import java.util.concurrent.ConcurrentHashMap

@CompileStatic
final class ExposureTracker {
    private final Map<UUID, Integer> exposedTicks = new ConcurrentHashMap<>()

    ExposureTick tick(UUID playerId, boolean exposed, long dayTime,
                      ExposureSettings settings, ExposurePolicy policy) {
        if (!exposed) {
            reset(playerId)
            return new ExposureTick(0, 0.0d)
        }

        int next = exposedTicks.getOrDefault(playerId, 0) + 1
        if (next >= policy.intervalAt(dayTime, settings)) {
            exposedTicks.put(playerId, 0)
            return new ExposureTick(0, policy.damageAt(dayTime, settings))
        }

        exposedTicks.put(playerId, next)
        new ExposureTick(next, 0.0d)
    }

    int ticksFor(UUID playerId) { exposedTicks.getOrDefault(playerId, 0) }

    void reset(UUID playerId) { exposedTicks.remove(playerId) }

    void resetAll() { exposedTicks.clear() }
}
