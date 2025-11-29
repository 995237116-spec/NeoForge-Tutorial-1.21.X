package net.raph.overhere.block.custom;


import com.jcraft.jorbis.DspState;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.raph.overhere.block.ModBlocks;
import net.raph.overhere.item.ModItems;
import net.raph.overhere.item.custom.SpecialMagicItem;

public class MagicStoneBlock extends Block {
    public MagicStoneBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult  hitResult){
        level.playSound(player, pos, SoundEvents.BAMBOO_BREAK, SoundSource.BLOCKS,1f,2f);
        return InteractionResult.SUCCESS;
    }

    @Override
    public void stepOn (Level level, BlockPos pos, BlockState state, Entity entity) {
        if (entity instanceof ItemEntity itemEntity){
            if (itemEntity.getItem().getItem() == ModItems.BUBBLE.get()){
                itemEntity.setItem(new ItemStack(Items.DIAMOND, itemEntity.getItem().getCount()));
            }
            if (itemEntity.getItem().getItem() == ModItems.SHIT.get()){
                itemEntity.setItem(new ItemStack(ModItems.SPECIAL_MAGIC.get(), itemEntity.getItem().getCount()));
            }
            if (itemEntity.getItem().getItem() == ModItems.CERTAIN_MANDARIN.get()){
                itemEntity.setItem(new ItemStack(ModBlocks.CERTAIN_ORA.get(), itemEntity.getItem().getCount()));
            }
        }
        super.stepOn(level, pos, state, entity);
    }



}
