package io.github.zero_pb.mekfixedconsumption.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import mekanism.common.tile.factory.TileEntityItemStackGasToItemStackFactory;

import io.github.zero_pb.mekfixedconsumption.Config;

/**
 * Purifying and injecting factories carry their own copy of the
 * statistical-mechanics switch; returning false puts them on the
 * deterministic branch.
 */
@Mixin(value = TileEntityItemStackGasToItemStackFactory.class, remap = false)
public abstract class MixinTileEntityItemStackGasToItemStackFactory {

    @Inject(method = "useStatisticalMechanics", at = @At("HEAD"), cancellable = true, remap = false)
    private void mekfixedconsumption$deterministic(CallbackInfoReturnable<Boolean> cir) {
        if (Config.FACTORIES.get()) {
            cir.setReturnValue(false);
        }
    }
}
