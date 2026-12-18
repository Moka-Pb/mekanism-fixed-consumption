# Mekanism Fixed Consumption

A small Mekanism addon for Minecraft 1.20.1 (Forge) that makes chemical consumption deterministic.

## What it does

In Mekanism 10.4, the Purification Chamber, Chemical Injection Chamber and Chemical Dissolution Chamber draw their chemical usage from a Poisson distribution every tick, so the amount consumed per operation varies (a Purification Chamber averages about 180 mB of oxygen per item instead of the nominal 200 mB, and any single operation can land noticeably above or below that). Later Mekanism versions added a `randomizedConsumption` config for this, but 10.4 does not have it.

This addon switches those machines — and the purifying/injecting factories — to fixed consumption: each operation consumes exactly the nominal amount, spread evenly over its ticks.

- Purification Chamber: exactly 200 mB oxygen per item (at equal speed/chemical upgrades)
- Chemical Injection Chamber: exactly 200 mB hydrogen chloride per item
- Chemical Dissolution Chamber: exactly 100 mB sulfuric acid per ore

Speed and Chemical upgrades still apply exactly as in Mekanism: the per-operation total is `round(base × 10^((speed − chemical) / 8))`, so with equal Speed and Chemical upgrades the totals above hold at any speed. Because the random draw averages slightly below nominal, fixed consumption uses a little more chemical on average — in exchange, production lines can be balanced exactly.

One side effect matches Mekanism's own deterministic branch: with fixed consumption on, chemical can be extracted from the Purification/Injection chamber tanks by pipes.

## Addon machines

When the following addons are installed, their chemical-consuming machines are covered as well (each group has its own config toggle):

- **Mekanism Extras** — purifying/injecting factories (exactly 200 mB per item at equal upgrades) and dissolving factories (exactly 200 mB per ore per lane)
- **Evolved Mekanism Extras** — same factory coverage
- **Mekanism: More Machine** — dissolving factories (exactly 200 mB per ore per lane)
- **Mekanism Elements** — Chemical Demolition Machine (fixed amount per operation: the rounded mean, e.g. 1 mB at no upgrades, 10 mB at 8/8), Radiation Irradiator (fixed total per operation with its mean floored at 1.0, e.g. 24 mB at no upgrades), Adsorption Separator (exactly the recipe fluid amount per tick)
- **Astral Mekanism** — Adsorption Separator (exactly the recipe fluid amount per tick)

Coverage was verified against Mekanism Extras 1.5.0, Evolved Mekanism Extras 1.5.0-fix1, Mekanism: More Machine 1.2.1, Mekanism Elements 3.0.1 and Astral Mekanism 1.8.4 (the versions in Extraordinary Energy: Modern). The addon mixins only apply when their mod is present, so the mod works with any subset installed.

## Config

`config/mekfixedconsumption-common.toml` has one toggle per machine group (`purification`, `injection`, `dissolution`, `factories`, `mekanismExtras`, `evolvedMekanismExtras`, `mekanismMoreMachine`, `mekanismElements`, `astralMekanism`), all defaulting to true. For the Purification/Injection chambers and the gas factories, a machine's mode is chosen when it is placed, so toggle changes apply to newly placed machines (break and replace existing ones). The dissolution chamber, dissolving factories and the Elements/Astral machines follow the toggle immediately.

## Requirements

- Minecraft 1.20.1, Forge 47+
- Mekanism 10.4.16 (the patched code layout is that of 10.4.16)

Install on both client and server (singleplayer: just the mods folder).

## License

MIT. Copyright (c) 2026 Zero_Pb.
