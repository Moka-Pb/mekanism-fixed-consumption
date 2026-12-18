package io.github.zero_pb.mekfixedconsumption.mixin;

import java.util.function.LongSupplier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import mekanism.common.tile.machine.TileEntityChemicalDissolutionChamber;

import io.github.zero_pb.mekfixedconsumption.Config;
import io.github.zero_pb.mekfixedconsumption.DeterministicUsage;

/**
 * The Chemical Dissolution Chamber has no deterministic branch in
 * Mekanism 10.4: createNewCachedRecipe hard-codes a Poisson draw as
 * the cached recipe's gas usage supplier. This replaces that supplier
 * with an even-spread deterministic one, so every operation consumes
 * exactly the nominal total.
 */
@Mixin(value = TileEntityChemicalDissolutionChamber.class, remap = false)
public abstract class MixinTileEntityChemicalDissolutionChamber {

    @ModifyArg(
            method = "createNewCachedRecipe(Lmekanism/api/recipes/ChemicalDissolutionRecipe;I)Lmekanism/api/recipes/cache/CachedRecipe;",
            at = @At(value = "INVOKE", target = "Lmekanism/api/recipes/cache/ChemicalDissolutionCachedRecipe;<init>(Lmekanism/api/recipes/ChemicalDissolutionRecipe;Ljava/util/function/BooleanSupplier;Lmekanism/api/recipes/inputs/IInputHandler;Lmekanism/api/recipes/inputs/ILongInputHandler;Ljava/util/function/LongSupplier;Lmekanism/api/recipes/outputs/BoxedChemicalOutputHandler;)V"),
            index = 4,
            remap = false)
    private LongSupplier mekfixedconsumption$deterministicUsage(LongSupplier original) {
        if (!Config.DISSOLUTION.get()) {
            return original;
        }
        TileEntityChemicalDissolutionChamber tile = (TileEntityChemicalDissolutionChamber) (Object) this;
        return () -> DeterministicUsage.dissolutionDraw(tile);
    }
}
