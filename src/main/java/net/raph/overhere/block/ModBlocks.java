package net.raph.overhere.block;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.raph.overhere.Overhere;
import net.raph.overhere.block.custom.MagicStoneBlock;
import net.raph.overhere.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Overhere.MOD_ID);

    public static final DeferredBlock<Block> CERTAIN_STONE = registerBlock("stone2",
            () -> new Block(BlockBehaviour.Properties.of()
                    .requiresCorrectToolForDrops()
                    .strength(4f)
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> CERTAIN_ORA = registerBlock("ora1",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),BlockBehaviour.Properties.of()
                    .requiresCorrectToolForDrops()
                    .strength(1f)
                    .sound(SoundType.BONE_BLOCK)));

    public static final DeferredBlock<Block> MAGIC_STONE = registerBlock("magic_stone",
            () -> new MagicStoneBlock(BlockBehaviour.Properties.of()
                    .requiresCorrectToolForDrops()
                    .strength(1f)
                    .sound(SoundType.CAVE_VINES)));

    public static <T extends  Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block){
    DeferredBlock<T> toReturn = BLOCKS.register(name, block);
    registerBlockItem(name, toReturn);
    return toReturn;
    }
    public static <T extends Block> void registerBlockItem (String name, DeferredBlock<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new BlockItem.Properties()));
    }
    public static void register(IEventBus iEventBus){
        BLOCKS.register(iEventBus);
    }
}
