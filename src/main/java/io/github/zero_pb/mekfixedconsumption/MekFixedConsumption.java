package io.github.zero_pb.mekfixedconsumption;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

/**
 * Mekanism Fixed Consumption.
 *
 * Mekanism 10.4 (1.20.1) draws the chemical usage of the Purification
 * Chamber, Chemical Injection Chamber and Chemical Dissolution Chamber
 * from a Poisson distribution every tick, so the amount consumed per
 * operation varies from run to run. Later Mekanism versions gained a
 * "randomizedConsumption" config for this; 10.4 does not have it.
 *
 * This addon switches those machines (and the purifying/injecting
 * factories) to the deterministic consumption path Mekanism already
 * contains: the total usage of an operation is spread evenly over its
 * ticks, so every operation consumes exactly the nominal amount.
 */
@Mod(MekFixedConsumption.MOD_ID)
public class MekFixedConsumption {

    public static final String MOD_ID = "mekfixedconsumption";

    public MekFixedConsumption() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
