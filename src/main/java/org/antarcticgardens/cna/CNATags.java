package org.antarcticgardens.cna;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.antarcticgardens.cna.registry.CNARegistry;

public final class CNATags {
    public static final TagKey<Block> MAGNET = TagKey.create(Registries.BLOCK, CNARegistry.id("magnet"));
    public static final TagKey<Item> MAGNET_ITEM = TagKey.create(Registries.ITEM, CNARegistry.id("magnet"));
    public static final TagKey<Block> STOPS_RADIATION = TagKey.create(Registries.BLOCK, CNARegistry.id("stops_radiation"));
    public static final TagKey<Item> NUCLEAR_FUEL = TagKey.create(Registries.ITEM, CNARegistry.id("nuclear/fuel"));
    public static final TagKey<Item> HAZMAT_SUIT = TagKey.create(Registries.ITEM, CNARegistry.id("hazmat_suit"));

    private CNATags() {
    }
}
