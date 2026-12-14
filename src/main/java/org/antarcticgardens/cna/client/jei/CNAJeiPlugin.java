package org.antarcticgardens.cna.client.jei;

import com.zurrtum.create.client.compat.jei.JeiClientPlugin;
import com.zurrtum.create.client.compat.jei.category.SequencedAssemblyCategory;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.types.IRecipeType;
import mezz.jei.api.registration.IAdvancedRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.common.Internal;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.antarcticgardens.cna.CNABlocks;
import org.antarcticgardens.cna.CNARecipeTypes;
import org.antarcticgardens.cna.content.energising.recipe.EnergisingRecipe;
import org.antarcticgardens.cna.registry.CNARegistry;

@JeiPlugin
public class CNAJeiPlugin implements IModPlugin {
    @SuppressWarnings("unchecked")
    public static final IRecipeType<RecipeHolder<EnergisingRecipe>> ENERGISING =
            (IRecipeType<RecipeHolder<EnergisingRecipe>>) (IRecipeType<?>)
                    IRecipeType.create(CNARegistry.id("energising"), RecipeHolder.class);

    @Override
    public Identifier getPluginUid() {
        return CNARegistry.id("jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new EnergisingCategory());
        SequencedAssemblyCategory.registerRenderer(CNARecipeTypes.ENERGISING, new EnergisingStep());
    }

    @Override
    public void registerAdvanced(IAdvancedRegistration registration) {
        registration.addRecipeCategoryDecorator(JeiClientPlugin.SEQUENCED_ASSEMBLY, new EnergyCosts());
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        // Create also registers every sequenced assembly step as a recipe of its own, named after the assembly;
        // those belong on the sequenced assembly page only
        registration.addRecipes(ENERGISING, Internal.getClientSyncedRecipes().byType(CNARecipeTypes.ENERGISING).stream()
                .filter(recipe -> !recipe.id().identifier().getPath().startsWith("sequenced_assembly_"))
                .toList());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(ENERGISING, CNABlocks.BASIC_ENERGISER.get(),
                CNABlocks.ADVANCED_ENERGISER.get(), CNABlocks.REINFORCED_ENERGISER.get());
    }
}
