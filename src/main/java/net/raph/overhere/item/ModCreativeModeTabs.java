package net.raph.overhere.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.raph.overhere.Overhere;
import net.raph.overhere.block.ModBlocks;
import net.raph.overhere.block.custom.MagicStoneBlock;
import net.raph.overhere.item.custom.SpecialMagicItem;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Overhere.MOD_ID);

    public static final Supplier<CreativeModeTab> BISCUIT_ITEMS_TAB = CREATIVE_MODE_TAB.register("biscuit_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BISCUIT.get()))
                    .title(Component.translatable("creativetab.overhere.biscuit_items"))
                    .displayItems((itemDisplayParameters, output) ->{
                        output.accept(ModItems.BISCUIT.get());
                        output.accept(ModItems.SHIT.get());
                        output.accept(ModItems.SPECIAL_MAGIC.get());
                        output.accept(ModItems.CERTAIN_SHIELD.get());
                    }).build());

    public static final Supplier<CreativeModeTab> UI_ITEMS_TAB = CREATIVE_MODE_TAB.register("ui_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.CERTAIN_STONE))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Overhere.MOD_ID, "biscuit_items_tab"))
                    .title(Component.translatable("creativetab.overhere.ui_blocks"))
                    .displayItems((itemDisplayParameters, output) ->{
                        output.accept(ModBlocks.CERTAIN_STONE.get());
                        output.accept(ModBlocks.CERTAIN_ORA.get());
                        output.accept(ModItems.CERTAIN_MANDARIN.get());
                        output.accept(ModBlocks.MAGIC_STONE.get());
                    }).build());
    public static void register(IEventBus eventBus){
    CREATIVE_MODE_TAB.register(eventBus);
    }
}
