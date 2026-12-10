package com.potetomodding.dragonssuch.datagen;

import com.potetomodding.dragonssuch.DragonsSuch;
import com.potetomodding.dragonssuch.block.ModBlocks;
import com.potetomodding.dragonssuch.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.fml.common.Mod;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void oreSmelting(List<ItemLike> smeltables, RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result, float experience, int cookingTime, String group) {
        super.oreSmelting(smeltables, craftingCategory, cookingCategory, result, experience, cookingTime, group);
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }


        @Override
        public String getName() {
            return "Dragons&Such Recipes";
        }
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SILVER_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.SILVERINGOT.get())
                .unlockedBy(getHasName(ModItems.SILVERINGOT.get()), has(ModItems.SILVERINGOT.get()))
                .group("silver")
                .save(output, "dragonssuch:silverblockcrafting");
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLOCK_OF_RAW_SILVER.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.RAWSILVER.get())
                .unlockedBy(getHasName(ModItems.RAWSILVER.get()), has(ModItems.RAWSILVER.get()))
                .group("silver")
                .save(output, "dragonssuch:blockofrawsilvercrafting");
        shaped(RecipeCategory.MISC, ModItems.SILVERINGOT.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.SILVERNUGGET.get())
                .unlockedBy(getHasName(ModItems.SILVERINGOT.get()), has(ModItems.SILVERINGOT.get()))
                .unlockedBy(getHasName(ModItems.SILVERNUGGET.get()), has(ModItems.SILVERNUGGET.get()))
                .group("silver")
                .save(output, "dragonssuch:silveringotcrafting");
        shaped(RecipeCategory.COMBAT, ModItems.SILVER_SWORD.get())
                .pattern("A")
                .pattern("A")
                .pattern("S")
                .define('A', ModItems.SILVERINGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.SILVERINGOT.get()), has(ModItems.SILVERINGOT.get()))
                .group("silver")
                .save(output, "dragonssuch:silversword");
        shaped(RecipeCategory.TOOLS, ModItems.SILVER_AXE.get())
                .pattern("AA")
                .pattern("SA")
                .pattern("S ")
                .define('A', ModItems.SILVERINGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.SILVERINGOT.get()), has(ModItems.SILVERINGOT.get()))
                .group("silver")
                .save(output, "dragonssuch:silveraxe");
        shaped(RecipeCategory.COMBAT, ModItems.SILVER_SPEAR.get())
                .pattern("  A")
                .pattern(" S ")
                .pattern("S  ")
                .define('A', ModItems.SILVERINGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.SILVERINGOT.get()), has(ModItems.SILVERINGOT.get()))
                .group("silver")
                .save(output, "dragonssuch:silverspear");
        shaped(RecipeCategory.COMBAT, ModItems.SILVER_HELMET.get())
                .pattern("AAA")
                .pattern("A A")
                .define('A', ModItems.SILVERINGOT.get())
                .unlockedBy(getHasName(ModItems.SILVERINGOT.get()), has(ModItems.SILVERINGOT.get()))
                .group("silver")
                .save(output, "dragonssuch:silverhelmet");
        shaped(RecipeCategory.COMBAT, ModItems.SILVER_CHESTPLATE.get())
                .pattern("A A")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.SILVERINGOT.get())
                .unlockedBy(getHasName(ModItems.SILVERINGOT.get()), has(ModItems.SILVERINGOT.get()))
                .group("silver")
                .save(output, "dragonssuch:silverchestplate");
        shaped(RecipeCategory.COMBAT, ModItems.SILVER_LEGGINGS.get())
                .pattern("AAA")
                .pattern("A A")
                .pattern("A A")
                .define('A', ModItems.SILVERINGOT.get())
                .unlockedBy(getHasName(ModItems.SILVERINGOT.get()), has(ModItems.SILVERINGOT.get()))
                .group("silver")
                .save(output, "dragonssuch:silverleggings");
        shaped(RecipeCategory.COMBAT, ModItems.SILVER_BOOTS.get())
                .pattern("A A")
                .pattern("A A")
                .define('A', ModItems.SILVERINGOT.get())
                .unlockedBy(getHasName(ModItems.SILVERINGOT.get()), has(ModItems.SILVERINGOT.get()))
                .group("silver")
                .save(output, "dragonssuch:silverboots");
        shapeless(RecipeCategory.MISC, ModItems.SILVERINGOT.get(), 9)
                .requires(ModBlocks.SILVER_BLOCK)
                .unlockedBy(getHasName(ModBlocks.SILVER_BLOCK.get()), has(ModBlocks.SILVER_BLOCK.get()))
                .group("silver")
                .save(output, "dragonssuch:silverblockdecrafting");
        shapeless(RecipeCategory.MISC, ModItems.SILVERNUGGET.get(), 9)
                .requires(ModItems.SILVERINGOT)
                .unlockedBy(getHasName(ModItems.SILVERINGOT.get()), has(ModItems.SILVERINGOT.get()))
                .group("silver")
                .save(output, "dragonssuch:silveringotdecrafting");
        shapeless(RecipeCategory.MISC, ModItems.RAWSILVER.get(), 9)
                .requires(ModBlocks.BLOCK_OF_RAW_SILVER)
                .unlockedBy(getHasName(ModBlocks.BLOCK_OF_RAW_SILVER.get()), has(ModBlocks.BLOCK_OF_RAW_SILVER.get()))
                .group("silver")
                .save(output, "dragonssuch:blockofrawirondecrafting");


        List<ItemLike> SILVER_SMELTABLES = List.of(ModItems.RAWSILVER, ModBlocks.SILVER_ORE,
                ModBlocks.DEEPSLATE_SILVER_ORE);
        oreSmelting(SILVER_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.SILVERINGOT.get(), 0.3f, 250, "silver");
        oreBlasting(SILVER_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.SILVERINGOT.get(), 0.3f, 120, "silver");
        List<ItemLike> SILVER_BLOCK_SMELTABLES = List.of(ModBlocks.BLOCK_OF_RAW_SILVER);
        oreSmelting(SILVER_BLOCK_SMELTABLES, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.SILVER_BLOCK.get(), 3f, 1000, "silver");
        oreBlasting(SILVER_BLOCK_SMELTABLES, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.SILVER_BLOCK.get(), 3f, 500, "silver");
    }


    @Override
    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables,
                                                                RecipeCategory craftingCategory, CookingBookCategory cookingcategory, ItemLike result,
                                                                float experience, int cookingtime, String group, String fromDesc) {
        for(ItemLike itemlike : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), craftingCategory, cookingcategory, result, experience, cookingtime, factory).group(group).unlockedBy(getHasName(itemlike), has(itemlike))
            .save(output, DragonsSuch.MODID + ":" + getItemName(result) + fromDesc + "_" + getItemName(itemlike));
        }

    }
}
