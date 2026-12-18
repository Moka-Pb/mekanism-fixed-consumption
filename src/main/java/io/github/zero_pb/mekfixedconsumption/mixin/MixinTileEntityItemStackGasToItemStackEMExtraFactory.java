package io.github.zero_pb.mekfixedconsumption.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import io.github.masyumero.emextras.common.tile.factory.TileEntityItemStackGasToItemStackEMExtraFactory;

import io.github.zero_pb.mekfixedconsumption.Config;

/**
 * Evolved Mekanism Extras' gas factories copy Mekanism's factory
 * pattern, including a private useStatisticalMechanics that opts
 * into the Poisson draw. Returning false switches them to their
 * built-in deterministic branch, exactly like the base factories.
 */
@Mixin(value = TileEntityItemStackGasToItemStackEMExtraFactory.class, remap = false)
public abstract class MixinTileEntityItemStackGasToItemStackEMExtraFactory {

    @Inject(method = "useStatisticalMechanics", at = @At("HEAD"), cancellable = true, remap = false)
    private void mekfixedconsumption$deterministic(CallbackInfoReturnable<Boolean> cir) {
        if (Config.EVOLVED_MEKANISM_EXTRAS.get()) {
            cir.setReturnValue(false);
        }
    }
}
