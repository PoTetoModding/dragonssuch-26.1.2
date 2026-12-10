package com.potetomodding.dragonssuch;

import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks{
        public static final TagKey<Block> INCORRECT_FOR_SILVER = createTag("incorect_for_silver");
        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(Identifier.fromNamespaceAndPath(DragonsSuch.MODID, name));
        }
    }
    public static class Items {
        public static final TagKey<Item> SILVER_REPAIRABLE = createTag("silver_repairable");
        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(Identifier.fromNamespaceAndPath(DragonsSuch.MODID, name));
        }
    }
}
