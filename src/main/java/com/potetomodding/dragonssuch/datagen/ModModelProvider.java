package com.potetomodding.dragonssuch.datagen;

import com.potetomodding.dragonssuch.DragonsSuch;
import com.potetomodding.dragonssuch.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, DragonsSuch.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.SILVERINGOT.get(), ModelTemplates.FLAT_ITEM);
    }
}
