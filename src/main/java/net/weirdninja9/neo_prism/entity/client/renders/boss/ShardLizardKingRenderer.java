package net.weirdninja9.neo_prism.entity.client.renders.boss;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.weirdninja9.neo_prism.entity.client.ModModelLayers;
import net.weirdninja9.neo_prism.entity.entities.mobs.boss.ShardLizardKing;

public class ShardLizardKingRenderer extends MobRenderer<ShardLizardKing, ShardLizardKingModel<ShardLizardKing>> {

    public ShardLizardKingRenderer(EntityRendererProvider.Context context) {
        super(context, new ShardLizardKingModel<>(context.bakeLayer(ModModelLayers.SHARD_LIZARD_KING_LAYER)), 1f);
        addLayer(new ShardLizardKingRenderer.KingEmissiveLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(ShardLizardKing entity) {
        boolean isPhase2 = entity.getPhase() != 1;
    }
}