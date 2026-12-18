package io.github.zero_pb.mekfixedconsumption.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import mekanism.common.tile.machine.TileEntityPurificationChamber;

import io.github.zero_pb.mekfixedconsumption.Config;

/**
 * The Purification Chamber opts into Mekanism's statistical
 * (Poisson) chemical consumption by returning true here. Returning
 * false switches it to the deterministic branch already present in
 * TileEntityAdvancedElectricMachine.
 */
@Mixin(value = TileEntityPurificationChamber.class, remap = false)
public abstract class MixinTileEntityPurificationChamber {

    @Inject(method = "useStatisticalMechanics", at = @At("HEAD"), cancellable = true, remap = false)
    private void mekfixedconsumption$deterministic(CallbackInfoReturnable<Boolean> cir) {
        if (Config.PURIFICATION.get()) {
            cir.setReturnValue(false);
        }
    }
}
