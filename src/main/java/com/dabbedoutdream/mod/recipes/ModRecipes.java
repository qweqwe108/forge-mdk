package com.dabbedoutdream.mod.recipes;

import com.dabbedoutdream.mod.items.ModItems;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class ModRecipes {
    public static void register() {
        // Edible: 1 bud + 1 sugar + 1 wheat -> 1 dab brownie
        GameRegistry.addShapelessRecipe(
                new ItemStack(ModItems.dabBrownie, 1),
                new ItemStack(ModItems.processedBud),
                new ItemStack(Items.sugar),
                new ItemStack(Items.wheat)
        );

        // Wax press: 4 processed buds -> 1 dab wax
        GameRegistry.addShapelessRecipe(
                new ItemStack(ModItems.dabWax, 1),
                new ItemStack(ModItems.processedBud),
                new ItemStack(ModItems.processedBud),
                new ItemStack(ModItems.processedBud),
                new ItemStack(ModItems.processedBud)
        );
    }
}
