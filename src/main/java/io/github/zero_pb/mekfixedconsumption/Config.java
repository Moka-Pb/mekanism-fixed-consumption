package io.github.zero_pb.mekfixedconsumption;

import net.minecraftforge.common.ForgeConfigSpec;

/**
 * Common config: one toggle per machine group. A toggle set to true
 * makes that group's chemical consumption deterministic; false keeps
 * the semi-random Poisson draw.
 *
 * For machines whose consumption mode is chosen in the constructor
 * (Purification/Injection chambers and the gas factories), changing a
 * toggle affects newly placed machines; already placed machines keep
 * their mode until they are broken and placed again. Machines whose
 * usage supplier is replaced per operation (dissolution chamber,
 * dissolving factories, Mekanism Elements and Astral Mekanism
 * machines) follow the toggle immediately.
 */
public final class Config {

    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue PURIFICATION;
    public static final ForgeConfigSpec.BooleanValue INJECTION;
    public static final ForgeConfigSpec.BooleanValue DISSOLUTION;
    public static final ForgeConfigSpec.BooleanValue FACTORIES;
    public static final ForgeConfigSpec.BooleanValue MEKANISM_EXTRAS;
    public static final ForgeConfigSpec.BooleanValue EVOLVED_MEKANISM_EXTRAS;
    public static final ForgeConfigSpec.BooleanValue MEKANISM_MORE_MACHINE;
    public static final ForgeConfigSpec.BooleanValue MEKANISM_ELEMENTS;
    public static final ForgeConfigSpec.BooleanValue ASTRAL_MEKANISM;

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
        MEKANISM_EXTRAS = builder
                .comment("Mekanism Extras gas factories and dissolving factories consume a fixed amount of chemical per operation.")
                .define("mekanismExtras", true);
        EVOLVED_MEKANISM_EXTRAS = builder
                .comment("Evolved Mekanism Extras gas factories and dissolving factories consume a fixed amount of chemical per operation.")
                .define("evolvedMekanismExtras", true);
        MEKANISM_MORE_MACHINE = builder
                .comment("Mekanism: More Machine dissolving factories consume a fixed amount of chemical per operation.")
                .define("mekanismMoreMachine", true);
        MEKANISM_ELEMENTS = builder
                .comment("Mekanism Elements machines (Chemical Demolition Machine, Radiation Irradiator, Adsorption Separator) consume a fixed amount of chemical per operation.")
                .define("mekanismElements", true);
        ASTRAL_MEKANISM = builder
                .comment("Astral Mekanism's Adsorption Separator consumes a fixed amount of fluid per operation.")
                .define("astralMekanism", true);
        builder.pop();
        SPEC = builder.build();
    }

    private Config() {
    }
}
