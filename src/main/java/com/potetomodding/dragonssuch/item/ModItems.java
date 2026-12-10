package com.potetomodding.dragonssuch.item;

import com.potetomodding.dragonssuch.DragonsSuch;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DragonsSuch.MODID);

    public static final DeferredItem<Item> SILVERINGOT = ITEMS.registerSimpleItem("silver_ingot");
    public static final DeferredItem<Item> RAWSILVER = ITEMS.registerSimpleItem("raw_silver");
    public static final DeferredItem<Item> SILVERNUGGET = ITEMS.registerSimpleItem("silver_nugget");

    public static final DeferredItem<Item> SILVER_SWORD = ITEMS.registerItem("silver_sword",
            properties -> new Item(properties.sword(ModToolTiers.SILVER, 3, -2.4f)));
    public static final DeferredItem<Item> SILVER_AXE = ITEMS.registerItem("silver_axe",
            properties -> new AxeItem(ModToolTiers.SILVER, 4.5f, -3.2f, properties));
    public static final DeferredItem<Item> SILVER_SPEAR = ITEMS.registerItem("silver_spear",
            properties -> new Item(properties.spear(ModToolTiers.SILVER, 1.1f, 1.15f, 0.45f, 2.75f, 9.5f, 6f, 5.1f, 9.5f, 4.6f )));

    public static final  DeferredItem<Item> SILVER_HELMET = ITEMS.registerItem("silver_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterial.SILVER_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final  DeferredItem<Item> SILVER_CHESTPLATE = ITEMS.registerItem("silver_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterial.SILVER_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final  DeferredItem<Item> SILVER_LEGGINGS = ITEMS.registerItem("silver_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterial.SILVER_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final  DeferredItem<Item> SILVER_BOOTS = ITEMS.registerItem("silver_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterial.SILVER_ARMOR_MATERIAL, ArmorType.BOOTS)));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}

