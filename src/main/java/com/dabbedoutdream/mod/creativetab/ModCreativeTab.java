package com.dabbedoutdream.mod.creativetab;

import com.dabbedoutdream.mod.items.ModItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ModCreativeTab {
    public static final CreativeTabs DOD_TAB = new CreativeTabs("dabbedOutDream") {
        @Override
        public Item getTabIconItem() {
            return ModItems.dabSeed != null ? ModItems.dabSeed : net.minecraft.init.Items.wheat_seeds;
        }
    };
}
