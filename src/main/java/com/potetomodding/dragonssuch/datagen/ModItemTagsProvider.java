package com.potetomodding.dragonssuch.datagen;

import com.potetomodding.dragonssuch.DragonsSuch;
import com.potetomodding.dragonssuch.ModTags;
import com.potetomodding.dragonssuch.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, DragonsSuch.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.SILVER_REPAIRABLE)
                .add(ModItems.SILVER_SWORD.get());
        tag(ModTags.Items.SILVER_REPAIRABLE)
                .add(ModItems.SILVER_AXE.get());
        tag(ModTags.Items.SILVER_REPAIRABLE)
                .add(ModItems.SILVER_SPEAR.get());

        tag(ItemTags.HEAD_ARMOR).add(ModItems.SILVER_HELMET.get());
        tag(ItemTags.CHEST_ARMOR).add(ModItems.SILVER_CHESTPLATE.get());
        tag(ItemTags.LEG_ARMOR).add(ModItems.SILVER_LEGGINGS.get());
        tag(ItemTags.FOOT_ARMOR).add(ModItems.SILVER_BOOTS.get());
    }
}
