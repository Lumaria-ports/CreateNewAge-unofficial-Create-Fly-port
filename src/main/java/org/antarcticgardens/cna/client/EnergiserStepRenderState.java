package org.antarcticgardens.cna.client;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

/** The small energiser over a depot, drawn in an energising step on a sequenced assembly recipe page. */
public record EnergiserStepRenderState(Matrix3x2f pose, int x0, int y0, ScreenRectangle bounds)
        implements PictureInPictureRenderState {
    private static final int WIDTH = 30;
    private static final int HEIGHT = 52;

    public EnergiserStepRenderState(Matrix3x2f pose, int x, int y) {
        this(pose, x, y, new ScreenRectangle(x, y, WIDTH, HEIGHT).transformMaxBounds(pose));
    }

    @Override
    public int x1() {
        return x0 + WIDTH;
    }

    @Override
    public int y1() {
        return y0 + HEIGHT;
    }

    @Override
    public float scale() {
        return 15;
    }

    @Override
    public @Nullable ScreenRectangle scissorArea() {
        return null;
    }
}
