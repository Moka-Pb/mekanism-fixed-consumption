package io.github.zero_pb.mekfixedconsumption;

import net.minecraftforge.common.ForgeConfigSpec;

/**
 * Common config: one toggle per machine group. A toggle set to true
 * makes that group's chemical consumption deterministic; false keeps
 * Mekanism's semi-random Poisson draw.
 *
 * The toggles are read when a machine is placed (the consumption mode
 * is chosen in the machine's constructor), so changing them affects
 * newly placed machines; already placed machines keep their mode until
 * they are broken and placed again.
 */
public final class Config {

    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue PURIFICATION;
    public static final ForgeConfigSpec.BooleanValue INJECTION;
    public static final ForgeConfigSpec.BooleanValue DISSOLUTION;
    public static final ForgeConfigSpec.BooleanValue FACTORIES;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("deterministicConsumption");
        PURIFICATION = builder
                .comment("Purification Chamber consumes a fixed amount of oxygen per operation.")
                .define("purification", true);
        INJECTION = builder
                .comment("Chemical Injection Chamber consumes a fixed amount of hydrogen chloride per operation.")
                .define("injection", true);
        DISSOLUTION = builder
                .comment("Chemical Dissolution Chamber consumes a fixed amount of sulfuric acid per operation.")
                .define("dissolution", true);
        FACTORIES = builder
                .comment("Purifying and injecting factories consume a fixed amount of chemical per operation.")
                .define("factories", true);
        builder.pop();
        SPEC = builder.build();
    }

    private Config() {
    }
}
