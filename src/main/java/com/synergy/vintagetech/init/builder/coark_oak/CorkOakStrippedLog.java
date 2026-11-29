package com.synergy.vintagetech.init.builder.coark_oak;

import com.synergy.vintagetech.api.factories.trees.builder.GrowingStrippableBlock;
import com.synergy.vintagetech.init.types.zTrees;

import net.minecraft.world.level.block.Block;

public class CorkOakStrippedLog extends GrowingStrippableBlock {

    public CorkOakStrippedLog(Properties p) {
        super(p);
    }

    @Override
    protected Block getLog() {
        return zTrees.CORK_OAK.getLog().get();
    }

    @Override
    protected Block getLeaves() {
        return zTrees.CORK_OAK.getLeaves().get();
    }

}
