package io.github.zero_pb.mekfixedconsumption;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import net.minecraftforge.fml.ModList;

/**
 * Gates the addon mixins on their target mod being present. Mixins
 * for Mekanism itself always apply (Mekanism is a mandatory
 * dependency); mixins for optional addons only apply when that addon
 * is loaded, so the mod works with any subset of them installed.
 */
public class MekFixedConsumptionMixinPlugin implements IMixinConfigPlugin {

    /** Mixin class name (simple name) -> modid that must be loaded. */
    private static final Map<String, String> REQUIRED_MODS = Map.of(
            "MixinTileEntityExtraItemStackGasToItemStackFactory", "mekanism_extras",
            "MixinTileEntityExtraDissolvingFactory", "mekanism_extras",
            "MixinTileEntityItemStackGasToItemStackEMExtraFactory", "emextras",
            "MixinTileEntityEMExtraDissolvingFactory", "emextras",
            "MixinTileEntityDissolvingFactory", "mekmm",
            "MixinTileEntityChemicalDemolitionMachine", "mekanismelements",
            "MixinTileEntityRadiationIrradiator", "mekanismelements",
            "MixinTileEntityAdsorptionSeparator", "mekanismelements",
            "MixinBEAMEAdsorptionSeparator", "astral_mekanism");

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        String simpleName = mixinClassName.substring(mixinClassName.lastIndexOf('.') + 1);
        String requiredMod = REQUIRED_MODS.get(simpleName);
        return requiredMod == null || ModList.get().isLoaded(requiredMod);
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
