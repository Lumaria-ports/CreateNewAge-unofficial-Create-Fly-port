package org.antarcticgardens.cna.client.jei;

import com.zurrtum.create.client.compat.jei.CreateCategory;
import com.zurrtum.create.client.compat.jei.renderer.IconRenderer;
import com.zurrtum.create.client.foundation.gui.AllGuiTextures;
import com.zurrtum.create.content.processing.recipe.ProcessingOutput;
import java.util.List;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.antarcticgardens.cna.CNABlocks;
import org.antarcticgardens.cna.content.energising.recipe.EnergisingRecipe;
import org.antarcticgardens.cna.util.StringFormatUtil;

public class EnergisingCategory extends CreateCategory<RecipeHolder<EnergisingRecipe>> {
    @Override
    public IRecipeType<RecipeHolder<EnergisingRecipe>> getRecipeType() {
        return CNAJeiPlugin.ENERGISING;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("category.create_new_age.energising");
    }

    @Override
    public IDrawable getIcon() {
        return new IconRenderer(CNABlocks.ADVANCED_ENERGISER.get().asItem());
    }

    @Override
    public int getWidth() {
        return 130;
    }

    @Override
    public int getHeight() {
        return 28;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<EnergisingRecipe> entry, IFocusGroup focuses) {
        EnergisingRecipe recipe = entry.value();
        builder.addInputSlot(4, 4).setBackground(SLOT, -1, -1).add(recipe.ingredient());
        List<ProcessingOutput> results = recipe.results();
        for (int i = 0; i < results.size(); i++) {
            addChanceSlot(builder, 80 + i * 19, 4, results.get(i));
        }
    }

    @Override
    public void draw(RecipeHolder<EnergisingRecipe> entry, IRecipeSlotsView slots, GuiGraphicsExtractor graphics,
            double mouseX, double mouseY) {
        AllGuiTextures.JEI_ARROW.render(graphics, 31, 8);
        Font font = Minecraft.getInstance().font;
        String energy = StringFormatUtil.formatLong(entry.value().energyNeeded()) + " ⚡";
        graphics.text(font, energy, 50 - font.width(energy) / 2, 19, 0xff1166ff, false);
    }
}
