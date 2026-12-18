package io.github.zero_pb.mekfixedconsumption.mixin;

import java.util.function.LongSupplier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import fixdol.mekanismelements.common.tile.machine.TileEntityRadiationIrradiator;

import io.github.zero_pb.mekfixedconsumption.Config;
import io.github.zero_pb.mekfixedconsumption.DeterministicUsage;

/**
 * Mekanism Elements' Radiation Irradiator hard-codes a Poisson draw
 * as the cached recipe's gas usage supplier. Its cached recipe
 * consumes gas on every tick except the finishing one, and the
 * machine floors its mean at 1.0. This replaces the supplier with
 * an even-spread deterministic one over the consuming ticks.
 */
@Mixin(value = TileEntityRadiationIrradiator.class, remap = false)
public abstract class MixinTileEntityRadiationIrradiator {

    @ModifyArg(
            method = "createNewCachedRecipe(Lfixdol/mekanismelements/api/recipes/RadiationIrradiatingRecipe;I)Lmekanism/api/recipes/cache/CachedRecipe;",
            at = @At(value = "INVOKE", target = "Lfixdol/mekanismelements/api/recipes/cache/RadiationIrradiatingCachedRecipe;<init>(Lfixdol/mekanismelements/api/recipes/RadiationIrradiatingRecipe;Ljava/util/function/BooleanSupplier;Lmekanism/api/recipes/inputs/IInputHandler;Lmekanism/api/recipes/inputs/ILongInputHandler;Ljava/util/function/LongSupplier;Lmekanism/api/recipes/outputs/IOutputHandler;)V"),
            index = 4,
            remap = false)
    private LongSupplier mekfixedconsumption$deterministicUsage(LongSupplier original) {
        if (!Config.MEKANISM_ELEMENTS.get()) {
            return original;
        }
        TileEntityRadiationIrradiator tile = (TileEntityRadiationIrradiator) (Object) this;
        return () -> DeterministicUsage.irradiatorDraw(tile, tile.getTicksRequired(), tile.getOperatingTicks());
    }
}
