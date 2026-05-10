package com.dabbedoutdream.mod.crops;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

import java.util.Random;

/**
 * Cosmetic strain names. Parodies of well-known real strains so they read
 * as authentic without using the real names verbatim.
 */
public class CropNameRng {

    private static final String[] VARIANTS = {
        "OG Kushion", "Blue Scheme", "Sour Diesel Fuel", "Girl Scout Cookiez",
        "Granddaddy Purp", "Pineapple Distress", "White Widower", "Northern Lite",
        "Bruce Bannerman", "Wedding Pie", "Gorilla Goo #4", "Jack Hairier",
        "Strawberry Coughin'", "Lemon Hayes", "AK-420", "Chemmy Dog",
        "Purple Hayes", "Tangerine Daydream", "Maui Wowzers", "Skywalker OK"
    };

    private static final Random RNG = new Random();

    public static String variantFor(ItemStack stack) {
        if (stack == null) return VARIANTS[0];
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) {
            tag = new NBTTagCompound();
            stack.setTagCompound(tag);
        }
        if (!tag.hasKey("dod_variant")) {
            tag.setString("dod_variant", VARIANTS[RNG.nextInt(VARIANTS.length)]);
        }
        return tag.getString("dod_variant");
    }

    public static String randomVariant() {
        return VARIANTS[RNG.nextInt(VARIANTS.length)];
    }
}
