package io.github.zero_pb.mekfixedconsumption;

import mekanism.common.tile.machine.TileEntityChemicalDissolutionChamber;
import mekanism.common.util.MekanismUtils;

/**
 * Deterministic per-tick chemical draw for the Chemical Dissolution
 * Chamber.
 *
 * Unlike the Purification/Injection chambers, the dissolution chamber
 * has no built-in deterministic branch in Mekanism 10.4: its cached
 * recipe takes a plain {@link java.util.function.LongSupplier} that
 * Mekanism fills with a Poisson draw. This class supplies the same
 * even-spread logic Mekanism's deterministic branch uses elsewhere:
 * each tick draws the remaining total divided by the remaining ticks,
 * so the draws of one operation always add up to exactly the nominal
 * total ({@link MekanismUtils#getBaseUsage}).
 *
 * The draw is computed statelessly from the machine's current
 * operating tick by replaying the distribution from tick 0, which
 * keeps it correct across world reloads mid-operation.
 */
public final class DeterministicUsage {

    private DeterministicUsage() {
    }

    /**
     * Amount of chemical the dissolution chamber should consume on the
     * tick that is about to run.
     */
    public static long dissolutionDraw(TileEntityChemicalDissolutionChamber tile) {
        long total = MekanismUtils.getBaseUsage(tile, TileEntityChemicalDissolutionChamber.BASE_TICKS_REQUIRED);
        int ticksRequired = tile.getTicksRequired();
        int operatingTicks = tile.getOperatingTicks();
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
