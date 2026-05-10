package com.dabbedoutdream.mod.items;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

/**
 * Edible. Longer, stronger effects than smoking -- slower onset is implied
 * via duration. Crafted from processed bud + sugar + wheat (see ModRecipes).
 */
public class ItemDabBrownie extends ItemFood {
    public ItemDabBrownie() {
        super(6, 0.8f, false);
        setAlwaysEdible();
        setCreativeTab(com.dabbedoutdream.mod.creativetab.ModCreativeTab.DOD_TAB);
    }

    @Override
    protected void onFoodEaten(ItemStack stack, World world, EntityPlayer player) {
        super.onFoodEaten(stack, world, player);
        world.playSoundAtEntity(player, "dabbedoutdream:munch", 1.0F, 1.0F);
        if (!world.isRemote) {
            player.addPotionEffect(new PotionEffect(Potion.nightVision.id, 90 * 20, 0));
            player.addPotionEffect(new PotionEffect(Potion.regeneration.id, 8 * 20, 0));
            player.addPotionEffect(new PotionEffect(Potion.confusion.id, 20 * 20, 0));
            player.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 30 * 20, 0));
        }
    }
}
