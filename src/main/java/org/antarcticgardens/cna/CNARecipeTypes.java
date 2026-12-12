package org.antarcticgardens.cna;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import org.antarcticgardens.cna.content.energising.recipe.EnergisingRecipe;
import org.antarcticgardens.cna.registry.CNARegistry;

public class CNARecipeTypes {
    public static final RecipeType<EnergisingRecipe> ENERGISING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE, CNARegistry.id("energising"), new RecipeType<EnergisingRecipe>() {
                @Override
                public String toString() {
                    return "create_new_age:energising";
                }
            });
    public static final RecipeSerializer<EnergisingRecipe> ENERGISING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER, CNARegistry.id("energising"), EnergisingRecipe.SERIALIZER);

    public static void load() {
    }
}
