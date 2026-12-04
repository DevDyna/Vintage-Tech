package com.synergy.vintagetech;

import com.synergy.vintagetech.common.*;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;

public class GameEvents {

    public static void build(IEventBus bus, ModContainer c) {

        bus.addListener(Capability::register);
        bus.register(CreativeTabs.class);
        NeoForge.EVENT_BUS.register(RecipeSender.class);
        NeoForge.EVENT_BUS.register(ItemToolTipped.class);
        NeoForge.EVENT_BUS.register(CorkOakEvent.class);
        bus.addListener(FlowerPotRegistry::register);
        bus.addListener(BlockEntityTypeModifiers::register);

    }

}
