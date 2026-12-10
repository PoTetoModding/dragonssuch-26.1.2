package com.potetomodding.dragonssuch.datagen;

import com.potetomodding.dragonssuch.DragonsSuch;
import com.potetomodding.dragonssuch.WolrdGen.ModBiomeModifier;
import com.potetomodding.dragonssuch.WolrdGen.ModConfigureFeatures;
import com.potetomodding.dragonssuch.WolrdGen.ModPlacedFeature;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.rmi.registry.Registry;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModDatapackProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
    .add(Registries.CONFIGURED_FEATURE, ModConfigureFeatures::bootstrap)
    .add(Registries.PLACED_FEATURE, ModPlacedFeature::bootstrap)
    .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifier::bootstrap);


    public ModDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(DragonsSuch.MODID));
    }
}
