package com.potetomodding.dragonssuch.datagen;

import com.potetomodding.dragonssuch.DragonsSuch;
import com.potetomodding.dragonssuch.ModTags;
import com.potetomodding.dragonssuch.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider){
        super(output, lookupProvider, DragonsSuch.MODID);

    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.SILVER_ORE.get())
                .add(ModBlocks.DEEPSLATE_SILVER_ORE.get())
                .add(ModBlocks.BLOCK_OF_RAW_SILVER.get())
                .add(ModBlocks.SILVER_BLOCK.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.SILVER_ORE.get())
                .add(ModBlocks.DEEPSLATE_SILVER_ORE.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.SILVER_BLOCK.get())
                .add(ModBlocks.BLOCK_OF_RAW_SILVER.get());

        tag(ModTags.Blocks.INCORRECT_FOR_SILVER)
                .addTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        
    }
}
