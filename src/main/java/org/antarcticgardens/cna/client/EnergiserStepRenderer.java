package org.antarcticgardens.cna.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.zurrtum.create.AllBlocks;
import com.zurrtum.create.client.catnip.animation.AnimationTickHolder;
import com.zurrtum.create.client.catnip.render.CachedBuffers;
import com.zurrtum.create.client.foundation.gui.render.GuiBlockRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.antarcticgardens.cna.CNABlocks;

public class EnergiserStepRenderer extends GuiBlockRenderer<EnergiserStepRenderState> {
    @Override
    protected void renderToTexture(EnergiserStepRenderState state, PoseStack matrices, SubmitNodeCollector queue) {
        PoseStack.Pose pose = matrices.last();
        pose.scale(1, 1, -1);
        pose.rotate(Axis.XP, -15.5f * Mth.DEG_TO_RAD);
        pose.rotate(Axis.YP, 22.5f * Mth.DEG_TO_RAD);
        pose.translate(-0.5f, -2.25f, -0.5f);
        pose.scale(1, -1, 1);

        matrices.pushPose();
        matrices.rotateZCentered(Mth.DEG_TO_RAD * (AnimationTickHolder.getRenderTime() * 4 % 360));
        CachedBuffers.block(AllBlocks.SHAFT.defaultBlockState().setValue(BlockStateProperties.AXIS, Direction.Axis.Z))
                .submit(matrices, queue);
        matrices.popPose();

        CachedBuffers.block(CNABlocks.BASIC_ENERGISER.get().defaultBlockState()).submit(matrices, queue);

        matrices.pushPose();
        matrices.translate(0, -2, 0);
        CachedBuffers.block(AllBlocks.DEPOT.defaultBlockState()).submit(matrices, queue);
        matrices.popPose();
    }

    @Override
    protected String getTextureLabel() {
        return "Energiser step";
    }

    @Override
    public Class<EnergiserStepRenderState> getRenderStateClass() {
        return EnergiserStepRenderState.class;
    }
}
