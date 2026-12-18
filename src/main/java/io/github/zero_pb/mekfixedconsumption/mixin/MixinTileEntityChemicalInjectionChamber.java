package io.github.zero_pb.mekfixedconsumption.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import mekanism.common.tile.machine.TileEntityChemicalInjectionChamber;

import io.github.zero_pb.mekfixedconsumption.Config;

/**
 * Same switch as the Purification Chamber: returning false here puts
 * the Chemical Injection Chamber on Mekanism's deterministic
 * consumption branch.
 */
@Mixin(value = TileEntityChemicalInjectionChamber.class, remap = false)
public abstract class MixinTileEntityChemicalInjectionChamber {

    @Inject(method = "useStatisticalMechanics", at = @At("HEAD"), cancellable = true, remap = false)
    private void mekfixedconsumption$deterministic(CallbackInfoReturnable<Boolean> cir) {
        if (Config.INJECTION.get()) {
            cir.setReturnValue(false);
        }
    }
}
