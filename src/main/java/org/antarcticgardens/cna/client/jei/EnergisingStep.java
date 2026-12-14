package org.antarcticgardens.cna.client.jei;

import com.zurrtum.create.client.compat.jei.category.SequencedAssemblyCategory;
import java.util.Optional;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import org.antarcticgardens.cna.client.EnergiserStepRenderState;
import org.antarcticgardens.cna.content.energising.recipe.EnergisingRecipe;
import org.joml.Matrix3x2f;

/** One energising step on Create's sequenced assembly page: a small energiser over a depot. */
public class EnergisingStep extends SequencedAssemblyCategory.SequencedRenderer<EnergisingRecipe> {
    @Override
    public IRecipeSlotBuilder addSlot(IRecipeLayoutBuilder builder, int x, int y, EnergisingRecipe recipe) {
        return null;
    }

    @Override
    public Component getSequenceName(EnergisingRecipe recipe, Optional<IRecipeSlotView> slot) {
        return Component.translatable("recipe.assembly.energising");
    }

    @Override
    public void render(GuiGraphicsExtractor graphics, int i, int x, int y, Optional<IRecipeSlotView> slot) {
        graphics.guiRenderState.addPicturesInPictureState(
                new EnergiserStepRenderState(new Matrix3x2f(graphics.pose()), x - 7, y + 17));
    }
}
