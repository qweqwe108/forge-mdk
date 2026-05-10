package com.dabbedoutdream.mod.blocks;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;

public class ModBlocks {
    public static Block dabCrop;

    public static void register() {
        dabCrop = new BlockDabCrop().setBlockName("dab_crop");
        GameRegistry.registerBlock(dabCrop, "dab_crop");
    }
}
