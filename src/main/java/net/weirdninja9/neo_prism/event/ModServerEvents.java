package net.weirdninja9.neo_prism.event;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.event.village.WandererTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.weirdninja9.neo_prism.NeoPrism;
import net.weirdninja9.neo_prism.entity.entities.mobs.miniboss.ShardLizardCommander;
import net.weirdninja9.neo_prism.entity.entities.mobs.shardlizards.*;
import net.weirdninja9.neo_prism.entity.entities.origins.IAnimatedBoss;
import net.weirdninja9.neo_prism.init.*;

import java.util.List;

@Mod.EventBusSubscriber(modid = NeoPrism.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModServerEvents {
    private static final String PARALYSIS_LOCK_YAW_KEY = "neo_prism_paralysis_lock_yaw";
    private static final String PARALYSIS_LOCK_PITCH_KEY = "neo_prism_paralysis_lock_pitch";

    @SubscribeEvent
    public static void addDamage(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof IAnimatedBoss iBoss)) return;
        iBoss.addDamage(event.getAmount(), event.getSource());
    }

    @SubscribeEvent
    public static void addCustomTrades(VillagerTradesEvent event) {
        if (event.getType() == VillagerProfession.FARMER) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(NeoPrismItems.ALL.get("red_bread").get(), 5),
                    20, 1, 0.02f));
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(NeoPrismItems.ALL.get("orange_bread").get(), 5),
                    20, 1, 0.02f));
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_bread").get(), 5),
                    20, 1, 0.02f));
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(NeoPrismItems.ALL.get("green_bread").get(), 5),
                    20, 1, 0.02f));
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(NeoPrismItems.ALL.get("blue_bread").get(), 5),
                    20, 1, 0.02f));
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_bread").get(), 5),
                    20, 1, 0.02f));
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(NeoPrismItems.ALL.get("purple_bread").get(), 5),
                    20, 1, 0.02f));
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(NeoPrismItems.ALL.get("pink_bread").get(), 5),
                    20, 1, 0.02f));
            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 1),
                    new ItemStack(NeoPrismItems.ALL.get("white_bread").get(), 5),
                    20, 1, 0.02f));

            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(NeoPrismItems.ALL.get("red_wheat").get(), 3),
                    15, 3, 0.03f));
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(NeoPrismItems.ALL.get("orange_wheat").get(), 3),
                    15, 3, 0.03f));
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_wheat").get(), 3),
                    15, 3, 0.03f));
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(NeoPrismItems.ALL.get("green_wheat").get(), 3),
                    15, 3, 0.03f));
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(NeoPrismItems.ALL.get("blue_wheat").get(), 3),
                    15, 3, 0.03f));
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_wheat").get(), 3),
                    15, 3, 0.03f));
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(NeoPrismItems.ALL.get("purple_wheat").get(), 3),
                    15, 3, 0.03f));
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(NeoPrismItems.ALL.get("pink_wheat").get(), 3),
                    15, 3, 0.03f));
            trades.get(2).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 2),
                    new ItemStack(NeoPrismItems.ALL.get("white_wheat").get(), 3),
                    15, 3, 0.03f));

            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 7),
                    new ItemStack(NeoPrismBlocks.ALL.get("red_hay_bale").get(), 1),
                    10, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 7),
                    new ItemStack(NeoPrismBlocks.ALL.get("orange_hay_bale").get(), 1),
                    10, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 7),
                    new ItemStack(NeoPrismBlocks.ALL.get("yellow_hay_bale").get(), 1),
                    10, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 7),
                    new ItemStack(NeoPrismBlocks.ALL.get("green_hay_bale").get(), 1),
                    10, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 7),
                    new ItemStack(NeoPrismBlocks.ALL.get("blue_hay_bale").get(), 1),
                    10, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 7),
                    new ItemStack(NeoPrismBlocks.ALL.get("cyan_hay_bale").get(), 1),
                    10, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 7),
                    new ItemStack(NeoPrismBlocks.ALL.get("purple_hay_bale").get(), 1),
                    10, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 7),
                    new ItemStack(NeoPrismBlocks.ALL.get("pink_hay_bale").get(), 1),
                    10, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 7),
                    new ItemStack(NeoPrismBlocks.ALL.get("white_hay_bale").get(), 1),
                    10, 10, 0.05f));

        }
        if (event.getType() == VillagerProfession.ARMORER) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("red_helmet").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("red_boots").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("orange_helmet").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("orange_boots").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_helmet").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_boots").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("green_helmet").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("green_boots").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("blue_helmet").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("blue_boots").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_helmet").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_boots").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("purple_helmet").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("purple_boots").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("pink_helmet").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("pink_boots").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("white_helmet").get(), 1),
                    5, 10, 0.05f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("white_boots").get(), 1),
                    5, 10, 0.05f));

            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("red_leggings").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("red_chestplate").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("orange_leggings").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("orange_chestplate").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_leggings").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_chestplate").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("green_leggings").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("green_chestplate").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("blue_leggings").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("blue_chestplate").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_leggings").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_chestplate").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("purple_leggings").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("purple_chestplate").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("pink_leggings").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("pink_chestplate").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("white_leggings").get(), 1),
                    3, 15, 0.07f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("white_chestplate").get(), 1),
                    3, 15, 0.07f));
        }
        if (event.getType() == VillagerProfession.BUTCHER) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

//            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1),
//                    new ItemStack(NeoPrismItems.ALL.get("ITEM/BLOCK_NAME").get(), 5),
//                    20, 1, 0.02f));
        }//nothing
        if (event.getType() == VillagerProfession.CARTOGRAPHER) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

//            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1),
//                    new ItemStack(NeoPrismItems.ALL.get("ITEM/BLOCK_NAME").get(), 5),
//                    20, 1, 0.02f));
        }//nothing
        if (event.getType() == VillagerProfession.CLERIC) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

//            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1),
//                    new ItemStack(NeoPrismItems.ALL.get("ITEM/BLOCK_NAME").get(), 5),
//                    20, 1, 0.02f));
        }//nothing
        if (event.getType() == VillagerProfession.FISHERMAN) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

//            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1),
//                    new ItemStack(NeoPrismItems.ALL.get("ITEM/BLOCK_NAME").get(), 5),
//                    20, 1, 0.02f));
        }//nothing
        if (event.getType() == VillagerProfession.FLETCHER) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

//            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1),
//                    new ItemStack(NeoPrismItems.ALL.get("ITEM/BLOCK_NAME").get(), 5),
//                    20, 1, 0.02f));
        }//nothing
        if (event.getType() == VillagerProfession.LEATHERWORKER) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

//            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1),
//                    new ItemStack(NeoPrismItems.ALL.get("ITEM/BLOCK_NAME").get(), 5),
//                    20, 1, 0.02f));
        }//nothing
        if (event.getType() == VillagerProfession.LIBRARIAN) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

//            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1),
//                    new ItemStack(NeoPrismItems.ALL.get("ITEM/BLOCK_NAME").get(), 5),
//                    20, 1, 0.02f));
        }//nothing
        if (event.getType() == VillagerProfession.MASON) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismBlocks.ALL.get("red_gem_block").get(), 1),
                    1, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismBlocks.ALL.get("orange_gem_block").get(), 1),
                    1, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismBlocks.ALL.get("yellow_gem_block").get(), 1),
                    1, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismBlocks.ALL.get("green_gem_block").get(), 1),
                    1, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismBlocks.ALL.get("blue_gem_block").get(), 1),
                    1, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismBlocks.ALL.get("cyan_gem_block").get(), 1),
                    1, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismBlocks.ALL.get("purple_gem_block").get(), 1),
                    1, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismBlocks.ALL.get("pink_gem_block").get(), 1),
                    1, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismBlocks.ALL.get("white_gem_block").get(), 1),
                    1, 20, 0.05f));
        }
        if (event.getType() == VillagerProfession.SHEPHERD) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

//            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1),
//                    new ItemStack(NeoPrismItems.ALL.get("ITEM/BLOCK_NAME").get(), 5),
//                    20, 1, 0.02f));
        }//nothing
        if (event.getType() == VillagerProfession.TOOLSMITH) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismItems.ALL.get("red_pickaxe").get(), 1),
                    2, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismItems.ALL.get("orange_pickaxe").get(), 1),
                    2, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_pickaxe").get(), 1),
                    2, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismItems.ALL.get("green_pickaxe").get(), 1),
                    2, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismItems.ALL.get("blue_pickaxe").get(), 1),
                    2, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_pickaxe").get(), 1),
                    2, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismItems.ALL.get("purple_pickaxe").get(), 1),
                    2, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismItems.ALL.get("pink_pickaxe").get(), 1),
                    2, 20, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 32),
                    new ItemStack(NeoPrismItems.ALL.get("white_pickaxe").get(), 1),
                    2, 20, 0.05f));

            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 25),
                    new ItemStack(NeoPrismItems.ALL.get("red_axe").get(), 1),
                    4, 15, 0.04f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 25),
                    new ItemStack(NeoPrismItems.ALL.get("orange_axe").get(), 1),
                    4, 15, 0.04f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 25),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_axe").get(), 1),
                    4, 15, 0.04f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 25),
                    new ItemStack(NeoPrismItems.ALL.get("green_axe").get(), 1),
                    4, 15, 0.04f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 25),
                    new ItemStack(NeoPrismItems.ALL.get("blue_axe").get(), 1),
                    4, 15, 0.04f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 25),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_axe").get(), 1),
                    4, 15, 0.04f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 25),
                    new ItemStack(NeoPrismItems.ALL.get("purple_axe").get(), 1),
                    4, 15, 0.04f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 25),
                    new ItemStack(NeoPrismItems.ALL.get("pink_axe").get(), 1),
                    4, 15, 0.04f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 25),
                    new ItemStack(NeoPrismItems.ALL.get("white_axe").get(), 1),
                    4, 15, 0.04f));

            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 20),
                    new ItemStack(NeoPrismItems.ALL.get("red_shovel").get(), 1),
                    6, 10, 0.03f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 20),
                    new ItemStack(NeoPrismItems.ALL.get("orange_shovel").get(), 1),
                    6, 10, 0.03f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 20),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_shovel").get(), 1),
                    6, 10, 0.03f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 20),
                    new ItemStack(NeoPrismItems.ALL.get("green_shovel").get(), 1),
                    6, 10, 0.03f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 20),
                    new ItemStack(NeoPrismItems.ALL.get("blue_shovel").get(), 1),
                    6, 10, 0.03f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 20),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_shovel").get(), 1),
                    6, 10, 0.03f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 20),
                    new ItemStack(NeoPrismItems.ALL.get("purple_shovel").get(), 1),
                    6, 10, 0.03f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 20),
                    new ItemStack(NeoPrismItems.ALL.get("pink_shovel").get(), 1),
                    6, 10, 0.03f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 20),
                    new ItemStack(NeoPrismItems.ALL.get("white_shovel").get(), 1),
                    6, 10, 0.03f));

            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 15),
                    new ItemStack(NeoPrismItems.ALL.get("red_hoe").get(), 1),
                    8, 5, 0.02f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 15),
                    new ItemStack(NeoPrismItems.ALL.get("orange_hoe").get(), 1),
                    8, 5, 0.02f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 15),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_hoe").get(), 1),
                    8, 5, 0.02f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 15),
                    new ItemStack(NeoPrismItems.ALL.get("green_hoe").get(), 1),
                    8, 5, 0.02f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 15),
                    new ItemStack(NeoPrismItems.ALL.get("blue_hoe").get(), 1),
                    8, 5, 0.02f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 15),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_hoe").get(), 1),
                    8, 5, 0.02f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 15),
                    new ItemStack(NeoPrismItems.ALL.get("purple_hoe").get(), 1),
                    8, 5, 0.02f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 15),
                    new ItemStack(NeoPrismItems.ALL.get("pink_hoe").get(), 1),
                    8, 5, 0.02f));
            trades.get(4).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 15),
                    new ItemStack(NeoPrismItems.ALL.get("white_hoe").get(), 1),
                    8, 5, 0.02f));
        }
        if (event.getType() == VillagerProfession.WEAPONSMITH) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("red_sword").get(), 1),
                    5, 10, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("orange_sword").get(), 1),
                    5, 10, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("yellow_sword").get(), 1),
                    5, 10, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("green_sword").get(), 1),
                    5, 10, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("blue_sword").get(), 1),
                    5, 10, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("cyan_sword").get(), 1),
                    5, 10, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("purple_sword").get(), 1),
                    5, 10, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("pink_sword").get(), 1),
                    5, 10, 0.05f));
            trades.get(5).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemStack(Items.EMERALD, 10),
                    new ItemStack(NeoPrismItems.ALL.get("white_sword").get(), 1),
                    5, 10, 0.05f));
        }
        if (event.getType() == VillagerProfession.NITWIT) {}//nothing
        if (event.getType() == VillagerProfession.NONE) {}//nothing
    }

    @SubscribeEvent
    public static void addCustomWanderingTrades(WandererTradesEvent event) {
        List<VillagerTrades.ItemListing> genericTrades = event.getGenericTrades();
        List<VillagerTrades.ItemListing> rareTrades = event.getRareTrades();

        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 10),
                new ItemStack(NeoPrismItems.ALL.get("red_shattered_shard").get(), 1),
                5, 10, 0.03f));
        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 10),
                new ItemStack(NeoPrismItems.ALL.get("orange_shattered_shard").get(), 1),
                5, 10, 0.03f));
        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 10),
                new ItemStack(NeoPrismItems.ALL.get("yellow_shattered_shard").get(), 1),
                5, 10, 0.03f));
        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 10),
                new ItemStack(NeoPrismItems.ALL.get("green_shattered_shard").get(), 1),
                5, 10, 0.03f));
        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 10),
                new ItemStack(NeoPrismItems.ALL.get("blue_shattered_shard").get(), 1),
                5, 10, 0.03f));
        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 10),
                new ItemStack(NeoPrismItems.ALL.get("cyan_shattered_shard").get(), 1),
                5, 10, 0.03f));
        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 10),
                new ItemStack(NeoPrismItems.ALL.get("purple_shattered_shard").get(), 1),
                5, 10, 0.03f));
        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 10),
                new ItemStack(NeoPrismItems.ALL.get("pink_shattered_shard").get(), 1),
                5, 10, 0.03f));
        genericTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.EMERALD, 10),
                new ItemStack(NeoPrismItems.ALL.get("white_shattered_shard").get(), 1),
                5, 10, 0.03f));

        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.DIAMOND, 5),
                new ItemStack(NeoPrismItems.ALL.get("red_gem").get(), 1),
                1, 20, 0.05f));
        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.DIAMOND, 5),
                new ItemStack(NeoPrismItems.ALL.get("orange_gem").get(), 1),
                1, 20, 0.05f));
        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.DIAMOND, 5),
                new ItemStack(NeoPrismItems.ALL.get("yellow_gem").get(), 1),
                1, 20, 0.05f));
        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.DIAMOND, 5),
                new ItemStack(NeoPrismItems.ALL.get("green_gem").get(), 1),
                1, 20, 0.05f));
        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.DIAMOND, 5),
                new ItemStack(NeoPrismItems.ALL.get("blue_gem").get(), 1),
                1, 20, 0.05f));
        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.DIAMOND, 5),
                new ItemStack(NeoPrismItems.ALL.get("cyan_gem").get(), 1),
                1, 20, 0.05f));
        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.DIAMOND, 5),
                new ItemStack(NeoPrismItems.ALL.get("purple_gem").get(), 1),
                1, 20, 0.05f));
        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.DIAMOND, 5),
                new ItemStack(NeoPrismItems.ALL.get("pink_gem").get(), 1),
                1, 20, 0.05f));
        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.DIAMOND, 5),
                new ItemStack(NeoPrismItems.ALL.get("white_gem").get(), 1),
                1, 20, 0.05f));

        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
                new ItemStack(Items.NETHERITE_INGOT, 5),
                new ItemStack(NeoPrismItems.ALL.get("prismatic_gem").get(), 1),
                1, 20, 1f));
    }

    @SubscribeEvent
    public static void preventParalysisPlayerMovement(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        if (isParalyzed(event.player)) {
            lockParalyzedLookDirection(event.player);
            double y = event.player.getY();
            event.player.setDeltaMovement(0.0d, 0.0d, 0.0d);
            event.player.xxa = 0.0F;
            event.player.yya = 0.0F;
            event.player.zza = 0.0F;
            event.player.setPos(event.player.xo, y, event.player.zo);
            event.player.setSprinting(false);
            event.player.setSpeed(0.0f);
            applyLockedPlayerRotation(event.player);
        } else {
            clearParalysisLookLock(event.player.getPersistentData());
        }
    }

    @SubscribeEvent
    public static void preventParalysisAttack(AttackEntityEvent event) {
        if (isParalyzed(event.getEntity())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void preventParalysisLivingAttack(LivingAttackEvent event) {
        Entity sourceEntity = event.getSource().getEntity();
        if (sourceEntity instanceof LivingEntity livingSource && isParalyzed(livingSource)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void preventParalysisUseItem(PlayerInteractEvent.RightClickItem event) {
        if (isParalyzed(event.getEntity())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void preventParalysisUseBlock(PlayerInteractEvent.RightClickBlock event) {
        if (isParalyzed(event.getEntity())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void preventParalysisUseStart(LivingEntityUseItemEvent.Start event) {
        if (isParalyzed(event.getEntity())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void preventParalysisBreakSpeed(PlayerEvent.BreakSpeed event) {
        if (isParalyzed(event.getEntity())) {
            event.setNewSpeed(0.0F);
        }
    }

    @SubscribeEvent
    public static void preventParalysisBreakBlock(BlockEvent.BreakEvent event) {
        if (isParalyzed(event.getPlayer())) {
            event.setCanceled(true);
        }
    }

    public static boolean isParalyzed(LivingEntity livingEntity) {
        return livingEntity.hasEffect(NeoPrismEffects.PARALYSIS.get());
    }

    public static void lockParalyzedLookDirection(Player player) {
        CompoundTag persistentData = player.getPersistentData();
        if (!persistentData.contains(PARALYSIS_LOCK_YAW_KEY)) {
            persistentData.putFloat(PARALYSIS_LOCK_YAW_KEY, player.getYRot());
        }
        if (!persistentData.contains(PARALYSIS_LOCK_PITCH_KEY)) {
            persistentData.putFloat(PARALYSIS_LOCK_PITCH_KEY, player.getXRot());
        }
    }

    public static void applyLockedPlayerRotation(Player player) {
        CompoundTag persistentData = player.getPersistentData();
        if (!persistentData.contains(PARALYSIS_LOCK_YAW_KEY) || !persistentData.contains(PARALYSIS_LOCK_PITCH_KEY)) {
            return;
        }

        float lockedYaw = persistentData.getFloat(PARALYSIS_LOCK_YAW_KEY);
        float lockedPitch = persistentData.getFloat(PARALYSIS_LOCK_PITCH_KEY);

        player.setYRot(lockedYaw);
        player.setXRot(lockedPitch);
        player.setYHeadRot(lockedYaw);
        player.setYBodyRot(lockedYaw);
        player.yRotO = lockedYaw;
        player.xRotO = lockedPitch;
        player.yHeadRotO = lockedYaw;
        player.yBodyRotO = lockedYaw;
    }

    public static void clearParalysisLookLock(CompoundTag persistentData) {
        persistentData.remove(PARALYSIS_LOCK_YAW_KEY);
        persistentData.remove(PARALYSIS_LOCK_PITCH_KEY);
    }

    @Mod.EventBusSubscriber(modid = NeoPrism.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModBuss {

        @SubscribeEvent
        public static void registerAttributes(EntityAttributeCreationEvent event) {
            event.put(NeoPrismEntities.SHARD_LIZARD_SCOUT.get(), ShardLizardScout.createAttributes().build());
            event.put(NeoPrismEntities.SHARD_LIZARD_CHARGER.get(), ShardLizardCharger.createAttributes().build());
            event.put(NeoPrismEntities.SHARD_LIZARD_SLASHER.get(), ShardLizardSlasher.createAttributes().build());
            event.put(NeoPrismEntities.SHARD_LIZARD_THRASHER.get(), ShardLizardThrasher.createAttributes().build());
            event.put(NeoPrismEntities.SHARD_LIZARD_SPIKE_THROWER.get(), ShardLizardSpikeThrower.createAttributes().build());
            event.put(NeoPrismEntities.SHARD_LIZARD_COMMANDER.get(), ShardLizardCommander.createAttributes().build());
        }
    }
}