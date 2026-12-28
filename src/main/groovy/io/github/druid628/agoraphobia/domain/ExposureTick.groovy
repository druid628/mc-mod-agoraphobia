// SPDX-License-Identifier: MPL-2.0

package io.github.druid628.agoraphobia.domain

import groovy.transform.CompileStatic

@CompileStatic
record ExposureTick(int exposedTicks, double damage) {
    boolean shouldDamage() { damage > 0.0d }
}
