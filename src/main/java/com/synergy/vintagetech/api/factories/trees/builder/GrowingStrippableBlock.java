package com.synergy.vintagetech.api.factories.trees.builder;

import com.devdyna.cakesticklib.api.RandomUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;

public abstract class GrowingStrippableBlock extends ThinPillarBlock {

    public GrowingStrippableBlock(Properties p) {
        super(p.randomTicks());
    }

    protected abstract Block getLog();

    protected abstract Block getLeaves();

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);

        var axis = state.getValue(RotatedPillarBlock.AXIS);

        if (axis.isHorizontal())
            return;

        if (!level.getBlockState(pos.above()).is(getLog())
                && !level.getBlockState(pos.below()).is(getLog()))
            return;

        var flag = false;

        for (var dir : Direction.Plane.HORIZONTAL) {

            if (flag)
                break;

            var facing = pos.relative(dir);

            for (var i = 1; i <= 10; i++) {
                if (level.getBlockState(facing.above(i)).is(getLeaves())) {
                    flag = true;
                    break;
                }
            }

        }

        if (flag)
            if (RandomUtil.chance(level, 25))
                level.setBlockAndUpdate(pos, getLog().defaultBlockState().setValue(AXIS, axis));

    }

}
