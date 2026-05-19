package com.linearity.industrialforegoingmobslaughterfactoryblacklisttag.mixin;

import com.buuz135.industrial.block.agriculturehusbandry.tile.MobCrusherTile;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.stream.Collector;
import java.util.stream.Stream;

import static com.linearity.industrialforegoingmobslaughterfactoryblacklisttag.IndustrialForegoingMobSlaughterFactoryBlacklistTag.MOB_CRUSHER_SHOULD_NOT_KILL;

@Mixin(MobCrusherTile.class)
public class MobCrusherMixin {
    @Redirect(
            method = "work",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/stream/Stream;collect(Ljava/util/stream/Collector;)Ljava/lang/Object;"
            ),
            remap = false
    )
    private <R,A> R IndustrialForegoingMobSlaughterFactoryBlacklistTag$redirectStreamToList(Stream<Mob> originalStream, Collector<? super Mob, A, R> collector) {
        return originalStream
                .filter(mob -> !mob.getType().is(MOB_CRUSHER_SHOULD_NOT_KILL))
                .collect(collector);
    }
}
