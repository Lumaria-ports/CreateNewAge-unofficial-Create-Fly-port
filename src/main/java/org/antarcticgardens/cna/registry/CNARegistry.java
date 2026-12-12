package org.antarcticgardens.cna.registry;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.antarcticgardens.cna.CreateNewAge;

public final class CNARegistry {
    /** Everything shown in the creative tab, in registration order. */
    public static final List<Item> TAB_ITEMS = new ArrayList<>();

    private CNARegistry() {
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(CreateNewAge.MOD_ID, path);
    }

    public static <B extends Block> Entry<B> block(String name, Function<BlockBehaviour.Properties, B> factory,
                                                   BlockBehaviour.Properties properties) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id(name));
        return new Entry<>(Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties.setId(key))));
    }

    public static <I extends Item> Entry<I> item(String name, Function<Item.Properties, I> factory, boolean inTab) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id(name));
        I item = Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key)));
        if (inTab) {
            TAB_ITEMS.add(item);
        }
        return new Entry<>(item);
    }

    public static <B extends Block> Entry<B> withItem(Entry<B> block, BiFunction<Block, Item.Properties, ? extends BlockItem> factory) {
        String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
        item(name, properties -> {
            BlockItem item = factory.apply(block.get(), properties.useBlockDescriptionPrefix());
            item.registerBlocks(Item.BY_BLOCK, item);
            return item;
        }, true);
        return block;
    }

    public static <B extends Block> Entry<B> withItem(Entry<B> block) {
        return withItem(block, BlockItem::new);
    }

    public static <T extends BlockEntity> Entry<BlockEntityType<T>> blockEntity(
            String name, FabricBlockEntityTypeBuilder.Factory<T> factory, Block... blocks) {
        BlockEntityType<T> type = FabricBlockEntityTypeBuilder.<T>create(factory, blocks).build();
        return new Entry<>(Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id(name), type));
    }
}
