package io.github.zero_pb.mekfixedconsumption.mixin;

import java.util.function.LongSupplier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import io.github.masyumero.emextras.common.integration.mekaf.tile.factory.TileEntityEMExtraDissolvingFactory;

import mekanism.api.recipes.ChemicalDissolutionRecipe;

import io.github.zero_pb.mekfixedconsumption.Config;
import io.github.zero_pb.mekfixedconsumption.DeterministicUsage;

/**
 * Evolved Mekanism Extras' dissolving factories hard-code a Poisson
 * draw as the cached recipe's gas usage supplier, like the base
 * dissolution chamber. This replaces it with an even-spread
 * deterministic supplier per factory lane, so every operation
 * consumes exactly the nominal total.
 */
@Mixin(value = TileEntityEMExtraDissolvingFactory.class, remap = false)
public abstract class MixinTileEntityEMExtraDissolvingFactory {

    @ModifyArg(
            method = "createNewCachedRecipe(Lmekanism/api/recipes/ChemicalDissolutionRecipe;I)Lmekanism/api/recipes/cache/CachedRecipe;",
            at = @At(value = "INVOKE", target = "Lmekanism/api/recipes/cache/ChemicalDissolutionCachedRecipe;<init>(Lmekanism/api/recipes/ChemicalDissolutionRecipe;Ljava/util/function/BooleanSupplier;Lmekanism/api/recipes/inputs/IInputHandler;Lmekanism/api/recipes/inputs/ILongInputHandler;Ljava/util/function/LongSupplier;Lmekanism/api/recipes/outputs/BoxedChemicalOutputHandler;)V"),
            index = 4,
            remap = false)
    private LongSupplier mekfixedconsumption$deterministicUsage(LongSupplier original, ChemicalDissolutionRecipe recipe, int process) {
        if (!Config.EVOLVED_MEKANISM_EXTRAS.get()) {
            return original;
        }
        TileEntityEMExtraDissolvingFactory tile = (TileEntityEMExtraDissolvingFactory) (Object) this;
        return () -> DeterministicUsage.factoryDissolutionDraw(tile, tile.getTicksRequired(), tile.getSavedOperatingTicks(process));
    }
}
