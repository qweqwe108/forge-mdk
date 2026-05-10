package com.dabbedoutdream.mod.villagers;

import net.minecraft.block.Block;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces;

import java.util.List;
import java.util.Random;

/**
 * Custom village structure piece -- a small "Dab Dealer Hut" that always spawns
 * a profession-1337 villager inside. Built from common vanilla blocks so it
 * blends with any pack.
 *
 * Required by Forge 1.7.10 village generator: must have a public no-arg
 * constructor + a static `buildComponent` factory.
 */
public class DabDealerHut extends StructureVillagePieces.House1 {

    /** Local cache of average ground level -- avoids relying on parent's
     *  obfuscated SRG field (field_143015_k) which can shift across MDK
     *  mapping versions. */
    private int groundLevel = -1;

    public DabDealerHut() {}

    public DabDealerHut(StructureVillagePieces.Start start, int type,
                        Random rand, StructureBoundingBox box, int coordBaseMode) {
        super(start, type, rand, box, coordBaseMode);
    }

    public static DabDealerHut buildComponent(StructureVillagePieces.Start start, List pieces,
                                              Random rand, int x, int y, int z, int coordBaseMode, int type) {
        StructureBoundingBox box = StructureBoundingBox.getComponentToAddBoundingBox(
                x, y, z, 0, 0, 0, 6, 6, 7, coordBaseMode);
        return canVillageGoDeeper(box) && StructureComponent.findIntersecting(pieces, box) == null
                ? new DabDealerHut(start, type, rand, box, coordBaseMode) : null;
    }

    @Override
    public boolean addComponentParts(World world, Random rand, StructureBoundingBox box) {
        if (this.groundLevel < 0) {
            this.groundLevel = this.getAverageGroundLevel(world, box);
            if (this.groundLevel < 0) return true;
            this.boundingBox.offset(0, this.groundLevel - this.boundingBox.maxY + 5, 0);
        }

        Block planks = Blocks.planks;
        Block log = Blocks.log;
        Block glass = Blocks.glass_pane;
        Block door = Blocks.wooden_door;

        // Floor
        this.fillWithBlocks(world, box, 0, 0, 0, 5, 0, 6, planks, planks, false);
        // Walls
        this.fillWithBlocks(world, box, 0, 1, 0, 0, 4, 6, log, log, false);
        this.fillWithBlocks(world, box, 5, 1, 0, 5, 4, 6, log, log, false);
        this.fillWithBlocks(world, box, 1, 1, 0, 4, 4, 0, planks, planks, false);
        this.fillWithBlocks(world, box, 1, 1, 6, 4, 4, 6, planks, planks, false);
        // Roof (flat planks)
        this.fillWithBlocks(world, box, 0, 5, 0, 5, 5, 6, planks, planks, false);
        // Hollow interior
        this.fillWithBlocks(world, box, 1, 1, 1, 4, 3, 5, Blocks.air, Blocks.air, false);
        // Windows
        this.placeBlockAtCurrentPosition(world, glass, 0, 1, 2, 3, box);
        this.placeBlockAtCurrentPosition(world, glass, 5, 2, 4, 0, box);
        // Door
        this.placeDoorAtCurrentPosition(world, box, rand, 2, 1, 0, this.getMetadataWithOffset(door, 1));
        // Light
        this.placeBlockAtCurrentPosition(world, Blocks.torch, 0, 2, 3, 3, box);

        // Spawn the dealer
        this.spawnVillagers(world, box, 2, 1, 3, 1);
        return true;
    }

    @Override
    protected int getVillagerType(int count) {
        return DabDealerVillager.villagerId;
    }

    @Override
    protected void func_143012_a(NBTTagCompound tag) { super.func_143012_a(tag); }

    @Override
    protected void func_143011_b(NBTTagCompound tag) { super.func_143011_b(tag); }
}
