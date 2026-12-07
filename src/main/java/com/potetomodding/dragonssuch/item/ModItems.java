package com.potetomodding.dragonssuch.item;

import com.potetomodding.dragonssuch.DragonsSuch;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DragonsSuch.MODID);

    public static final DeferredItem<Item> SILVERINGOT = ITEMS.registerSimpleItem("silver_ingot");
    public static final DeferredItem<Item> RAWSILVER = ITEMS.registerSimpleItem("raw_silver");
    public static final DeferredItem<Item> SILVERNUGGET = ITEMS.registerSimpleItem("silver_nugget");
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}

