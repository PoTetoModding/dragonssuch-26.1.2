package com.potetomodding.dragonssuch.item;

import com.google.common.collect.Maps;
import com.potetomodding.dragonssuch.DragonsSuch;
import com.potetomodding.dragonssuch.ModTags;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.Map;

public class ModArmorMaterial {
    public  static final ResourceKey<? extends Registry<EquipmentAsset>> ROOT_ID = ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));

    public static final  ResourceKey<EquipmentAsset> SILVER_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(DragonsSuch.MODID, "silver"));

    public static final ArmorMaterial SILVER_ARMOR_MATERIAL = new ArmorMaterial(35, makeDefense(3, 6, 8, 3, 15), 20, SoundEvents.ARMOR_EQUIP_IRON,
            2.5f, 0.05f, ModTags.Items.SILVER_REPAIRABLE, SILVER_KEY);


    public static Map<ArmorType, Integer> makeDefense(int boots, int legs, int chest, int helm, int body) {
        return Maps.newEnumMap(
                Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE, chest, ArmorType.HELMET, helm, ArmorType.BODY, body )
        );
    }



}

