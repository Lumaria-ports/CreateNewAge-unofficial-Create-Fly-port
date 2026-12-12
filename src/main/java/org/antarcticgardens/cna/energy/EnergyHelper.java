package org.antarcticgardens.cna.energy;

import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import team.reborn.energy.api.EnergyStorage;
import team.reborn.energy.api.EnergyStorageUtil;

public final class EnergyHelper {
    private EnergyHelper() {
    }

    /** Pushes energy from a storage into whatever accepts it around the given position. */
    public static void insertToSurrounding(EnergyStorage from, BlockPos pos, Level level, long amount, Transaction transaction) {
        long left = amount;
        for (Direction direction : Direction.values()) {
            if (left <= 0) {
                return;
            }
            EnergyStorage target = EnergyStorage.SIDED.find(level, pos.relative(direction), direction.getOpposite());
            if (target != null && target.supportsInsertion()) {
                left -= EnergyStorageUtil.move(from, target, left, transaction);
            }
        }
    }
}
