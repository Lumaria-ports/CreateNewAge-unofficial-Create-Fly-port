package org.antarcticgardens.cna.registry;

import java.util.function.Supplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/** A registered object, with the few accessors the rest of the mod expects. */
public record Entry<T>(T value) implements Supplier<T> {
    @Override
    public T get() {
        return value;
    }

    public BlockState getDefaultState() {
        return ((Block) value).defaultBlockState();
    }

    public ItemStack asStack() {
        return new ItemStack((ItemLike) value);
    }
}
