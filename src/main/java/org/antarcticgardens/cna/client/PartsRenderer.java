package org.antarcticgardens.cna.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.zurrtum.create.client.catnip.render.CachedBuffers;
import com.zurrtum.create.client.catnip.render.SuperByteBuffer;
import com.zurrtum.create.client.catnip.render.SuperByteBufferRenderState;
import com.zurrtum.create.client.content.kinetics.base.KineticBlockEntityRenderer;
import com.zurrtum.create.client.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import com.zurrtum.create.content.kinetics.base.KineticBlockEntity;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Draws the moving parts of a kinetic block. No Flywheel visuals are registered for this mod,
 * so these draw whether or not Flywheel is in use.
 */
public class PartsRenderer<T extends KineticBlockEntity> implements BlockEntityRenderer<T, PartsRenderer.State> {
    @FunctionalInterface
    public interface Parts<T extends KineticBlockEntity> {
        void add(T be, Painter<T> painter);
    }

    public record Painter<T extends KineticBlockEntity>(T be, State state, Level level, float partialTicks) {
        /** Adds a model turning with the block's own speed. */
        public void spinning(SuperByteBuffer model, Direction.Axis axis) {
            turned(model, axis, KineticBlockEntityRenderer.getAngleForBe(be, state.blockPos, axis));
        }

        public void turned(SuperByteBuffer model, Direction.Axis axis, float radians) {
            state.parts.add(model
                    .rotateCentered(radians, Direction.get(Direction.AxisDirection.POSITIVE, axis))
                    .cardinalLighting(SmartBlockEntityRenderer.getCardinalLighting(level))
                    .light(state.lightCoords)
                    .color(KineticBlockEntityRenderer.getTintColor(be))
                    .extractRenderState());
        }

        /** Adds a whole shaft along the axis. */
        public void shaft(Direction.Axis axis) {
            spinning(CachedBuffers.block(KineticBlockEntityRenderer.KINETIC_BLOCK,
                    KineticBlockEntityRenderer.shaft(axis)), axis);
        }
    }

    public static class State extends BlockEntityRenderState {
        final List<SuperByteBufferRenderState> parts = new ArrayList<>();
        /** Width of the energiser beam below the block, 0 to 1. */
        float beam;
    }

    private final Parts<T> parts;

    public PartsRenderer(Parts<T> parts) {
        this.parts = parts;
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(T be, State state, float partialTicks, Vec3 camera, @Nullable CrumblingOverlay overlay) {
        BlockEntityRenderer.super.extractRenderState(be, state, partialTicks, camera, overlay);
        state.parts.clear();
        state.beam = 0;
        parts.add(be, new Painter<>(be, state, be.getLevel(), partialTicks));
    }

    @Override
    public void submit(State state, PoseStack matrices, SubmitNodeCollector queue, CameraRenderState camera) {
        for (SuperByteBufferRenderState part : state.parts) {
            part.submit(matrices, queue);
        }
        if (state.beam > 0) {
            float width = state.beam * 0.12f;
            float min = (1 - width) * 0.5f;
            queue.submitCustomGeometry(matrices, RenderTypes.lightning(),
                    (pose, consumer) -> box(pose, consumer, min, min + width, -1.2f, 0.1f));
        }
    }

    private static void box(PoseStack.Pose pose, VertexConsumer consumer, float a, float b, float low, float high) {
        float[][] corners = {{a, a}, {b, a}, {b, b}, {a, b}};
        for (int i = 0; i < 4; i++) {
            float[] from = corners[i];
            float[] to = corners[(i + 1) % 4];
            consumer.addVertex(pose, from[0], low, from[1]).setColor(100, 150, 200, 200);
            consumer.addVertex(pose, from[0], high, from[1]).setColor(100, 150, 200, 200);
            consumer.addVertex(pose, to[0], high, to[1]).setColor(100, 150, 200, 200);
            consumer.addVertex(pose, to[0], low, to[1]).setColor(100, 150, 200, 200);
        }
    }
}
