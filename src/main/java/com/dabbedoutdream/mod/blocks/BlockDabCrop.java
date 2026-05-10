package com.dabbedoutdream.mod.blocks;

import com.dabbedoutdream.mod.DabbedOutDream;
import com.dabbedoutdream.mod.items.ModItems;
import net.minecraft.block.BlockCrops;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Random;

/**
 * Dab Plant crop block.
 *
 * MVP scope:
 *  - 4 growth stages (BlockCrops default, indices 0..7 collapsed to 4 textures)
 *  - Light level check (vanilla BlockCrops growth requires light >= 9)
 *  - Optional water proximity bonus (Block.updateTick override below)
 *  - Drops: 1 raw crop + 0..2 seeds at full growth, otherwise 1 seed
 *
 * Future expansion hooks (NOT implemented):
 *  - genetics / variant traits stored in TileEntity
 *  - soil quality + nutrients
 *  - grow-light block detection
 */
public class BlockDabCrop extends BlockCrops {

    private IIcon[] icons;

    public BlockDabCrop() {
        super();
        setBlockTextureName(DabbedOutDream.MODID + ":dab_crop");
    }

    @Override
    protected Item func_149866_i() { return ModItems.dabSeed; }     // seed drop

    @Override
    protected Item func_149865_P() { return ModItems.rawCrop; }     // produce drop

    @Override
    public void updateTick(World world, int x, int y, int z, Random rand) {
        // Vanilla growth (light >= 9). Add small water-proximity bonus tick.
        super.updateTick(world, x, y, z, rand);
        if (isWaterNearby(world, x, y, z) && rand.nextInt(3) == 0) {
            int meta = world.getBlockMetadata(x, y, z);
            if (meta < 7) world.setBlockMetadataWithNotify(x, y, z, meta + 1, 2);
        }
    }

    private boolean isWaterNearby(World world, int x, int y, int z) {
        for (int dx = -2; dx <= 2; dx++)
            for (int dz = -2; dz <= 2; dz++)
                if (world.getBlock(x + dx, y - 1, z + dz).getMaterial() == net.minecraft.block.material.Material.water)
                    return true;
        return false;
    }

    @Override
    @SuppressWarnings("unchecked")
    public java.util.ArrayList<net.minecraft.item.ItemStack> getDrops(World world, int x, int y, int z, int meta, int fortune) {
        ArrayList<net.minecraft.item.ItemStack> drops = new ArrayList<net.minecraft.item.ItemStack>();
        Random rand = world instanceof World ? world.rand : new Random();
        if (meta >= 7) {
            drops.add(new net.minecraft.item.ItemStack(ModItems.rawCrop, 1));
            int extraSeeds = rand.nextInt(3); // 0..2
            if (extraSeeds > 0) drops.add(new net.minecraft.item.ItemStack(ModItems.dabSeed, extraSeeds));
        } else {
            drops.add(new net.minecraft.item.ItemStack(ModItems.dabSeed, 1));
        }
        return drops;
    }

    @Override
    public void registerBlockIcons(IIconRegister reg) {
        icons = new IIcon[4];
        for (int i = 0; i < 4; i++) {
            icons[i] = reg.registerIcon(DabbedOutDream.MODID + ":dab_crop_stage_" + i);
        }
    }

    @Override
    public IIcon getIcon(int side, int meta) {
        // collapse 8 vanilla growth meta values into 4 visual stages
        int stage = meta >> 1;
        if (stage < 0) stage = 0;
        if (stage > 3) stage = 3;
        return icons[stage];
    }
}
