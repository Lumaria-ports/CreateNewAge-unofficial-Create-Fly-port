package org.antarcticgardens.cna.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.antarcticgardens.cna.config.CNAConfig;
import org.antarcticgardens.cna.content.electricity.connector.AbstractElectricalConnector;
import org.antarcticgardens.cna.content.electricity.wire.ElectricWireItem;
import org.antarcticgardens.cna.registry.CNARegistry;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

/** Sagging wires between connectors, plus the preview wire while one is being placed. */
public class WireRenderer<T extends AbstractElectricalConnector> implements BlockEntityRenderer<T, WireRenderer.State> {
    private static final float SAG = 0.9f;
    private static final Vector3f UP = new Vector3f(0, 1, 0);

    public static class State extends BlockEntityRenderState {
        final List<Wire> wires = new ArrayList<>();
    }

    /** One wire in block-local coordinates, with a light value per section. */
    record Wire(Identifier texture, Vector3f start, Vector3f direction, Vector3f up, float length, int[] light) {
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(T be, State state, float partialTicks, Vec3 camera, @Nullable CrumblingOverlay overlay) {
        BlockEntityRenderer.super.extractRenderState(be, state, partialTicks, camera, overlay);
        state.wires.clear();
        Level level = be.getLevel();
        BlockPos pos = be.getBlockPos();
        be.getConnectorPositions().forEach((end, type) -> {
            // each wire is drawn by one of its two ends
            if (pos.compareTo(end) < 0 && level.getBlockEntity(end) instanceof AbstractElectricalConnector other) {
                add(state, level, pos, be.getConnectionPoint().add(Vec3.atLowerCornerOf(pos)),
                        other.getConnectionPoint().add(Vec3.atLowerCornerOf(end)), type.getTextureLocation());
            }
        });
        preview(be, state, partialTicks, camera);
    }

    private void preview(T be, State state, float partialTicks, Vec3 eye) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || !minecraft.options.getCameraType().isFirstPerson()) {
            return;
        }
        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof ElectricWireItem)) {
            stack = player.getOffhandItem();
        }
        if (!(stack.getItem() instanceof ElectricWireItem wire)) {
            return;
        }
        BlockPos bound = wire.getBoundConnector(stack);
        if (bound == null || !bound.equals(be.getBlockPos())) {
            return;
        }
        Vec3 view = player.getViewVector(partialTicks);
        Vec3 start = be.getConnectionPoint().add(Vec3.atLowerCornerOf(bound));
        Vec3 end = eye.add(view.scale(player.blockInteractionRange()));
        if (minecraft.hitResult instanceof BlockHitResult hit) {
            BlockEntity target = player.level().getBlockEntity(hit.getBlockPos());
            if (target == be) {
                return;
            }
            if (target instanceof AbstractElectricalConnector other) {
                if (other.isConnected(bound)) {
                    return;
                }
                end = other.getConnectionPoint().add(Vec3.atLowerCornerOf(hit.getBlockPos()));
            } else {
                Vec3 surface = hit.getLocation().subtract(view.scale(0.1));
                if (eye.distanceToSqr(end) > eye.distanceToSqr(surface)) {
                    end = surface;
                }
            }
        }
        int max = CNAConfig.getServer().maxWireLength.get();
        double distance = end.distanceToSqr(start);
        if (distance > (double) max * max * 4) {
            return;
        }
        Identifier texture = distance >= (double) max * max
                ? CNARegistry.id("textures/wire/red.png")
                : wire.getWireType().getTextureLocation();
        add(state, be.getLevel(), be.getBlockPos(), start, end, texture);
    }

    private void add(State state, Level level, BlockPos origin, Vec3 from, Vec3 to, Identifier texture) {
        Vector3f direction = to.subtract(from).toVector3f();
        float length = direction.length();
        if (length < 1.0e-4f) {
            return;
        }
        direction.div(length);
        Vector3f right = new Vector3f(direction).cross(UP);
        Vector3f up = right.equals(new Vector3f(0), 0.01f) ? new Vector3f(1, 0, 0) : right.cross(direction).normalize();
        float perMeter = CNAConfig.getClient().wireSectionsPerMeter.get();
        int sections = Math.max(1, Mth.ceil(length * perMeter));
        sections = Math.min(sections, Mth.ceil(CNAConfig.getServer().maxWireLength.get() * 4 * perMeter));
        int[] light = new int[sections];
        for (int i = 0; i < sections; i++) {
            float along = length * (i + 1) / sections;
            BlockPos at = BlockPos.containing(from.add(direction.x * along, direction.y * along, direction.z * along));
            light[i] = LightCoordsUtil.pack(level.getBrightness(LightLayer.BLOCK, at), level.getBrightness(LightLayer.SKY, at));
        }
        Vector3f start = from.subtract(Vec3.atLowerCornerOf(origin)).toVector3f();
        state.wires.add(new Wire(texture, start, direction, up, length, light));
    }

    private static float sag(int section, int sections, float length, float scale) {
        double a = length / CNAConfig.getServer().maxWireLength.get() * SAG;
        double x = (double) section / sections * 2 - 1;
        return (float) ((Math.cosh(x) - Math.cosh(1)) * a) * scale;
    }

    @Override
    public void submit(State state, PoseStack matrices, SubmitNodeCollector queue, CameraRenderState camera) {
        float half = CNAConfig.getClient().wireThickness.get().floatValue() / 2;
        for (Wire wire : state.wires) {
            matrices.pushPose();
            matrices.translate(wire.start.x, wire.start.y, wire.start.z);
            matrices.last().pose().mul(new Matrix4f().rotateTowards(wire.direction, wire.up));
            queue.submitCustomGeometry(matrices, RenderTypes.entityCutout(wire.texture),
                    (pose, consumer) -> draw(wire, half, pose, consumer));
            matrices.popPose();
        }
    }

    private static void draw(Wire wire, float half, PoseStack.Pose pose, VertexConsumer consumer) {
        int sections = wire.light.length;
        float step = wire.length / sections;
        float scale = new Vector3f(wire.up).mul(UP).length();
        float previous = 0;
        for (int section = 1; section <= sections; section++) {
            float next = sag(section, sections, wire.length, scale);
            float z = step * (section - 1);
            float v = section % 2 == 0 ? 0.5f : 0;
            int light = wire.light[section - 1];
            for (int i = -1; i <= 1; i += 2) {
                vertex(consumer, pose, half, half * i + previous, z, 0, 0.5f + v, light);
                vertex(consumer, pose, -half, -half * i + previous, z, 0, v, light);
                vertex(consumer, pose, -half, -half * i + next, z + step, 1, v, light);
                vertex(consumer, pose, half, half * i + next, z + step, 1, 0.5f + v, light);
            }
            previous = next;
        }
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v, int light) {
        consumer.addVertex(pose, x, y, z)
                .setColor(-1)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, 0, 1, 0);
    }

    @Override
    public boolean shouldRenderOffScreen() {
        return true;
    }
}
