package com.dabbedoutdream.mod.items;

import com.dabbedoutdream.mod.DabbedOutDream;
import com.dabbedoutdream.mod.creativetab.ModCreativeTab;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ModItems {

    public static Item rawCrop;
    public static Item processedBud;
    public static Item dabSeed;
    public static Item dabbedDollar;
    public static Item dabBrownie;
    public static Item dabWax;

    public static void register() {
        rawCrop = new ItemRawCrop()
                .setUnlocalizedName("raw_crop")
                .setTextureName(DabbedOutDream.MODID + ":raw_crop")
                .setCreativeTab(ModCreativeTab.DOD_TAB);
        processedBud = new ItemProcessedBud()
                .setUnlocalizedName("processed_bud")
                .setTextureName(DabbedOutDream.MODID + ":processed_bud")
                .setCreativeTab(ModCreativeTab.DOD_TAB);
        dabSeed = new ItemDabSeed()
                .setUnlocalizedName("dab_seed")
                .setTextureName(DabbedOutDream.MODID + ":dab_seed")
                .setCreativeTab(ModCreativeTab.DOD_TAB);
        dabbedDollar = new Item()
                .setUnlocalizedName("dabbed_dollar")
                .setTextureName(DabbedOutDream.MODID + ":dabbed_dollar")
                .setCreativeTab(ModCreativeTab.DOD_TAB);
        dabBrownie = new ItemDabBrownie()
                .setUnlocalizedName("dab_brownie")
                .setTextureName(DabbedOutDream.MODID + ":dab_brownie")
                .setCreativeTab(ModCreativeTab.DOD_TAB);
        dabWax = new ItemDabWax()
                .setUnlocalizedName("dab_wax")
                .setTextureName(DabbedOutDream.MODID + ":dab_wax")
                .setCreativeTab(ModCreativeTab.DOD_TAB);

        GameRegistry.registerItem(rawCrop, "raw_crop");
        GameRegistry.registerItem(processedBud, "processed_bud");
        GameRegistry.registerItem(dabSeed, "dab_seed");
        GameRegistry.registerItem(dabbedDollar, "dabbed_dollar");
        GameRegistry.registerItem(dabBrownie, "dab_brownie");
        GameRegistry.registerItem(dabWax, "dab_wax");

        // raw -> processed via furnace
        GameRegistry.addSmelting(rawCrop, new ItemStack(processedBud), 0.2f);
    }
}
