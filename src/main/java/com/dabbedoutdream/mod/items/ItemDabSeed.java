package com.dabbedoutdream.mod.items;

import com.dabbedoutdream.mod.blocks.ModBlocks;
import com.dabbedoutdream.mod.creativetab.ModCreativeTab;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemSeeds;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

/**
 * Plantable seed. ModBlocks.register() runs before ModItems.register(),
 * so the crop reference is real here (no fallback to wheat).
 */
public class ItemDabSeed extends ItemSeeds {
    public ItemDabSeed() {
        super(ModBlocks.dabCrop, Blocks.farmland);
        setCreativeTab(ModCreativeTab.DOD_TAB);
    }

    @Override
    public boolean onItemUse(ItemStack stack, EntityPlayer player, World world,
                             int x, int y, int z, int side, float hx, float hy, float hz) {
        if (side != 1) return false;
        if (!player.canPlayerEdit(x, y, z, side, stack) ||
            !player.canPlayerEdit(x, y + 1, z, side, stack)) return false;

        Block soil = world.getBlock(x, y, z);
        if (soil == Blocks.farmland && world.isAirBlock(x, y + 1, z)) {
            world.setBlock(x, y + 1, z, ModBlocks.dabCrop);
            --stack.stackSize;
            return true;
        }
        return false;
    }
}
