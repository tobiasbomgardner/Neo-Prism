package net.weirdninja9.neo_prism.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.weirdninja9.neo_prism.NeoPrism;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                                @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, NeoPrism.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        /*example use for custom class tags, adding the ORES tag at the end:
        this.tag(ModTags.Blocks.NEEDS_RED_TOOL).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get()).addTag(Tags.Blocks.ORES);


        Examples for Minecraft/Forge tags:
        this.tag(BlockTags.NEEDS_STONE_TOOL).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get());
        this.tag(BlockTags.NEEDS_IRON_TOOL).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get());
        this.tag(BlockTags.NEEDS_DIAMOND_TOOL).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get());
        this.tag(BlockTags.MINEABLE_WITH_AXE).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get());
        this.tag(BlockTags.MINEABLE_WITH_SHOVEL).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get());
        this.tag(BlockTags.MINEABLE_WITH_HOE).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get());

        Forge specials:
        this.tag(Tags.Blocks.NEEDS_WOOD_TOOL).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get());
        this.tag(Tags.Blocks.NEEDS_GOLD_TOOL).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get());
        this.tag(Tags.Blocks.NEEDS_NETHERITE_TOOL).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get());

        This one shall demonstrate many entries:
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(NeoPrismBlocks.ALL.get("BLOCK_NAME").get(),
                NeoPrismBlocks.ALL.get("BLOCK_NAME").get(),
                NeoPrismBlocks.ALL.get("BLOCK_NAME").get(),
                NeoPrismBlocks.ALL.get("BLOCK_NAME").get()
        );
        */
    }
}