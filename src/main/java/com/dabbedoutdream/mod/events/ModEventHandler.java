package com.dabbedoutdream.mod.events;

import com.dabbedoutdream.mod.villagers.DabDealerVillager;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraftforge.event.entity.player.EntityInteractEvent;

/**
 * Plays the "cash" SFX when a player right-clicks a Dab Dealer villager
 * (i.e. opens the trade UI). Forge 1.7.10 has no clean trade-completed
 * event without a custom GUI, so opening the trade window is the closest
 * practical hook -- note this means the sound fires whenever the player
 * opens the dealer's shop, not only on a completed trade.
 *
 * Server-side guard: EntityInteractEvent fires on both sides in 1.7.10.
 * We only call playSoundAtEntity on the server because it handles
 * client-side propagation automatically; firing on both sides would
 * double-play the sound and risk a client/server desync.
 */
public class ModEventHandler {

    @SubscribeEvent
    public void onEntityInteract(EntityInteractEvent event) {
        if (event.entityPlayer == null || event.entityPlayer.worldObj.isRemote) return;
        if (event.target instanceof EntityVillager) {
            EntityVillager v = (EntityVillager) event.target;
            if (v.getProfession() == DabDealerVillager.villagerId) {
                event.entityPlayer.worldObj.playSoundAtEntity(
                        event.entityPlayer, "dabbedoutdream:cash", 0.8F, 1.0F);
            }
        }
    }
}
