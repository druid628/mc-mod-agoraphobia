// SPDX-License-Identifier: MPL-2.0

package io.github.druid628.agoraphobia

import groovy.transform.CompileStatic
import io.github.druid628.agoraphobia.domain.*
import net.minecraft.core.BlockPos
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.server.level.ServerLevel
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.damagesource.DamageSource
import net.minecraft.world.damagesource.DamageType
import net.minecraft.world.level.Level
import net.minecraft.world.level.levelgen.Heightmap
import net.minecraft.world.level.block.state.BlockState
import net.minecraftforge.common.ForgeConfigSpec
import net.minecraftforge.event.TickEvent
import net.minecraftforge.event.entity.player.PlayerEvent
import net.minecraftforge.event.server.ServerStoppedEvent
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.config.ModConfig
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext

@Mod('agoraphobia')
@CompileStatic
final class Agoraphobia {
    private static final ResourceKey<DamageType> EXPOSURE = ResourceKey.create(
        Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath('agoraphobia', 'exposure'))

    private final ExposureTracker tracker = new ExposureTracker()
    private final ExposurePolicy policy = new ExposurePolicy()
    private final ForgeConfigSpec.DoubleValue dayDamage
    private final ForgeConfigSpec.IntValue dayInterval
    private final ForgeConfigSpec.DoubleValue nightDamage
    private final ForgeConfigSpec.IntValue nightInterval

    Agoraphobia(FMLJavaModLoadingContext context) {
        def builder = new ForgeConfigSpec.Builder()
        builder.push('exposure')
        dayDamage = builder.comment('Health points lost per exposure hit during the day. Set to 0 to disable daytime damage.').defineInRange('dayDamage', 1d, 0d, 100d)
        dayInterval = builder.comment('Continuous exposure ticks required for a hit during the day.').defineInRange('dayIntervalTicks', 60, 1, Integer.MAX_VALUE)
        nightDamage = builder.comment('Health points lost per exposure hit at night. Set to 0 to disable night-time damage.').defineInRange('nightDamage', 1d, 0d, 100d)
        nightInterval = builder.comment('Continuous exposure ticks required for a hit at night.').defineInRange('nightIntervalTicks', 120, 1, Integer.MAX_VALUE)
        builder.pop()
        context.registerConfig(ModConfig.Type.SERVER, builder.build())
        TickEvent.PlayerTickEvent.Post.BUS.addListener(this::tick)
        PlayerEvent.PlayerLoggedOutEvent.BUS.addListener((PlayerEvent.PlayerLoggedOutEvent e) -> tracker.reset(e.getEntity().getUUID()))
        PlayerEvent.PlayerRespawnEvent.BUS.addListener((PlayerEvent.PlayerRespawnEvent e) -> tracker.reset(e.getEntity().getUUID()))
        PlayerEvent.PlayerChangedDimensionEvent.BUS.addListener((PlayerEvent.PlayerChangedDimensionEvent e) -> tracker.reset(e.getEntity().getUUID()))
        ServerStoppedEvent.BUS.addListener((ServerStoppedEvent e) -> tracker.resetAll())
    }

    private void tick(TickEvent.PlayerTickEvent.Post event) {
        if (!(event.player() instanceof ServerPlayer)) return
        ServerPlayer player = (ServerPlayer) event.player()
        ServerLevel level = player.level()
        if (!player.isAlive() || player.isCreative() || player.isSpectator() ||
            level.dimension() != Level.OVERWORLD || !level.hasChunkAt(player.blockPosition()) ||
            sheltered(level, player)) {
            tracker.reset(player.getUUID())
            return
        }
        def settings = new ExposureSettings(dayDamage.get(), dayInterval.get(), nightDamage.get(), nightInterval.get())
        def clock = level.dimensionType().defaultClock().orElseThrow()
        long time = level.getServer().clockManager().getInstance(clock).totalTicks()
        def result = tracker.tick(player.getUUID(), true, time, settings, policy)
        if (result.shouldDamage()) {
            def type = level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(EXPOSURE)
            player.hurtServer(level, new DamageSource(type), (float) result.damage())
        }
    }

    private static boolean sheltered(ServerLevel level, ServerPlayer player) {
        BlockPos eye = BlockPos.containing(player.getX(), player.getEyeY(), player.getZ())
        def pos = new BlockPos.MutableBlockPos()
        // The heightmap bounds the scan. The block state determines whether glass, leaves, or a partial block provides shelter.
        int top = level.getHeight(Heightmap.Types.WORLD_SURFACE, eye.getX(), eye.getZ()) - 1
        for (int y = Math.max(eye.getY() + 1, level.getMinY()); y <= top; y++) {
            pos.set(eye.getX(), y, eye.getZ())
            BlockState state = level.getBlockState(pos)
            if (!state.isAir() && !state.liquid() && !state.canBeReplaced() &&
                !state.getCollisionShape(level, pos).isEmpty()) return true
        }
        return false
    }
}
