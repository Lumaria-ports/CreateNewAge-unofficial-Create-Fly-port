package org.antarcticgardens.cna.content.electricity.light;

import com.zurrtum.create.api.behaviour.BlockEntityBehaviour;
import com.zurrtum.create.foundation.blockEntity.behaviour.scrollValue.ServerScrollValueBehaviour;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.antarcticgardens.cna.config.CNAConfig;
import org.antarcticgardens.cna.content.electricity.connector.AbstractElectricalConnector;
import org.antarcticgardens.cna.energy.SimpleEnergyStorage;
import org.antarcticgardens.cna.util.RunnableUtil;
import team.reborn.energy.api.EnergyStorage;

public class StreetLightBlockEntity extends AbstractElectricalConnector {
    private final SimpleEnergyStorage storage;
    private long prvEnergy = -100000;
    public ServerScrollValueBehaviour lightLevelBehaviour;

    public StreetLightBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
        storage = new SimpleEnergyStorage(CNAConfig.getServer().streetLightCapacity.get())
                .onFinalCommit(RunnableUtil.createBlockEntityUpdater(this))
                .setSupportsExtraction(false);
    }

    public EnergyStorage getEnergy(Direction side) {
        return storage;
    }

    public long getStoredEnergy() {
        return storage.getStoredEnergy();
    }

    public long getEnergyCapacity() {
        return storage.getCapacity();
    }

    @Override
    protected void read(ValueInput view, boolean clientPacket) {
        storage.setStoredEnergy(view.getLongOr("energy", 0));
        super.read(view, clientPacket);
    }

    @Override
    protected void write(ValueOutput view, boolean clientPacket) {
        view.putLong("energy", storage.getStoredEnergy());
        super.write(view, clientPacket);
    }

    @Override
    public Direction getFacing() {
        return null;
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour<?>> behaviours) {
        lightLevelBehaviour = new ServerScrollValueBehaviour(this).between(0, 15);
        lightLevelBehaviour.setValue(15);
        lightLevelBehaviour.withCallback(i -> {
            if (getLevel() != null && storage.getStoredEnergy() > 0) {
                getLevel().setBlock(getBlockPos(), getBlockState().setValue(StreetLightBlock.LIGHT_LEVEL, i), 3);
            }
        });
        behaviours.add(lightLevelBehaviour);
    }

    @Override
    protected void serverTick() {
        super.serverTick();
        if (getLevel() == null) {
            return;
        }
        long needed = (long) lightLevelBehaviour.getValue() * CNAConfig.getServer().streetLightLevelExtraction.get();
        long extracted = storage.internalExtract(needed, false);
        if (prvEnergy == storage.getStoredEnergy()) {
            return;
        }
        int light = extracted <= 0 ? 0 : lightLevelBehaviour.getValue();
        getLevel().setBlock(getBlockPos(), getBlockState().setValue(StreetLightBlock.LIGHT_LEVEL, light), 3);
        if (storage.getStoredEnergy() != prvEnergy && level.getGameTime() % 20 == 0) {
            sendData();
            prvEnergy = storage.getStoredEnergy();
        }
    }

    @Override
    public Vec3 getConnectionPoint() {
        return new Vec3(0.5f, 1 / 16f, 0.5f);
    }
}
