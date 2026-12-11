package net.weirdninja9.neo_prism.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.weirdninja9.neo_prism.NeoPrism;

public class NeoPrismInventoryTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NeoPrism.MOD_ID);

    public static final RegistryObject<CreativeModeTab> NEO_PRISM_COMPLETE = CREATIVE_MODE_TABS.register("neo_prism_complete",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(NeoPrismItems.ALL.get("prismatic_gem").get()))
                    .title(Component.translatable("neo_prism.creativetabs.neo_prism_complete"))
                    .displayItems((pParameters, pOutput) -> {
                        NeoPrismBlocks.SORTED_ORDER_COMPLETE.forEach(k -> pOutput.accept(NeoPrismBlocks.get(k).get()));
                        NeoPrismItems.SORTED_ORDER_COMPLETE.forEach(k -> pOutput.accept(NeoPrismItems.get(k).get()));
                        NeoPrismSpawnEggs.SORTED_ORDER_COMPETE.forEach(k -> pOutput.accept(NeoPrismSpawnEggs.get(k).get()));
                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> NEO_PRISM_WIP = CREATIVE_MODE_TABS.register("neo_prism_wip",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(NeoPrismItems.ALL.get("prism_lighter").get()))
                    .title(Component.translatable("neo_prism.creativetabs.neo_prism_wip"))
                    .displayItems((pParameters, pOutput) -> {
                        NeoPrismBlocks.SORTED_ORDER_WIP.forEach(k -> pOutput.accept(NeoPrismBlocks.get(k).get()));
                        NeoPrismItems.SORTED_ORDER_WIP.forEach(k -> pOutput.accept(NeoPrismItems.get(k).get()));
                        NeoPrismSpawnEggs.SORTED_ORDER_WIP.forEach(k -> pOutput.accept(NeoPrismSpawnEggs.get(k).get()));
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}