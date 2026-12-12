package org.antarcticgardens.cna;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.fabricmc.fabric.api.transfer.v1.item.ContainerStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import org.antarcticgardens.cna.content.electricity.connector.ElectricalConnectorBlockEntity;
import org.antarcticgardens.cna.content.electricity.generation.brushes.CarbonBrushesBlockEntity;
import org.antarcticgardens.cna.content.electricity.generation.coil.GeneratorCoilBlockEntity;
import org.antarcticgardens.cna.content.electricity.light.StreetLightBlockEntity;
import org.antarcticgardens.cna.content.energising.EnergiserBlockEntity;
import org.antarcticgardens.cna.content.heat.heater.HeaterBlockEntity;
import org.antarcticgardens.cna.content.heat.pipe.EncasedHeatPipeBlockEntity;
import org.antarcticgardens.cna.content.heat.pipe.HeatPipeBlockEntity;
import org.antarcticgardens.cna.content.heat.plate.SolarHeatingPlateBlockEntity;
import org.antarcticgardens.cna.content.heat.pump.HeatPumpBlockEntity;
import org.antarcticgardens.cna.content.heat.stirling.StirlingEngineBlockEntity;
import org.antarcticgardens.cna.content.motor.MotorBlockEntity;
import org.antarcticgardens.cna.content.motor.extension.MotorExtensionBlockEntity;
import org.antarcticgardens.cna.content.motor.extension.variants.AdvancedMotorExtensionVariant;
import org.antarcticgardens.cna.content.motor.extension.variants.BasicMotorExtensionVariant;
import org.antarcticgardens.cna.content.motor.variants.AdvancedMotorVariant;
import org.antarcticgardens.cna.content.motor.variants.BasicMotorVariant;
import org.antarcticgardens.cna.content.motor.variants.ReinforcedMotorVariant;
import org.antarcticgardens.cna.content.nuclear.reactor.fuelacceptor.ReactorFuelAcceptorBlockEntity;
import org.antarcticgardens.cna.content.nuclear.reactor.rod.ReactorRodBlockEntity;
import org.antarcticgardens.cna.content.nuclear.reactor.vent.ReactorHeatVentBlockEntity;
import org.antarcticgardens.cna.registry.CNARegistry;
import org.antarcticgardens.cna.registry.Entry;
import team.reborn.energy.api.EnergyStorage;

public class CNABlockEntityTypes {
    public static final Entry<BlockEntityType<EnergiserBlockEntity>> ENERGISER = CNARegistry.blockEntity("energiser", (pos, state) -> new EnergiserBlockEntity(CNABlockEntityTypes.ENERGISER.get(), pos, state),
            CNABlocks.BASIC_ENERGISER.get(), CNABlocks.ADVANCED_ENERGISER.get(), CNABlocks.REINFORCED_ENERGISER.get());
    public static final Entry<BlockEntityType<ElectricalConnectorBlockEntity>> ELECTRICAL_CONNECTOR = CNARegistry.blockEntity("electrical_connector", (pos, state) -> new ElectricalConnectorBlockEntity(CNABlockEntityTypes.ELECTRICAL_CONNECTOR.get(), pos, state),
            CNABlocks.ELECTRICAL_CONNECTOR.get());
    public static final Entry<BlockEntityType<GeneratorCoilBlockEntity>> GENERATOR_COIL = CNARegistry.blockEntity("generator_coil", (pos, state) -> new GeneratorCoilBlockEntity(CNABlockEntityTypes.GENERATOR_COIL.get(), pos, state),
            CNABlocks.GENERATOR_COIL.get());
    public static final Entry<BlockEntityType<CarbonBrushesBlockEntity>> CARBON_BRUSHES = CNARegistry.blockEntity("carbon_brushes", (pos, state) -> new CarbonBrushesBlockEntity(CNABlockEntityTypes.CARBON_BRUSHES.get(), pos, state),
            CNABlocks.CARBON_BRUSHES.get());
    public static final Entry<BlockEntityType<HeatPipeBlockEntity>> HEAT_PIPE = CNARegistry.blockEntity("heat_pipe", (pos, state) -> new HeatPipeBlockEntity(CNABlockEntityTypes.HEAT_PIPE.get(), pos, state),
            CNABlocks.HEAT_PIPE.get());
    public static final Entry<BlockEntityType<EncasedHeatPipeBlockEntity>> ENCASED_HEAT_PIPE = CNARegistry.blockEntity("encased_heat_pipe", (pos, state) -> new EncasedHeatPipeBlockEntity(CNABlockEntityTypes.ENCASED_HEAT_PIPE.get(), pos, state),
            CNABlocks.ENCASED_HEAT_PIPE.get(), CNABlocks.REACTOR_ENCASED_HEAT_PIPE.get());
    public static final Entry<BlockEntityType<HeatPumpBlockEntity>> HEAT_PUMP = CNARegistry.blockEntity("heat_pump", (pos, state) -> new HeatPumpBlockEntity(CNABlockEntityTypes.HEAT_PUMP.get(), pos, state),
            CNABlocks.HEAT_PUMP.get());
    public static final Entry<BlockEntityType<HeaterBlockEntity>> HEATER = CNARegistry.blockEntity("heater", (pos, state) -> new HeaterBlockEntity(CNABlockEntityTypes.HEATER.get(), pos, state),
            CNABlocks.HEATER.get());
    public static final Entry<BlockEntityType<ReactorRodBlockEntity>> REACTOR_ROD = CNARegistry.blockEntity("reactor_rod", (pos, state) -> new ReactorRodBlockEntity(CNABlockEntityTypes.REACTOR_ROD.get(), pos, state),
            CNABlocks.REACTOR_ROD.get());
    public static final Entry<BlockEntityType<ReactorFuelAcceptorBlockEntity>> REACTOR_FUEL_ACCEPTOR = CNARegistry.blockEntity("reactor_fuel_acceptor", (pos, state) -> new ReactorFuelAcceptorBlockEntity(CNABlockEntityTypes.REACTOR_FUEL_ACCEPTOR.get(), pos, state),
            CNABlocks.REACTOR_FUEL_ACCEPTOR.get());
    public static final Entry<BlockEntityType<ReactorHeatVentBlockEntity>> REACTOR_HEAT_VENT = CNARegistry.blockEntity("reactor_heat_vent", (pos, state) -> new ReactorHeatVentBlockEntity(CNABlockEntityTypes.REACTOR_HEAT_VENT.get(), pos, state),
            CNABlocks.REACTOR_HEAT_VENT.get());
    public static final Entry<BlockEntityType<StirlingEngineBlockEntity>> STIRLING_ENGINE = CNARegistry.blockEntity("stirling_engine", (pos, state) -> new StirlingEngineBlockEntity(CNABlockEntityTypes.STIRLING_ENGINE.get(), pos, state),
            CNABlocks.STIRLING_ENGINE.get());
    public static final Entry<BlockEntityType<StreetLightBlockEntity>> STREET_LIGHT = CNARegistry.blockEntity("street_light", (pos, state) -> new StreetLightBlockEntity(CNABlockEntityTypes.STREET_LIGHT.get(), pos, state),
            CNABlocks.STREET_LIGHT.get());
    public static final Entry<BlockEntityType<SolarHeatingPlateBlockEntity>> BASIC_SOLAR_HEATING_PLATE = CNARegistry.blockEntity("basic_solar_heating_plate", (pos, state) -> SolarHeatingPlateBlockEntity.createBasic(CNABlockEntityTypes.BASIC_SOLAR_HEATING_PLATE.get(), pos, state),
            CNABlocks.BASIC_SOLAR_HEATING_PLATE.get());
    public static final Entry<BlockEntityType<SolarHeatingPlateBlockEntity>> ADVANCED_SOLAR_HEATING_PLATE = CNARegistry.blockEntity("advanced_solar_heating_plate", (pos, state) -> SolarHeatingPlateBlockEntity.createAdvanced(CNABlockEntityTypes.ADVANCED_SOLAR_HEATING_PLATE.get(), pos, state),
            CNABlocks.ADVANCED_SOLAR_HEATING_PLATE.get());
    public static final Entry<BlockEntityType<MotorBlockEntity>> BASIC_MOTOR = CNARegistry.blockEntity("basic_motor", (pos, state) -> new MotorBlockEntity(CNABlockEntityTypes.BASIC_MOTOR.get(), pos, state, new BasicMotorVariant()),
            CNABlocks.BASIC_MOTOR.get());
    public static final Entry<BlockEntityType<MotorBlockEntity>> ADVANCED_MOTOR = CNARegistry.blockEntity("advanced_motor", (pos, state) -> new MotorBlockEntity(CNABlockEntityTypes.ADVANCED_MOTOR.get(), pos, state, new AdvancedMotorVariant()),
            CNABlocks.ADVANCED_MOTOR.get());
    public static final Entry<BlockEntityType<MotorBlockEntity>> REINFORCED_MOTOR = CNARegistry.blockEntity("reinforced_motor", (pos, state) -> new MotorBlockEntity(CNABlockEntityTypes.REINFORCED_MOTOR.get(), pos, state, new ReinforcedMotorVariant()),
            CNABlocks.REINFORCED_MOTOR.get());
    public static final Entry<BlockEntityType<MotorExtensionBlockEntity>> BASIC_MOTOR_EXTENSION = CNARegistry.blockEntity("basic_motor_extension", (pos, state) -> new MotorExtensionBlockEntity(CNABlockEntityTypes.BASIC_MOTOR_EXTENSION.get(), pos, state, new BasicMotorExtensionVariant()),
            CNABlocks.BASIC_MOTOR_EXTENSION.get());
    public static final Entry<BlockEntityType<MotorExtensionBlockEntity>> ADVANCED_MOTOR_EXTENSION = CNARegistry.blockEntity("advanced_motor_extension", (pos, state) -> new MotorExtensionBlockEntity(CNABlockEntityTypes.ADVANCED_MOTOR_EXTENSION.get(), pos, state, new AdvancedMotorExtensionVariant()),
            CNABlocks.ADVANCED_MOTOR_EXTENSION.get());

    public static void load() {
        ItemStorage.SIDED.registerForBlockEntity((be, side) -> ContainerStorage.of(be.container, side), REACTOR_FUEL_ACCEPTOR.get());
        EnergyStorage.SIDED.registerForBlockEntity((be, side) -> be.getEnergy(side), ENERGISER.get());
        EnergyStorage.SIDED.registerForBlockEntity((be, side) -> be.getEnergy(side), CARBON_BRUSHES.get());
        EnergyStorage.SIDED.registerForBlockEntity((be, side) -> be.getEnergy(side), ELECTRICAL_CONNECTOR.get());
        EnergyStorage.SIDED.registerForBlockEntity((be, side) -> be.getEnergy(side), STREET_LIGHT.get());
        EnergyStorage.SIDED.registerForBlockEntity((be, side) -> be.getEnergy(side), BASIC_MOTOR.get());
        EnergyStorage.SIDED.registerForBlockEntity((be, side) -> be.getEnergy(side), ADVANCED_MOTOR.get());
        EnergyStorage.SIDED.registerForBlockEntity((be, side) -> be.getEnergy(side), REINFORCED_MOTOR.get());
    }
}
