package com.synergy.vintagetech.common;

import com.devdyna.cakesticklib.api.RandomUtil;
import com.devdyna.cakesticklib.api.utils.x;
import com.synergy.vintagetech.init.types.zItems;
import com.synergy.vintagetech.init.types.zTrees;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.level.BlockEvent;

public class CorkOakEvent {

    @SubscribeEvent
    public static void corkStrippingDropEvent(BlockEvent.BlockToolModificationEvent event) {

        if (!(event.getLevel() instanceof Level level))
            return;

        if (event.getItemAbility() == ItemAbilities.AXE_STRIP) {

            if (level.isClientSide())
                return;

            // TODO config?
            // if (!Config.COPPER_SCRAPPING_EVENT.get())
            // return;

            if (event.getState().is(zTrees.CORK_OAK.getLog().get()))
                if (RandomUtil.chance(level, 0.75f))
                    Block.popResource(level, event.getPos().relative(event.getContext().getClickedFace()),
                            x.item(zItems.CORK.get(), 2));

        }

    }

}
