package net.weirdninja9.neo_prism.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class AncientRepstoneKeyItem extends Item implements KeyItem {
    private final int level;

    public AncientRepstoneKeyItem(Properties properties, int level) {
        super(properties);
        this.level = level;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag ssAdvanced) {
        tooltipComponents.add(Component.translatable("tooltip.neo_prism.ancient_repstone_key").withStyle(ChatFormatting.DARK_GREEN));
        super.appendHoverText(stack, level, tooltipComponents, ssAdvanced);
    }

    @Override
    public int getKeyLevel() {
        return level;
    }
}