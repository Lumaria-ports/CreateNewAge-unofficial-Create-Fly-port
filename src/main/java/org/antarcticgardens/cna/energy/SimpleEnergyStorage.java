package org.antarcticgardens.cna.energy;

import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.fabricmc.fabric.api.transfer.v1.transaction.base.SnapshotParticipant;
import team.reborn.energy.api.EnergyStorage;

public class SimpleEnergyStorage extends SnapshotParticipant<Long> implements EnergyStorage {
    private long capacity;
    private long stored = 0;
    private boolean supportsInsertion = true;
    private boolean supportsExtraction = true;
    private Runnable finalCommit = () -> {};

    public SimpleEnergyStorage(long capacity) {
        this.capacity = Math.max(0, capacity);
    }

    public SimpleEnergyStorage onFinalCommit(Runnable callback) {
        finalCommit = callback;
        return this;
    }

    public SimpleEnergyStorage setSupportsInsertion(boolean value) {
        supportsInsertion = value;
        return this;
    }

    public SimpleEnergyStorage setSupportsExtraction(boolean value) {
        supportsExtraction = value;
        return this;
    }

    public SimpleEnergyStorage setCapacity(long value) {
        capacity = value;
        stored = Math.min(stored, capacity);
        return this;
    }

    public void setStoredEnergy(long amount) {
        stored = Math.max(0, Math.min(amount, capacity));
    }

    public long getStoredEnergy() {
        return stored;
    }

    @Override
    public long getAmount() {
        return stored;
    }

    @Override
    public long getCapacity() {
        return capacity;
    }

    @Override
    public boolean supportsInsertion() {
        return supportsInsertion;
    }

    @Override
    public boolean supportsExtraction() {
        return supportsExtraction;
    }

    @Override
    public long insert(long maxAmount, TransactionContext transaction) {
        long inserted = supportsInsertion ? Math.max(0, Math.min(maxAmount, capacity - stored)) : 0;
        if (inserted > 0) {
            updateSnapshots(transaction);
            stored += inserted;
        }
        return inserted;
    }

    @Override
    public long extract(long maxAmount, TransactionContext transaction) {
        long extracted = supportsExtraction ? Math.max(0, Math.min(maxAmount, stored)) : 0;
        if (extracted > 0) {
            updateSnapshots(transaction);
            stored -= extracted;
        }
        return extracted;
    }

    /** Moves energy without the insertion rules or a transaction, for the owner of this storage. */
    public long internalInsert(long amount, boolean simulated) {
        long inserted = Math.max(0, Math.min(amount, capacity - stored));
        if (!simulated) {
            stored += inserted;
        }
        return inserted;
    }

    public long internalExtract(long amount, boolean simulated) {
        long extracted = Math.max(0, Math.min(amount, stored));
        if (!simulated) {
            stored -= extracted;
        }
        return extracted;
    }

    @Override
    protected Long createSnapshot() {
        return stored;
    }

    @Override
    protected void readSnapshot(Long snapshot) {
        stored = snapshot;
    }

    @Override
    protected void onFinalCommit() {
        finalCommit.run();
    }
}
