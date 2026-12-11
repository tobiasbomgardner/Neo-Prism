package net.weirdninja9.neo_prism.compat;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import net.minecraft.resources.ResourceLocation;
import net.weirdninja9.neo_prism.NeoPrism;

@JeiPlugin
public class JEIPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(NeoPrism.MOD_ID, "jei_plugin");
    }
}