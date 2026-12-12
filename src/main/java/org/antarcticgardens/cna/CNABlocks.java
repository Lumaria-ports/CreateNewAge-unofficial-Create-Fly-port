package org.antarcticgardens.cna;

import com.zurrtum.create.AllBlocks;
import com.zurrtum.create.api.stress.BlockStressValues;
import com.zurrtum.create.content.decoration.encasing.CasingBlock;
import com.zurrtum.create.content.decoration.encasing.EncasingRegistry;
import com.zurrtum.create.content.processing.AssemblyOperatorBlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import org.antarcticgardens.cna.content.electricity.connector.ElectricalConnectorBlock;
import org.antarcticgardens.cna.content.electricity.generation.brushes.CarbonBrushesBlock;
import org.antarcticgardens.cna.content.electricity.generation.coil.GeneratorCoilBlock;
import org.antarcticgardens.cna.content.electricity.generation.magnet.ImplementedMagnetBlock;
import org.antarcticgardens.cna.content.electricity.light.LampPostBlock;
import org.antarcticgardens.cna.content.electricity.light.StreetLightBlock;
import org.antarcticgardens.cna.content.energising.EnergiserBlock;
import org.antarcticgardens.cna.content.energising.EnergisingBlockItem;
import org.antarcticgardens.cna.content.heat.heater.HeaterBlock;
import org.antarcticgardens.cna.content.heat.pipe.EncasedHeatPipeBlock;
import org.antarcticgardens.cna.content.heat.pipe.HeatPipeBlock;
import org.antarcticgardens.cna.content.heat.pipe.ReactorEncasedHeatPipeBlock;
import org.antarcticgardens.cna.content.heat.plate.SolarHeatingPlateBlock;
import org.antarcticgardens.cna.content.heat.pump.HeatPumpBlock;
import org.antarcticgardens.cna.content.heat.stirling.StirlingEngineBlock;
import org.antarcticgardens.cna.content.motor.MotorBlock;
import org.antarcticgardens.cna.content.motor.extension.MotorExtensionBlock;
import org.antarcticgardens.cna.content.motor.extension.variants.AdvancedMotorExtensionVariant;
import org.antarcticgardens.cna.content.motor.extension.variants.BasicMotorExtensionVariant;
import org.antarcticgardens.cna.content.motor.variants.AdvancedMotorVariant;
import org.antarcticgardens.cna.content.motor.variants.BasicMotorVariant;
import org.antarcticgardens.cna.content.motor.variants.ReinforcedMotorVariant;
import org.antarcticgardens.cna.content.nuclear.CoriumBlock;
import org.antarcticgardens.cna.content.nuclear.SolidCoriumBlock;
import org.antarcticgardens.cna.content.nuclear.reactor.ReactorCasingBlock;
import org.antarcticgardens.cna.content.nuclear.reactor.ReactorTransparentBlock;
import org.antarcticgardens.cna.content.nuclear.reactor.fuelacceptor.ReactorFuelAcceptorBlock;
import org.antarcticgardens.cna.content.nuclear.reactor.rod.ReactorRodBlock;
import org.antarcticgardens.cna.content.nuclear.reactor.vent.ReactorHeatVentBlock;
import org.antarcticgardens.cna.registry.CNARegistry;
import org.antarcticgardens.cna.registry.Entry;

public class CNABlocks {
    public static final Entry<EnergiserBlock> BASIC_ENERGISER = CNARegistry.withItem(CNARegistry.block("basic_energiser", EnergiserBlock::newBasic,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion()), EnergisingBlockItem::new);
    public static final Entry<EnergiserBlock> ADVANCED_ENERGISER = CNARegistry.withItem(CNARegistry.block("advanced_energiser", EnergiserBlock::newAdvanced,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion()), EnergisingBlockItem::new);
    public static final Entry<EnergiserBlock> REINFORCED_ENERGISER = CNARegistry.withItem(CNARegistry.block("reinforced_energiser", EnergiserBlock::newReinforced,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion()), EnergisingBlockItem::new);
    public static final Entry<ElectricalConnectorBlock> ELECTRICAL_CONNECTOR = CNARegistry.withItem(CNARegistry.block("electrical_connector", ElectricalConnectorBlock::new,
            BlockBehaviour.Properties.of().noOcclusion().strength(0.4f)));
    public static final Entry<GeneratorCoilBlock> GENERATOR_COIL = CNARegistry.withItem(CNARegistry.block("generator_coil", GeneratorCoilBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion()));
    public static final Entry<ImplementedMagnetBlock> MAGNETITE_BLOCK = CNARegistry.withItem(CNARegistry.block("magnetite_block", ImplementedMagnetBlock.simple(1),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()));
    public static final Entry<ImplementedMagnetBlock> REDSTONE_MAGNET = CNARegistry.withItem(CNARegistry.block("redstone_magnet", ImplementedMagnetBlock.simple(2),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()));
    public static final Entry<ImplementedMagnetBlock> LAYERED_MAGNET = CNARegistry.withItem(CNARegistry.block("layered_magnet", ImplementedMagnetBlock.simple(4),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()));
    public static final Entry<ImplementedMagnetBlock> FLUXUATED_MAGNETITE = CNARegistry.withItem(CNARegistry.block("fluxuated_magnetite", ImplementedMagnetBlock.simple(8),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()));
    public static final Entry<ImplementedMagnetBlock> NETHERITE_MAGNET = CNARegistry.withItem(CNARegistry.block("netherite_magnet", ImplementedMagnetBlock.simple(24),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()));
    public static final Entry<CarbonBrushesBlock> CARBON_BRUSHES = CNARegistry.withItem(CNARegistry.block("carbon_brushes", CarbonBrushesBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion()));
    public static final Entry<MotorBlock> BASIC_MOTOR = CNARegistry.withItem(CNARegistry.block("basic_motor", p -> new MotorBlock(p, () -> CNABlockEntityTypes.BASIC_MOTOR.get(), new BasicMotorVariant()),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion().strength(3.0f)));
    public static final Entry<MotorBlock> ADVANCED_MOTOR = CNARegistry.withItem(CNARegistry.block("advanced_motor", p -> new MotorBlock(p, () -> CNABlockEntityTypes.ADVANCED_MOTOR.get(), new AdvancedMotorVariant()),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion().strength(3.5f)));
    public static final Entry<MotorBlock> REINFORCED_MOTOR = CNARegistry.withItem(CNARegistry.block("reinforced_motor", p -> new MotorBlock(p, () -> CNABlockEntityTypes.REINFORCED_MOTOR.get(), new ReinforcedMotorVariant()),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion().strength(4.0f)));
    public static final Entry<MotorExtensionBlock> BASIC_MOTOR_EXTENSION = CNARegistry.withItem(CNARegistry.block("basic_motor_extension", p -> new MotorExtensionBlock(p, () -> CNABlockEntityTypes.BASIC_MOTOR_EXTENSION.get(), new BasicMotorExtensionVariant()),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion().strength(4.0f)));
    public static final Entry<MotorExtensionBlock> ADVANCED_MOTOR_EXTENSION = CNARegistry.withItem(CNARegistry.block("advanced_motor_extension", p -> new MotorExtensionBlock(p, () -> CNABlockEntityTypes.ADVANCED_MOTOR_EXTENSION.get(), new AdvancedMotorExtensionVariant()),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion().strength(4.0f)));
    public static final Entry<CasingBlock> HEAT_CASING = CNARegistry.withItem(CNARegistry.block("heat_casing", CasingBlock::new,
            BlockBehaviour.Properties.ofFullCopy(AllBlocks.ANDESITE_CASING).requiresCorrectToolForDrops().mapColor(MapColor.COLOR_GRAY).sound(SoundType.NETHERITE_BLOCK)));
    public static final Entry<HeatPipeBlock> HEAT_PIPE = CNARegistry.withItem(CNARegistry.block("heat_pipe", HeatPipeBlock::new,
            BlockBehaviour.Properties.of().noOcclusion().requiresCorrectToolForDrops().strength(1.6f)));
    public static final Entry<EncasedHeatPipeBlock> ENCASED_HEAT_PIPE = CNARegistry.block("encased_heat_pipe", p -> new EncasedHeatPipeBlock(p, HEAT_CASING::get),
            BlockBehaviour.Properties.ofFullCopy(HEAT_CASING.get()));
    public static final Entry<HeatPumpBlock> HEAT_PUMP = CNARegistry.withItem(CNARegistry.block("heat_pump", HeatPumpBlock::new,
            BlockBehaviour.Properties.of().noOcclusion().requiresCorrectToolForDrops().strength(1.6f)));
    public static final Entry<HeaterBlock> HEATER = CNARegistry.withItem(CNARegistry.block("heater", HeaterBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion().strength(2.0f)));
    public static final Entry<StirlingEngineBlock> STIRLING_ENGINE = CNARegistry.withItem(CNARegistry.block("stirling_engine", p -> new StirlingEngineBlock(p, () -> CNABlockEntityTypes.STIRLING_ENGINE.get()),
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion().strength(2.0f)));
    public static final Entry<SolidCoriumBlock> SOLID_CORIUM = CNARegistry.withItem(CNARegistry.block("solid_corium", SolidCoriumBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(50.0f)));
    public static final Entry<CoriumBlock> CORIUM = CNARegistry.withItem(CNARegistry.block("corium", CoriumBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(70.0f)));
    public static final Entry<ReactorCasingBlock> REACTOR_CASING = CNARegistry.withItem(CNARegistry.block("reactor_casing", ReactorCasingBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops()));
    public static final Entry<ReactorEncasedHeatPipeBlock> REACTOR_ENCASED_HEAT_PIPE = CNARegistry.block("reactor_encased_heat_pipe", p -> new ReactorEncasedHeatPipeBlock(p, REACTOR_CASING::get),
            BlockBehaviour.Properties.ofFullCopy(REACTOR_CASING.get()));
    public static final Entry<ReactorRodBlock> REACTOR_ROD = CNARegistry.withItem(CNARegistry.block("reactor_rod", ReactorRodBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion()));
    public static final Entry<ReactorTransparentBlock> REACTOR_GLASS = CNARegistry.withItem(CNARegistry.block("reactor_glass", ReactorTransparentBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).requiresCorrectToolForDrops().isViewBlocking((state, level, pos, box) -> false)));
    public static final Entry<ReactorFuelAcceptorBlock> REACTOR_FUEL_ACCEPTOR = CNARegistry.withItem(CNARegistry.block("reactor_fuel_acceptor", ReactorFuelAcceptorBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion()));
    public static final Entry<ReactorHeatVentBlock> REACTOR_HEAT_VENT = CNARegistry.withItem(CNARegistry.block("reactor_heat_vent", ReactorHeatVentBlock::new,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion()));
    public static final Entry<SolarHeatingPlateBlock> BASIC_SOLAR_HEATING_PLATE = CNARegistry.withItem(CNARegistry.block("basic_solar_heating_plate", SolarHeatingPlateBlock::createBasic,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion()));
    public static final Entry<SolarHeatingPlateBlock> ADVANCED_SOLAR_HEATING_PLATE = CNARegistry.withItem(CNARegistry.block("advanced_solar_heating_plate", SolarHeatingPlateBlock::createAdvanced,
            BlockBehaviour.Properties.of().requiresCorrectToolForDrops().noOcclusion()));
    public static final Entry<Block> THORIUM_ORE = CNARegistry.withItem(CNARegistry.block("thorium_ore", Block::new,
            BlockBehaviour.Properties.of().strength(3.5f).requiresCorrectToolForDrops()), AssemblyOperatorBlockItem::new);
    public static final Entry<RotatedPillarBlock> COPPER_WIRE_BLOCK = CNARegistry.withItem(CNARegistry.block("copper_wire_block", RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.COPPER)));
    public static final Entry<RotatedPillarBlock> OVERCHARGED_IRON_WIRE_BLOCK = CNARegistry.withItem(CNARegistry.block("overcharged_iron_wire_block", RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.COPPER)));
    public static final Entry<RotatedPillarBlock> OVERCHARGED_GOLDEN_WIRE_BLOCK = CNARegistry.withItem(CNARegistry.block("overcharged_golden_wire_block", RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_BLOCK).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.COPPER)));
    public static final Entry<RotatedPillarBlock> OVERCHARGED_DIAMOND_WIRE_BLOCK = CNARegistry.withItem(CNARegistry.block("overcharged_diamond_wire_block", RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.COPPER)));
    public static final Entry<StreetLightBlock> STREET_LIGHT = CNARegistry.withItem(CNARegistry.block("street_light", StreetLightBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_LAMP).lightLevel(s -> s.getValue(StreetLightBlock.LIGHT_LEVEL)).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.LANTERN)));
    public static final Entry<LampPostBlock> LAMP_POST = CNARegistry.withItem(CNARegistry.block("lamp_post", LampPostBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).sound(SoundType.NETHERITE_BLOCK).requiresCorrectToolForDrops().noOcclusion().strength(2.0f)));

    public static void load() {
        BlockStressValues.IMPACTS.register(BASIC_ENERGISER.get(), () -> 4.0);
        BlockStressValues.IMPACTS.register(ADVANCED_ENERGISER.get(), () -> 8.0);
        BlockStressValues.IMPACTS.register(REINFORCED_ENERGISER.get(), () -> 32.0);
        BlockStressValues.IMPACTS.register(GENERATOR_COIL.get(), () -> 24.0);
        BlockStressValues.CAPACITIES.register(STIRLING_ENGINE.get(), () -> 32.0);
        EncasingRegistry.addVariant(HEAT_PIPE.get(), ENCASED_HEAT_PIPE.get());
        EncasingRegistry.addVariant(HEAT_PIPE.get(), REACTOR_ENCASED_HEAT_PIPE.get());
    }
}
