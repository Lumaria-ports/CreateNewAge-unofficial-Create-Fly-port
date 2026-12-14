package org.antarcticgardens.cna.client;

import com.zurrtum.create.api.behaviour.BlockEntityBehaviour;
import com.zurrtum.create.client.AllCasings;
import com.zurrtum.create.client.AllModels;
import com.zurrtum.create.client.AllPartialModels;
import com.zurrtum.create.client.catnip.render.CachedBuffers;
import com.zurrtum.create.client.catnip.render.SuperByteBuffer;
import com.zurrtum.create.client.content.decoration.encasing.EncasedCTBehaviour;
import com.zurrtum.create.client.content.kinetics.base.KineticBlockEntityRenderer;
import com.zurrtum.create.client.flywheel.lib.model.baked.PartialModel;
import com.zurrtum.create.client.foundation.block.connected.AllCTTypes;
import com.zurrtum.create.client.foundation.block.connected.CTSpriteShiftEntry;
import com.zurrtum.create.client.foundation.block.connected.CTSpriteShifter;
import com.zurrtum.create.client.foundation.block.connected.SimpleCTBehaviour;
import com.zurrtum.create.client.foundation.blockEntity.behaviour.audio.KineticAudioBehaviour;
import com.zurrtum.create.client.infrastructure.model.CTModel;
import com.zurrtum.create.client.ponder.foundation.PonderIndex;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.PictureInPictureRendererRegistry;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.antarcticgardens.cna.CNABlockEntityTypes;
import org.antarcticgardens.cna.CNABlocks;
import org.antarcticgardens.cna.client.ponder.CNAPonders;
import org.antarcticgardens.cna.content.heat.pipe.EncasedHeatPipeBlock;
import org.antarcticgardens.cna.content.motor.MotorBlockEntity;
import org.antarcticgardens.cna.registry.CNARegistry;

public class CreateNewAgeClient implements ClientModInitializer {
    private static final PartialModel BRUSH_COIL = PartialModel.of(CNARegistry.id("block/carbon_brushes/coil"));

    @Override
    public void onInitializeClient() {
        ObjModel.register();
        connectedTextures();
        renderers();
        behaviours();
        ItemTooltips.register();
        PictureInPictureRendererRegistry.register(context -> new EnergiserStepRenderer());
        PonderIndex.addPlugin(new CNAPonders());
    }

    private static CTSpriteShiftEntry shift(String name) {
        return CTSpriteShifter.getCT(AllCTTypes.OMNIDIRECTIONAL,
                CNARegistry.id("block/" + name), CNARegistry.id("block/" + name + "_connected"));
    }

    private static void casing(Block block, CTSpriteShiftEntry shift) {
        AllModels.register(block, CTModel.of(new EncasedCTBehaviour(shift)));
        AllCasings.make(block, shift);
    }

    private static void encasedPipe(Block block, CTSpriteShiftEntry shift) {
        AllModels.register(block, CTModel.of(new EncasedCTBehaviour(shift)));
        AllCasings.make(block, shift,
                (state, face) -> !state.getValue(EncasedHeatPipeBlock.getDirectionProperty(face)));
    }

    private static void connectedTextures() {
        CTSpriteShiftEntry heat = shift("heat_casing");
        CTSpriteShiftEntry reactor = shift("reactor_casing");
        casing(CNABlocks.HEAT_CASING.get(), heat);
        casing(CNABlocks.REACTOR_CASING.get(), reactor);
        encasedPipe(CNABlocks.ENCASED_HEAT_PIPE.get(), heat);
        encasedPipe(CNABlocks.REACTOR_ENCASED_HEAT_PIPE.get(), reactor);
        AllModels.register(CNABlocks.REACTOR_GLASS.get(), CTModel.of(new SimpleCTBehaviour(shift("reactor_glass"))));
        AllModels.register(CNABlocks.REDSTONE_MAGNET.get(), CTModel.of(new SimpleCTBehaviour(shift("redstone_magnet"))));
    }

    private static void motor(MotorBlockEntity be, PartsRenderer.Painter<MotorBlockEntity> painter) {
        BlockState state = painter.state().blockState;
        Direction facing = state.getValue(BlockStateProperties.FACING);
        painter.spinning(CachedBuffers.partialFacing(AllPartialModels.SHAFT_HALF, state, facing), facing.getAxis());
    }

    private static void renderers() {
        BlockEntityRendererRegistry.register(CNABlockEntityTypes.BASIC_MOTOR.get(),
                context -> new PartsRenderer<>(CreateNewAgeClient::motor));
        BlockEntityRendererRegistry.register(CNABlockEntityTypes.ADVANCED_MOTOR.get(),
                context -> new PartsRenderer<>(CreateNewAgeClient::motor));
        BlockEntityRendererRegistry.register(CNABlockEntityTypes.REINFORCED_MOTOR.get(),
                context -> new PartsRenderer<>(CreateNewAgeClient::motor));

        BlockEntityRendererRegistry.register(CNABlockEntityTypes.ENERGISER.get(),
                context -> new PartsRenderer<>((be, painter) -> {
                    painter.shaft(KineticBlockEntityRenderer.getRotationAxisOf(painter.state().blockState));
                    painter.state().beam = be.size;
                }));

        BlockEntityRendererRegistry.register(CNABlockEntityTypes.GENERATOR_COIL.get(),
                context -> new PartsRenderer<>((be, painter) -> {
                    BlockState state = painter.state().blockState;
                    painter.spinning(CachedBuffers.block(KineticBlockEntityRenderer.KINETIC_BLOCK, state),
                            KineticBlockEntityRenderer.getRotationAxisOf(state));
                }));

        BlockEntityRendererRegistry.register(CNABlockEntityTypes.CARBON_BRUSHES.get(),
                context -> new PartsRenderer<>((be, painter) -> {
                    BlockState state = painter.state().blockState;
                    Direction.Axis axis = state.getValue(BlockStateProperties.FACING).getAxis();
                    painter.shaft(axis);
                    // spin first, then tip the upright coil model onto the shaft's axis
                    SuperByteBuffer coil = CachedBuffers.partial(BRUSH_COIL, state);
                    coil.rotateCentered(KineticBlockEntityRenderer.getAngleForBe(be, be.getBlockPos(), axis),
                            Direction.get(Direction.AxisDirection.POSITIVE, axis));
                    if (axis == Direction.Axis.X) {
                        coil.rotateCentered(Mth.HALF_PI, Direction.SOUTH);
                    } else if (axis == Direction.Axis.Z) {
                        coil.rotateCentered(Mth.HALF_PI, Direction.EAST);
                    }
                    painter.turned(coil, axis, 0);
                }));

        BlockEntityRendererRegistry.register(CNABlockEntityTypes.STIRLING_ENGINE.get(),
                context -> new PartsRenderer<>((be, painter) -> {
                    Direction.Axis axis = painter.state().blockState.getValue(BlockStateProperties.AXIS);
                    painter.shaft(axis);
                    float speed = be.visualSpeed.getValue(painter.partialTicks()) * 3 / 10f;
                    float angle = (be.angle + speed * painter.partialTicks()) * Mth.DEG_TO_RAD;
                    BlockState wheel = com.zurrtum.create.AllBlocks.FLYWHEEL.defaultBlockState()
                            .setValue(BlockStateProperties.AXIS, axis);
                    SuperByteBuffer model = CachedBuffers.block(wheel);
                    model.center().scale(0.2f).uncenter();
                    painter.turned(model, axis, angle);
                }));

        BlockEntityRendererRegistry.register(CNABlockEntityTypes.ELECTRICAL_CONNECTOR.get(),
                context -> new WireRenderer<>());
        BlockEntityRendererRegistry.register(CNABlockEntityTypes.STREET_LIGHT.get(),
                context -> new WireRenderer<>());
    }

    private static void behaviours() {
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.BASIC_MOTOR.get(), be -> new Goggles.Generating<>(be, Goggles::motor));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.ADVANCED_MOTOR.get(), be -> new Goggles.Generating<>(be, Goggles::motor));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.REINFORCED_MOTOR.get(), be -> new Goggles.Generating<>(be, Goggles::motor));
        for (var type : java.util.List.of(CNABlockEntityTypes.BASIC_MOTOR, CNABlockEntityTypes.ADVANCED_MOTOR,
                CNABlockEntityTypes.REINFORCED_MOTOR)) {
            BlockEntityBehaviour.addClient(type.get(), Dials.MotorSpeed::new);
            BlockEntityBehaviour.addClient(type.get(), KineticAudioBehaviour::new);
        }
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.BASIC_MOTOR_EXTENSION.get(), Dials.StressMultiplier::new);
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.ADVANCED_MOTOR_EXTENSION.get(), Dials.StressMultiplier::new);
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.STREET_LIGHT.get(), Dials.LightLevel::new);
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.STREET_LIGHT.get(), be -> new Goggles.Plain<>(be, Goggles::streetLight));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.ELECTRICAL_CONNECTOR.get(), be -> new Goggles.Plain<>(be, Goggles::connector));

        BlockEntityBehaviour.addClient(CNABlockEntityTypes.ENERGISER.get(), be -> new Goggles.Kinetic<>(be, Goggles::energiser));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.GENERATOR_COIL.get(), be -> new Goggles.Kinetic<>(be, Goggles::coil));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.CARBON_BRUSHES.get(), be -> new Goggles.Kinetic<>(be, Goggles::brushes));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.STIRLING_ENGINE.get(), be -> new Goggles.Generating<>(be, Goggles::stirling));
        for (var type : java.util.List.of(CNABlockEntityTypes.ENERGISER, CNABlockEntityTypes.GENERATOR_COIL,
                CNABlockEntityTypes.CARBON_BRUSHES, CNABlockEntityTypes.STIRLING_ENGINE)) {
            BlockEntityBehaviour.addClient(type.get(), KineticAudioBehaviour::new);
        }

        BlockEntityBehaviour.addClient(CNABlockEntityTypes.HEATER.get(), be -> new Goggles.Plain<>(be, Goggles::heater));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.HEAT_PIPE.get(), be -> new Goggles.Plain<>(be, Goggles::pipe));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.ENCASED_HEAT_PIPE.get(), be -> new Goggles.Plain<>(be, Goggles::pipe));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.HEAT_PUMP.get(), be -> new Goggles.Plain<>(be, Goggles::pump));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.BASIC_SOLAR_HEATING_PLATE.get(), be -> new Goggles.Plain<>(be, Goggles::solar));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.ADVANCED_SOLAR_HEATING_PLATE.get(), be -> new Goggles.Plain<>(be, Goggles::solar));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.REACTOR_ROD.get(), be -> new Goggles.Plain<>(be, Goggles::rod));
        BlockEntityBehaviour.addClient(CNABlockEntityTypes.REACTOR_HEAT_VENT.get(), be -> new Goggles.Plain<>(be, Goggles::vent));
    }
}
