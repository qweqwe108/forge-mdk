package com.dabbedoutdream.mod.items;

import com.dabbedoutdream.mod.creativetab.ModCreativeTab;
import com.dabbedoutdream.mod.crops.CropNameRng;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import java.util.List;

/**
 * Raw harvested crop. Cosmetic RNG name variant is shown in tooltip.
 * Stats are intentionally identical across variants (MVP scope).
 */
public class ItemRawCrop extends Item {
    public ItemRawCrop() {
        setCreativeTab(ModCreativeTab.DOD_TAB);
        setMaxStackSize(64);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    @Override
    public void addInformation(ItemStack stack, EntityPlayer player, List list, boolean advanced) {
        list.add("\u00A77Variant: \u00A7a" + CropNameRng.variantFor(stack));
        list.add("\u00A78Dry or smelt to process.");
    }
}
