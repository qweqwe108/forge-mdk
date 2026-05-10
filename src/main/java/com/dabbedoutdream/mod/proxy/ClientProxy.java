package com.dabbedoutdream.mod.proxy;

import com.dabbedoutdream.mod.villagers.DabDealerVillager;

public class ClientProxy extends CommonProxy {
    @Override
    public void registerRenderers() {
        DabDealerVillager.registerClientSkin();
    }
}
