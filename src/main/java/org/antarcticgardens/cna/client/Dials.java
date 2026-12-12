package org.antarcticgardens.cna.client;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.zurrtum.create.catnip.math.VecHelper;
import com.zurrtum.create.client.foundation.blockEntity.ValueSettingsBoard;
import com.zurrtum.create.client.foundation.blockEntity.ValueSettingsFormatter;
import com.zurrtum.create.client.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.zurrtum.create.client.foundation.blockEntity.behaviour.scrollValue.KineticScrollValueBehaviour;
import com.zurrtum.create.client.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import com.zurrtum.create.client.foundation.utility.CreateLang;
import com.zurrtum.create.foundation.blockEntity.behaviour.ValueSettings;
import com.zurrtum.create.foundation.blockEntity.behaviour.scrollValue.ServerScrollValueBehaviour;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.antarcticgardens.cna.content.electricity.light.StreetLightBlockEntity;
import org.antarcticgardens.cna.content.motor.MotorBlockEntity;
import org.antarcticgardens.cna.content.motor.extension.MotorExtensionBlockEntity;

/** The scroll-wheel value boxes. */
public final class Dials {
    public static class MotorSpeed extends KineticScrollValueBehaviour {
        public MotorSpeed(MotorBlockEntity be) {
            super(CreateLang.translateDirect("kinetics.creative_motor.rotation_speed"), be, new SidedBox(12.5, 0));
            needsWrench = true;
        }

        @Override
        public ValueSettingsBoard createBoard(Player player, BlockHitResult hitResult) {
            ImmutableList<Component> rows = ImmutableList.of(
                    Component.literal("⟳").withStyle(ChatFormatting.BOLD),
                    Component.literal("⟲").withStyle(ChatFormatting.BOLD));
            int max = behaviour.getMax();
            return new ValueSettingsBoard(label, max, Math.max(1, max / 8), rows,
                    new ValueSettingsFormatter(this::formatSettings));
        }
    }

    public static class StressMultiplier extends ScrollValueBehaviour<MotorExtensionBlockEntity, ServerScrollValueBehaviour> {
        public StressMultiplier(MotorExtensionBlockEntity be) {
            super(CreateLang.translateDirect("scroll.create_new_age.motor.stress_multiplier"), be, new SidedBox(13.5, 2));
        }

        @Override
        public ValueSettingsBoard createBoard(Player player, BlockHitResult hitResult) {
            int step = blockEntity.getVariant().getScrollStep();
            return new ValueSettingsBoard(label, behaviour.getMax() / step, 100,
                    ImmutableList.of(Component.literal("%").withStyle(ChatFormatting.BOLD)),
                    new ValueSettingsFormatter((ValueSettings settings) -> CreateLang
                            .number(Math.max(1, Math.abs(settings.value() * step)))
                            .add(CreateLang.text("%").style(ChatFormatting.BOLD))
                            .component()));
        }
    }

    public static class LightLevel extends ScrollValueBehaviour<StreetLightBlockEntity, ServerScrollValueBehaviour> {
        public LightLevel(StreetLightBlockEntity be) {
            super(CreateLang.translateDirect("create_new_age.street_light.light_level"), be, new StreetLightBox());
            needsWrench = true;
        }
    }

    /** A box on the sides of a motor, like the creative motor's. */
    static class SidedBox extends ValueBoxTransform.Sided {
        private final double depth;
        private final int pushOut;

        SidedBox(double depth, int pushOut) {
            this.depth = depth;
            this.pushOut = pushOut;
        }

        @Override
        protected Vec3 getSouthLocation() {
            return VecHelper.voxelSpace(8, 8, depth);
        }

        @Override
        public Vec3 getLocalOffset(BlockState state) {
            Direction facing = state.getValue(BlockStateProperties.FACING);
            return super.getLocalOffset(state)
                    .add(Vec3.atLowerCornerOf(facing.getUnitVec3i()).scale((pushOut - 1) / 16.0));
        }

        @Override
        public void rotate(BlockState state, PoseStack matrices) {
            super.rotate(state, matrices);
            Direction facing = state.getValue(BlockStateProperties.FACING);
            if (facing.getAxis() != Direction.Axis.Y && getSide() == Direction.UP) {
                matrices.rotate(Axis.ZP.rotationDegrees(180 - facing.toYRot()));
            }
        }

        @Override
        protected boolean isSideActive(BlockState state, Direction direction) {
            Direction facing = state.getValue(BlockStateProperties.FACING);
            if (facing.getAxis() != Direction.Axis.Y && direction == Direction.DOWN) {
                return false;
            }
            return direction.getAxis() != facing.getAxis();
        }
    }

    static class StreetLightBox extends ValueBoxTransform.Sided {
        @Override
        protected Vec3 getSouthLocation() {
            return VecHelper.voxelSpace(8, 9, 12.5);
        }

        @Override
        protected boolean isSideActive(BlockState state, Direction direction) {
            return direction.getAxis() != Direction.Axis.Y;
        }
    }

    private Dials() {
    }
}
