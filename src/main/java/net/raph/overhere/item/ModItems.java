package net.raph.overhere.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShieldItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.raph.overhere.Overhere;
import net.raph.overhere.item.custom.SpecialMagicItem;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Overhere.MOD_ID);

    public static final DeferredItem<Item> BISCUIT = ITEMS.register("biscuit",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SHIT = ITEMS.register("shit",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CERTAIN_MANDARIN = ITEMS.register("mandarin",
            () -> new Item(new Item.Properties()));
    public static final  DeferredItem<Item> CERTAIN_MANDARIN_SEED = ITEMS.register("mandarin_seed",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BUBBLE = ITEMS.register("bubble",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SPECIAL_MAGIC = ITEMS.register("special_magic",
            () -> new SpecialMagicItem(new Item.Properties().durability(64)));
    public static final DeferredItem<Item> CERTAIN_SHIELD = ITEMS.register("certain_shield",
            () -> new ShieldItem(new Item.Properties().durability(256)));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
