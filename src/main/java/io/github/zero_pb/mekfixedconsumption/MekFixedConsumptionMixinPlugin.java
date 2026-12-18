package io.github.zero_pb.mekfixedconsumption;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.LoadingModList;

/**
 * Gates the addon mixins on their target mod being present. Mixins
 * for Mekanism itself always apply (Mekanism is a mandatory
 * dependency); mixins for optional addons only apply when that addon
 * is loaded, so the mod works with any subset of them installed.
 *
 * <p>Mixin configs are prepared very early, before {@link ModList}
 * exists, so presence is checked through the loading mod list
 * (built during mod discovery) with a class-existence fallback.</p>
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
        return requiredMod == null || isModPresent(requiredMod, targetClassName);
    }

    private static boolean isModPresent(String modId, String targetClassName) {
        ModList modList = ModList.get();
        if (modList != null) {
            return modList.isLoaded(modId);
        }
        LoadingModList loadingModList = FMLLoader.getLoadingModList();
        if (loadingModList != null) {
            return loadingModList.getModFileById(modId) != null;
        }
        // Last resort (should not happen): the addon is present iff
        // its target class can be found.
        try {
            Class.forName(targetClassName, false, MekFixedConsumptionMixinPlugin.class.getClassLoader());
            return true;
        } catch (Throwable ignored) {
            return false;
        }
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
