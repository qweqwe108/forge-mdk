package com.dabbedoutdream.mod;

import com.dabbedoutdream.mod.blocks.ModBlocks;
import com.dabbedoutdream.mod.items.ModItems;
import com.dabbedoutdream.mod.proxy.CommonProxy;
import com.dabbedoutdream.mod.recipes.ModRecipes;
import com.dabbedoutdream.mod.villagers.DabDealerVillager;
import com.dabbedoutdream.mod.events.ModEventHandler;
import cpw.mods.fml.common.Mod;
import net.minecraftforge.common.MinecraftForge;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = DabbedOutDream.MODID, name = DabbedOutDream.NAME, version = DabbedOutDream.VERSION)
public class DabbedOutDream {

    public static final String MODID = "dabbedoutdream";
    public static final String NAME = "DabbedOutDream";
    public static final String VERSION = "0.4.1-MVP";

    @Mod.Instance(MODID)
    public static DabbedOutDream instance;

    @SidedProxy(
        clientSide = "com.dabbedoutdream.mod.proxy.ClientProxy",
        serverSide = "com.dabbedoutdream.mod.proxy.CommonProxy"
    )
    public static CommonProxy proxy;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // Blocks MUST register before items: ItemDabSeed needs a real crop ref.
        ModBlocks.register();
        ModItems.register();
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        ModRecipes.register();
        DabDealerVillager.register();
        MinecraftForge.EVENT_BUS.register(new ModEventHandler());
        proxy.registerRenderers();
    }

    @EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        // reserved for future cross-mod integration
    }
}
