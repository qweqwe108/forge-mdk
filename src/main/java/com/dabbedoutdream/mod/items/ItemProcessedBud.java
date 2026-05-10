package com.dabbedoutdream.mod.items;

import com.dabbedoutdream.mod.creativetab.ModCreativeTab;
import com.dabbedoutdream.mod.crops.CropNameRng;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

import java.util.List;

/**
 * Right-click to "smoke" a bud. Applies short, mellow effects so the core
 * client promise ("can I smoke the product?") is delivered.
 */
public class ItemProcessedBud extends Item {
    public ItemProcessedBud() {
        setMaxStackSize(64);
        setCreativeTab(ModCreativeTab.DOD_TAB);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    @Override
    public void addInformation(ItemStack stack, EntityPlayer player, List list, boolean advanced) {
        list.add("\u00A77Strain: \u00A7d" + CropNameRng.variantFor(stack));
        list.add("\u00A78Right-click to smoke. Sell to a Dab Dealer.");
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        world.playSoundAtEntity(player, "dabbedoutdream:smoke", 1.0F, 1.0F);
        if (!world.isRemote) {
            // Mellow "high": night vision + saturation, mild slowness/nausea for flavor.
            player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 30 * 20, 0));
            player.addPotionEffect(new PotionEffect(23, 6 * 20, 0)); // 23 = saturation (no public field in 1.7.10)
            player.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 8 * 20, 0));
            player.addPotionEffect(new PotionEffect(Potion.confusion.id, 6 * 20, 0));
        }
        if (!player.capabilities.isCreativeMode) {
            --stack.stackSize;
        }
        return stack;
    }
}
