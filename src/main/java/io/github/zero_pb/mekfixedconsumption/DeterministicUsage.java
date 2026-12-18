package io.github.zero_pb.mekfixedconsumption;

import mekanism.common.tile.interfaces.IUpgradeTile;
import mekanism.common.tile.machine.TileEntityChemicalDissolutionChamber;
import mekanism.common.util.MekanismUtils;

/**
 * Deterministic per-tick chemical draws for machines whose cached
 * recipes take a plain usage supplier that their mod fills with a
 * Poisson draw ({@code StatUtils.inversePoisson}).
 *
 * The core is the same even-spread logic Mekanism's own deterministic
 * branch uses (TileEntityAdvancedElectricMachine): each tick draws
 * the remaining total divided by the remaining ticks, so the draws of
 * one operation always add up to exactly the nominal total. The draw
 * is computed statelessly from the machine's current operating tick
 * by replaying the distribution from tick 0, which keeps it correct
 * across world reloads mid-operation.
 *
 * What "nominal total" means differs per machine family, mirroring
 * each machine's own statistical design:
 * <ul>
 *   <li>Dissolution chamber / dissolving factories: Mekanism's
 *       {@link MekanismUtils#getBaseUsage} total (base ticks 100 for
 *       the chamber, 200 for the factories), consumed over every
 *       tick of the operation.</li>
 *   <li>Chemical Demolition Machine (Mekanism Elements): gas is
 *       consumed once, at the end of the operation, in the amount of
 *       that tick's draw. The deterministic amount is the rounded
 *       Poisson mean.</li>
 *   <li>Radiation Irradiator (Mekanism Elements): gas is consumed on
 *       every tick except the finishing one, with the mean floored
 *       at 1.0. The total is the floored mean times the number of
 *       consuming ticks, spread evenly over them.</li>
 *   <li>Adsorption Separators (Mekanism Elements / Astral
 *       Mekanism): the Poisson mean is a constant 1.0 that upgrades
 *       never change, so a constant draw of 1 is already exact.</li>
 * </ul>
 */
public final class DeterministicUsage {

    /** Base ticks of the addon dissolving factories (mekaf pattern). */
    private static final int DISSOLVING_FACTORY_BASE_TICKS = 200;

    private DeterministicUsage() {
    }

    /**
     * Amount of chemical the dissolution chamber should consume on the
     * tick that is about to run.
     */
    public static long dissolutionDraw(TileEntityChemicalDissolutionChamber tile) {
        long total = MekanismUtils.getBaseUsage(tile, TileEntityChemicalDissolutionChamber.BASE_TICKS_REQUIRED);
        return replayDraw(total, tile.getTicksRequired(), tile.getOperatingTicks());
    }

    /**
     * Amount of chemical one lane of a dissolving factory should
     * consume on the tick that is about to run.
     */
    public static long factoryDissolutionDraw(IUpgradeTile tile, int ticksRequired, int operatingTicks) {
        long total = MekanismUtils.getBaseUsage(tile, DISSOLVING_FACTORY_BASE_TICKS);
        return replayDraw(total, ticksRequired, operatingTicks);
    }

    /**
     * Amount of chemical the Chemical Demolition Machine consumes for
     * one operation. Its cached recipe reads the supplier every tick
     * but only consumes on the finishing tick, in the amount of that
     * tick's draw, so the deterministic draw is the rounded mean.
     */
    public static long demolitionDraw(IUpgradeTile tile) {
        return Math.round(MekanismUtils.getGasPerTickMeanMultiplier(tile));
    }

    /**
     * Amount of chemical the Radiation Irradiator should consume on
     * the tick that is about to run. Its cached recipe consumes on
     * every tick except the finishing one, and its mean is floored
     * at 1.0.
     */
    public static long irradiatorDraw(IUpgradeTile tile, int ticksRequired, int operatingTicks) {
        int consumingTicks = Math.max(ticksRequired - 1, 0);
        double mean = Math.max(1.0, MekanismUtils.getGasPerTickMeanMultiplier(tile));
        long total = Math.round(mean * consumingTicks);
        return replayDraw(total, consumingTicks, operatingTicks);
    }

    /**
     * Amount of fluid an Adsorption Separator should consume on the
     * tick that is about to run. Both addons hard-code the Poisson
     * mean to 1.0 and never update it for upgrades, so a constant
     * draw of 1 matches the nominal total exactly.
     */
    public static int adsorptionDraw() {
        return 1;
    }

    /**
     * Even-spread draw for {@code operatingTicks}, computed by
     * replaying the distribution from tick 0.
     */
    static long replayDraw(long total, int ticksRequired, int operatingTicks) {
        if (ticksRequired <= 0 || operatingTicks < 0 || operatingTicks >= ticksRequired) {
            return 0;
        }
        long usedSoFar = 0;
        for (int tick = 0; tick < operatingTicks; tick++) {
            usedSoFar += drawFor(total, ticksRequired, usedSoFar, tick);
        }
        return drawFor(total, ticksRequired, usedSoFar, operatingTicks);
    }

    /**
     * One tick of the even-spread distribution: mirrors the
     * deterministic branch in Mekanism's
     * TileEntityAdvancedElectricMachine.
     */
    static long drawFor(long total, int ticksRequired, long usedSoFar, int operatingTicks) {
        long baseRemaining = total - usedSoFar;
        int remainingTicks = ticksRequired - operatingTicks;
        if (remainingTicks <= 0 || baseRemaining < remainingTicks) {
            // Already used more than the remaining ticks need (upgrades
            // changed mid-operation): draw nothing this tick.
            return 0;
        }
        if (baseRemaining == remainingTicks) {
            return 1;
        }
        return Math.max(baseRemaining / remainingTicks, 0);
    }
}
