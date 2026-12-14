package org.antarcticgardens.cna.client.jei;

import com.zurrtum.create.content.processing.sequenced.SequencedAssemblyRecipe;
import java.util.List;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.category.extensions.IRecipeCategoryDecorator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.antarcticgardens.cna.content.energising.recipe.EnergisingRecipe;
import org.antarcticgardens.cna.util.StringFormatUtil;

/** Writes the energy each energising step takes onto Create's sequenced assembly page. */
public class EnergyCosts implements IRecipeCategoryDecorator<RecipeHolder<SequencedAssemblyRecipe>> {
    @Override
    public void draw(RecipeHolder<SequencedAssemblyRecipe> entry,
            IRecipeCategory<RecipeHolder<SequencedAssemblyRecipe>> category, IRecipeSlotsView slots,
            GuiGraphicsExtractor graphics, double mouseX, double mouseY) {
        SequencedAssemblyRecipe recipe = entry.value();
        List<Recipe<?>> sequence = recipe.sequence();
        // same columns as Create lays the steps out in
        int size = sequence.size() / recipe.loops();
        Font font = Minecraft.getInstance().font;
        for (int i = 0, left = 94 - 14 * size; i < size; i++) {
            if (sequence.get(i) instanceof EnergisingRecipe step) {
                String energy = StringFormatUtil.formatLong(step.energyNeeded()) + " ⚡";
                graphics.text(font, energy, left + i * 28 + 8 - font.width(energy) / 2, 19, 0xff1166ff, false);
            }
        }
    }
}
