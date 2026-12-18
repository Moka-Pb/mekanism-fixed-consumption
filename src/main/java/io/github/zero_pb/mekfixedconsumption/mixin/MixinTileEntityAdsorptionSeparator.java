package io.github.zero_pb.mekfixedconsumption.mixin;

import java.util.function.IntSupplier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import fixdol.mekanismelements.common.tile.machine.TileEntityAdsorptionSeparator;

import io.github.zero_pb.mekfixedconsumption.Config;
import io.github.zero_pb.mekfixedconsumption.DeterministicUsage;

/**
 * Mekanism Elements' Adsorption Separator hard-codes a Poisson draw
 * as the cached recipe's fluid usage supplier, with a mean of 1.0
 * that upgrades never change. A constant draw of 1 therefore
 * matches the nominal total exactly.
 */
@Mixin(value = TileEntityAdsorptionSeparator.class, remap = false)
public abstract class MixinTileEntityAdsorptionSeparator {

    @ModifyArg(
            method = "createNewCachedRecipe(Lfixdol/mekanismelements/api/recipes/AdsorptionRecipe;I)Lmekanism/api/recipes/cache/CachedRecipe;",
            at = @At(value = "INVOKE", target = "Lfixdol/mekanismelements/api/recipes/cache/AdsorptionCachedRecipe;<init>(Lfixdol/mekanismelements/api/recipes/AdsorptionRecipe;Ljava/util/function/BooleanSupplier;Lmekanism/api/recipes/inputs/IInputHandler;Lmekanism/api/recipes/inputs/IInputHandler;Ljava/util/function/IntSupplier;Lmekanism/api/recipes/outputs/BoxedChemicalOutputHandler;)V"),
            index = 4,
            remap = false)
    private IntSupplier mekfixedconsumption$deterministicUsage(IntSupplier original) {
        if (!Config.MEKANISM_ELEMENTS.get()) {
            return original;
        }
        return DeterministicUsage::adsorptionDraw;
    }
}
