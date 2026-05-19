package com.linearity.industrialforegoingmobslaughterfactoryblacklisttag.mixin;

import com.buuz135.industrial.block.agriculturehusbandry.tile.SlaughterFactoryTile;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;
import java.util.stream.Stream;

import static com.linearity.industrialforegoingmobslaughterfactoryblacklisttag.IndustrialForegoingMobSlaughterFactoryBlacklistTag.MOB_SLAUGHTER_FACTORY_SHOULD_NOT_KILL;

@Mixin(SlaughterFactoryTile.class)
public class MobSlaughterFactoryMixin {
    @Redirect(
            method = "work",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/stream/Stream;toList()Ljava/util/List;"
            ),
            remap = false
    )
    private List<Mob> IndustrialForegoingMobSlaughterFactoryBlacklistTag$redirectStreamToList(Stream<Mob> originalStream) {
        return originalStream
                .filter(mob -> !mob.getType().is(MOB_SLAUGHTER_FACTORY_SHOULD_NOT_KILL))
                .toList();
    }
}
