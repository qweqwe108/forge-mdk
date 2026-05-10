package com.dabbedoutdream.mod.items;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

import java.util.List;

/**
 * Concentrated "wax" produced by pressing 4 processed buds together.
 * Right-click for a stronger, shorter hit than raw bud.
 */
public class ItemDabWax extends Item {
    public ItemDabWax() {
        setCreativeTab(com.dabbedoutdream.mod.creativetab.ModCreativeTab.DOD_TAB);
        setMaxStackSize(16);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    @Override
    public void addInformation(ItemStack stack, EntityPlayer player, List list, boolean advanced) {
        list.add("\u00A76Concentrate \u00A78- pressed from 4 buds.");
        list.add("\u00A78Right-click to dab.");
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        world.playSoundAtEntity(player, "dabbedoutdream:dab", 1.0F, 1.0F);
        if (!world.isRemote) {
            player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 60 * 20, 0));
            player.addPotionEffect(new PotionEffect(23, 10 * 20, 1)); // 23 = saturation (no public field in 1.7.10)
            player.addPotionEffect(new PotionEffect(Potion.confusion.id, 15 * 20, 1));
            player.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 12 * 20, 1));
            player.addPotionEffect(new PotionEffect(Potion.jump.id, 30 * 20, 0));
        }
        if (!player.capabilities.isCreativeMode) {
            --stack.stackSize;
        }
        return stack;
    }
}
