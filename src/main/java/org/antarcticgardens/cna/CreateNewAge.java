package org.antarcticgardens.cna;

import com.zurrtum.create.api.boiler.BoilerHeater;
import com.zurrtum.create.catnip.placement.PlacementHelpers;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import org.antarcticgardens.cna.config.CNAConfig;
import org.antarcticgardens.cna.content.electricity.generation.magnet.MagnetPlacementHelper;
import org.antarcticgardens.cna.content.electricity.network.NetworkTicker;
import org.antarcticgardens.cna.content.heat.heater.HeaterBlock;
import org.antarcticgardens.cna.registry.CNARegistry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CreateNewAge implements ModInitializer {
    public static final Logger LOGGER = LogManager.getLogger();
    public static final String MOD_ID = "create_new_age";
    public static int magnetPlacementHelperId;

    @Override
    public void onInitialize() {
        CNAConfig.load();
        CNADataComponents.load();
        CNABlocks.load();
        CNABlockEntityTypes.load();
        CNAItems.load();
        CNAEffects.load();
        CNASounds.load();
        CNARecipeTypes.load();
        // clients need the recipes for the JEI pages
        RecipeSynchronization.synchronizeRecipeSerializer(CNARecipeTypes.ENERGISING_SERIALIZER);
        magnetPlacementHelperId = PlacementHelpers.register(new MagnetPlacementHelper());
        BoilerHeater.REGISTRY.register(CNABlocks.HEATER.get(),
                (level, pos, state) -> state.getValue(HeaterBlock.STRENGTH).ordinal() - 1);
        ServerTickEvents.END_LEVEL_TICK.register(NetworkTicker::tickWorld);

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CNARegistry.id("tab"), FabricCreativeModeTab.builder()
                .title(Component.translatable("tab.create_new_age.tab"))
                .icon(() -> CNABlocks.GENERATOR_COIL.asStack())
                .displayItems((parameters, output) -> CNARegistry.TAB_ITEMS.forEach(output::accept))
                .build());

        for (String ore : new String[]{"magnetite_block", "thorium_ore"}) {
            BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.UNDERGROUND_ORES,
                    ResourceKey.create(Registries.PLACED_FEATURE, CNARegistry.id(ore)));
        }
    }
}
