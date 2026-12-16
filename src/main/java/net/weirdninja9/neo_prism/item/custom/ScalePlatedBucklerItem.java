package net.weirdninja9.neo_prism.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.weirdninja9.neo_prism.init.NeoPrismItems;
import net.weirdninja9.neo_prism.item.ModArmorMaterials;
import net.weirdninja9.neo_prism.util.TooltipHelper;

import javax.annotation.Nullable;
import java.util.List;

public class ScalePlatedBucklerItem extends ShieldItem {

    public ScalePlatedBucklerItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 72000;
    }

    @Override
    public boolean isValidRepairItem(ItemStack toRepair, ItemStack repairWith) {
        return repairWith.is(NeoPrismItems.ALL.get("lizard_scale").get()) || super.isValidRepairItem(toRepair, repairWith);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        // 1. Short flavor lore always visible
        TooltipHelper.addLore(tooltipComponents, "tooltip.neo_prism.scale_plated_buckler.lore", ChatFormatting.GRAY);
        TooltipHelper.addSpacer(tooltipComponents);

        // 2. Expand full mechanics when holding Shift
        if (TooltipHelper.showDetailsOnShift(tooltipComponents)) {
            TooltipHelper.addHeader(tooltipComponents, "tooltip.neo_prism.misc.passive_effects", ChatFormatting.GOLD);

            // Core blocking & deflection abilities
            TooltipHelper.addAbility(tooltipComponents, "tooltip.neo_prism.scale_plated_buckler.ability1", ChatFormatting.AQUA);
            TooltipHelper.addProcChance(tooltipComponents, 50, "tooltip.neo_prism.scale_plated_buckler.deflect_proc", "tooltip.neo_prism.scale_plated_buckler.ability2.name", ChatFormatting.AQUA, ChatFormatting.DARK_GRAY);

            TooltipHelper.addSpacer(tooltipComponents);

            // Dynamic Scout Kinship tracker (counts equipped Lizard Scale Armor pieces)
            Player player = Minecraft.getInstance().player;
            int equippedScalePieces = 0;
            if (player != null) {
                for (ItemStack armor : player.getArmorSlots()) {
                    if (armor.getItem() instanceof ArmorItem armorItem && armorItem.getMaterial() == ModArmorMaterials.LIZARD_SCALE) {
                        equippedScalePieces++;
                    }
                }
            }

            TooltipHelper.addSetBonusStatus(
                    tooltipComponents,
                    player,
                    "tooltip.neo_prism.scale_plated_buckler.kinship_title",
                    equippedScalePieces,
                    2
            );
            TooltipHelper.addBullet(
                    tooltipComponents,
                    "tooltip.neo_prism.scale_plated_buckler.kinship_desc",
                    ChatFormatting.GREEN,
                    ChatFormatting.GRAY
            );
        }

        super.appendHoverText(stack, level, tooltipComponents, isAdvanced);
    }
}