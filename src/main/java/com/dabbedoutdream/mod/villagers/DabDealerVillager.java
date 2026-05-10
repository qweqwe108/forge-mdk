package com.dabbedoutdream.mod.villagers;

import com.dabbedoutdream.mod.DabbedOutDream;
import com.dabbedoutdream.mod.items.ModItems;
import cpw.mods.fml.common.registry.VillagerRegistry;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.gen.structure.StructureVillagePieces;

import java.util.List;
import java.util.Random;

/**
 * Custom "Dab Dealer" villager profession.
 * - Trades the bud economy.
 * - Spawns inside generated villages via a custom DabDealerHut structure piece.
 */
public class DabDealerVillager implements VillagerRegistry.IVillageTradeHandler,
                                          VillagerRegistry.IVillageCreationHandler {

    public static int villagerId = 1337;
    private static final ResourceLocation SKIN =
            new ResourceLocation(DabbedOutDream.MODID, "textures/entity/dab_dealer.png");

    public static void register() {
        VillagerRegistry.instance().registerVillagerId(villagerId);
        DabDealerVillager handler = new DabDealerVillager();
        VillagerRegistry.instance().registerVillageTradeHandler(villagerId, handler);
        VillagerRegistry.instance().registerVillageCreationHandler(handler);
        // Register the structure piece so the village generator can place it.
        net.minecraft.world.gen.structure.MapGenStructureIO.func_143031_a(DabDealerHut.class, "DODHut");
    }

    public static void registerClientSkin() {
        try {
            VillagerRegistry.instance().registerVillagerSkin(villagerId, SKIN);
        } catch (Throwable ignored) {}
    }

    @Override
    public void manipulateTradesForVillager(EntityVillager villager, MerchantRecipeList recipes, Random random) {
        recipes.add(new MerchantRecipe(
                new ItemStack(ModItems.processedBud, 4),
                new ItemStack(ModItems.dabbedDollar, 3)));
        recipes.add(new MerchantRecipe(
                new ItemStack(ModItems.dabbedDollar, 5),
                new ItemStack(ModItems.dabSeed, 2)));
        recipes.add(new MerchantRecipe(
                new ItemStack(ModItems.dabbedDollar, 8),
                new ItemStack(ModItems.dabSeed, 1),
                new ItemStack(ModItems.rawCrop, 1)));
        recipes.add(new MerchantRecipe(
                new ItemStack(ModItems.dabWax, 1),
                new ItemStack(ModItems.dabbedDollar, 6)));
        recipes.add(new MerchantRecipe(
                new ItemStack(ModItems.dabBrownie, 2),
                new ItemStack(ModItems.dabbedDollar, 4)));
    }

    // --- IVillageCreationHandler: registers our hut as a village piece ---
    @Override
    public StructureVillagePieces.PieceWeight getVillagePieceWeight(Random random, int size) {
        return new StructureVillagePieces.PieceWeight(DabDealerHut.class, 8, Math.max(1, Math.min(2, size + random.nextInt(2))));
    }

    @Override
    public Class<?> getComponentClass() {
        return DabDealerHut.class;
    }

    @Override
    @SuppressWarnings("rawtypes")
    public Object buildComponent(StructureVillagePieces.PieceWeight villagePiece, StructureVillagePieces.Start startPiece,
                                 List pieces, Random random, int x, int y, int z, int coordBaseMode, int type) {
        return DabDealerHut.buildComponent(startPiece, pieces, random, x, y, z, coordBaseMode, type);
    }
}
