package com.potetomodding.dragonssuch.ModTab;

import com.potetomodding.dragonssuch.DragonsSuch;
import com.potetomodding.dragonssuch.block.ModBlocks;
import com.potetomodding.dragonssuch.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModTab {
    public static final DeferredRegister<CreativeModeTab> MODTAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DragonsSuch.MODID);

    public static final Supplier<CreativeModeTab> SILVER_ITEMS_TAB = MODTAB.register("silver_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SILVERINGOT.get()))
                    .title(Component.translatable("creativetab.dragonssuch.silver_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept((ModItems.RAWSILVER));
                        output.accept((ModItems.SILVERINGOT));
                        output.accept((ModItems.SILVERNUGGET));
                        output.accept(ModBlocks.SILVER_BLOCK);
                        output.accept(ModBlocks.SILVER_ORE);
                        output.accept(ModBlocks.DEEPSLATE_SILVER_ORE);
                        output.accept(ModBlocks.BLOCK_OF_RAW_SILVER);
                    }).build());


    public static void register(IEventBus eventBus){
        MODTAB.register(eventBus);
    }

}
