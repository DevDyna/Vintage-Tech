package com.synergy.vintagetech.init.builder.basket;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;

public class BasketRenderer<BE extends BasketBE> implements BlockEntityRenderer<BE, BasketRenderState> {

    protected final ItemModelResolver itemModels;

    public BasketRenderer(BlockEntityRendererProvider.Context ctx) {
        this.itemModels = ctx.itemModelResolver();
    }

    @Override
    public BasketRenderState createRenderState() {
        return new BasketRenderState();
    }

    @Override
    public void extractRenderState(BE be, BasketRenderState state, float partialTicks, Vec3 cameraPosition,
            CrumblingOverlay overlay) {

        BlockEntityRenderState.extractBase(be, state, overlay);

        var storage = be.getItemStorage();

        if (storage != null)
            for (var i = 0; i < BasketBE.INVENTORY_SLOTS; i++) {
                var item = storage.getResource(i).toStack(storage.getAmountAsInt(i));
                state.items[i] = item;
                itemModels.updateForTopItem(state.renders[i], item, ItemDisplayContext.GROUND, be.getLevel(), null, 0);
            }

        state.dir = be.getBlockState().getValue(BasketBlock.FACING);

    }

    @Override
    public void submit(BasketRenderState state, PoseStack stack, SubmitNodeCollector collector,
            CameraRenderState camera) {

                //TODO rework to be less wanky

        // for (int i = 0; i < BasketBE.INVENTORY_SLOTS; i++) {
        //     if (state.items[i].isEmpty())
        //         continue;

          

        //     // SimpleItemRender.of()
        //     //         .move(x, y, z)
        //     //         .rotateXP(90)
        //     //         .rotateYN(seed)
        //     //         .scale(0.30f, 0.30f, 0.30f)
        //     //         .build(state, state.renders[i], stack, collector);
        // }
    }

}
