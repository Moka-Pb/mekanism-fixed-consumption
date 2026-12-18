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

## Config

`config/mekfixedconsumption-common.toml` has one toggle per machine group (`purification`, `injection`, `dissolution`, `factories`), all defaulting to true. A machine's mode is chosen when it is placed, so toggle changes apply to newly placed machines (break and replace existing ones, or restart the world).

## Requirements

- Minecraft 1.20.1, Forge 47+
- Mekanism 10.4.16 (the patched code layout is that of 10.4.16)

Install on both client and server (singleplayer: just the mods folder).

## License

MIT. Copyright (c) 2026 Zero_Pb.
