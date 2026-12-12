package org.antarcticgardens.cna;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import org.antarcticgardens.cna.registry.CNARegistry;

public class CNADataComponents {
    public static final DataComponentType<BlockPos> BOUND_TO = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE, CNARegistry.id("bound_to"),
            DataComponentType.<BlockPos>builder()
                    .persistent(BlockPos.CODEC)
                    .networkSynchronized(BlockPos.STREAM_CODEC)
                    .build());

    public static void load() {
    }
}
