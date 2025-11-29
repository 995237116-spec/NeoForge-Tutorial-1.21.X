package net.raph.overhere.item.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.raph.overhere.block.ModBlocks;

import java.util.Map;

public class SpecialMagicItem extends Item {

    public static final Map<Block, Block> SPECIAL_MAGIC_ITEM_MAP =
            Map.of(
                    ModBlocks.CERTAIN_STONE.get(), ModBlocks.CERTAIN_ORA.get(),
                    ModBlocks.CERTAIN_ORA.get(), ModBlocks.CERTAIN_STONE.get(),
                    Blocks.OAK_LOG, Blocks.DIAMOND_BLOCK,
                    ModBlocks.MAGIC_STONE.get(), Blocks.IRON_BLOCK,
                    Blocks.IRON_BLOCK,ModBlocks.MAGIC_STONE.get()
            );



    public SpecialMagicItem(Properties properties) {
        super(properties);
    }
    @Override
   public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        if (SPECIAL_MAGIC_ITEM_MAP.containsKey(clickedBlock)) {
            if (!level.isClientSide()){
            level.setBlockAndUpdate(context.getClickedPos(), SPECIAL_MAGIC_ITEM_MAP.get(clickedBlock).defaultBlockState());

            context.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), context.getPlayer(),
                    item -> context.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));

            level.playSound(null, context.getClickedPos(), SoundEvents.EGG_THROW, SoundSource.BLOCKS);
            }
        }
        return InteractionResult.SUCCESS;
    }


}