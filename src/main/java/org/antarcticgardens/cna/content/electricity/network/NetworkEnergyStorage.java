package org.antarcticgardens.cna.content.electricity.network;

import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.fabricmc.fabric.api.transfer.v1.transaction.base.SnapshotParticipant;
import org.antarcticgardens.cna.content.electricity.connector.AbstractElectricalConnector;
import team.reborn.energy.api.EnergyStorage;

/** Energy pushed in here is spread over the wire network. Targets roll themselves back on abort. */
public class NetworkEnergyStorage extends SnapshotParticipant<NetworkPathConductivityContext> implements EnergyStorage {
    private final AbstractElectricalConnector connector;
    private ElectricalNetwork network;

    public NetworkEnergyStorage(AbstractElectricalConnector connector, ElectricalNetwork network) {
        this.connector = connector;
        this.network = network;
    }

    public ElectricalNetwork getNetwork() {
        return network;
    }

    public void setNetwork(ElectricalNetwork network) {
        this.network = network;
    }

    @Override
    public long insert(long maxAmount, TransactionContext transaction) {
        if (network == null) {
            return 0;
        }
        updateSnapshots(transaction);
        return network.insert(connector, maxAmount, transaction);
    }

    @Override
    public long extract(long maxAmount, TransactionContext transaction) {
        return 0;
    }

    @Override
    public boolean supportsExtraction() {
        return false;
    }

    @Override
    public long getAmount() {
        return 0;
    }

    @Override
    public long getCapacity() {
        return Long.MAX_VALUE;
    }

    @Override
    protected NetworkPathConductivityContext createSnapshot() {
        return new NetworkPathConductivityContext(network.getPathManager().getConductivityContext());
    }

    @Override
    protected void readSnapshot(NetworkPathConductivityContext snapshot) {
        network.getPathManager().setConductivityContext(snapshot);
    }
}
