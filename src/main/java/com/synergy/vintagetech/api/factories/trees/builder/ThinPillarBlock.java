package com.synergy.vintagetech.api.factories.trees.builder;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.core.Direction.Axis;

public class ThinPillarBlock extends RotatedPillarBlock {

    public ThinPillarBlock(Properties p) {
        super(p);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(AXIS)) {
            case Axis.X -> Shapes.box(0, 0.0625, 0.0625, 1, 0.9375, 0.9375);
            case Axis.Y -> Shapes.box(0.0625, 0, 0.0625, 0.9375, 1, 0.9375);
            case Axis.Z -> Shapes.box(0.0625, 0.0625, 0, 0.9375, 0.9375, 1);
        };
    }

}
