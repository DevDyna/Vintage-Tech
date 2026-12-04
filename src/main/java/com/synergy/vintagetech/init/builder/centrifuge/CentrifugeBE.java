package com.synergy.vintagetech.init.builder.centrifuge;

import java.util.Optional;

import com.devdyna.cakesticklib.api.RandomUtil;
import com.devdyna.cakesticklib.api.attachments.blockentity.*;
import com.devdyna.cakesticklib.api.primitive.Ticker;
import com.devdyna.cakesticklib.api.templates.SynchedBlockEntity;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.registry.LibHandlers;
import com.synergy.vintagetech.api.factories.handlers.TransmissionHandler;
import com.synergy.vintagetech.api.factories.handlers.TreeTapHandler;
import com.synergy.vintagetech.api.inputs.CentrifugeInput;
import com.synergy.vintagetech.init.builder.centrifuge.recipe.CentrifugeRecipe;
import com.synergy.vintagetech.init.types.zBlockEntities;
import com.synergy.vintagetech.init.types.zRecipeTypes;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class CentrifugeBE extends SynchedBlockEntity
        implements ItemStorageBlock, NoGuiStorage, SimpleFluidStorage, DropCollector, TreeTapHandler, TickerDelay,
        TransmissionHandler {

    public static final int ITEM_INPUT = 0;
    public static final int ITEM_OUTPUT = 1;

    public static final int FLUID_TANK = 0;

    private int multiplier = 1;

    public CentrifugeBE(BlockPos pos, BlockState state) {
        super(zBlockEntities.CENTRIFUGE.get(), pos, state);
    }

    @Override
    public ItemStack insertItem(ItemStack i) {
        return simpleInsertItem(i, ITEM_INPUT);
    }

    @Override
    public ItemStack extractItem() {

        var extracted = simpleExtractItemByIndex(ITEM_OUTPUT);

        if (extracted.isEmpty())
            extracted = simpleExtractItemByIndex(ITEM_INPUT);

        return extracted;
    }

    @Override
    public void update() {
        super.update();

        if (ticker != null)
            ticker = null;

    }

    private Ticker ticker = null;

    @Override
    public void tickBoth() {

        if (!isAxlePowered())
            return;

        if (getFluidStorage() == null)
            return;

        if (getFluidStorage().size() <= 0)
            return;

        var fluid = x.fluid(getFluidStorage().getResource(FLUID_TANK).getFluid(),
                getFluidStorage().getAmountAsInt(FLUID_TANK));

        if (fluid.isEmpty()) {
            multiplier = 1;
            ticker = null;
            return;
        }

        if (getItemStorage() == null)
            return;

        var item = getStackInSlot(ITEM_INPUT);

        if (item.isEmpty()) {
            multiplier = 1;
            ticker = null;
            return;
        }

        if (level.isClientSide())
            return;

        Optional<RecipeHolder<CentrifugeRecipe>> r = level.getServer().getRecipeManager()
                .getRecipeFor(zRecipeTypes.CENTRIFUGE.getType(),
                        new CentrifugeInput(fluid, item), level);

        if (r.isEmpty()) {
            multiplier = 1;
            ticker = null;
            return;
        }

        var recipe = r.get().value();

        if (recipe.getInputFluid().amount() > fluid.amount())
            return;

        if (recipe.getItemInput().count() > item.count())
            return;

        multiplier = Math.min(item.count() / recipe.getItemInput().count(),
                fluid.amount() / recipe.getInputFluid().amount());

        if (item.count() < recipe.getItemInput().count() * multiplier)
            return;

        if (fluid.amount() % recipe.getInputFluid().amount() != 0)
            return;

        if (recipe.getOutputFluid() != null)
            if (recipe.getOutputFluid().amount() * multiplier > getTankCapacity())
                return;

        if (recipe.getOutputItem() != null)
            if (!getStackInSlot(ITEM_OUTPUT).isEmpty())
                if (getItemStorage().getResource(ITEM_OUTPUT).is(recipe.getOutputItem().item().item()))
                    if ((recipe.getOutputItem().item().count() * multiplier)
                            + getItemStorage().getAmountAsInt(ITEM_OUTPUT) > getItemStorage().getCapacityAsInt(
                                    ITEM_OUTPUT,
                                    getItemStorage().getResource(ITEM_OUTPUT)))
                        return;

        if (ticker == null)
            ticker = Ticker.of(recipe.getTicks() * multiplier);

        if (ticker.commit()) {
            try (var tx = Transaction.openRoot()) {

                getFluidStorage().extract(FLUID_TANK, FluidResource.of(fluid),
                        recipe.getInputFluid().amount() * multiplier, tx);

                if (recipe.getOutputFluid() != null)
                    getFluidStorage().insert(FLUID_TANK, FluidResource.of(recipe.getOutputFluid()),
                            recipe.getOutputFluid().amount() * multiplier, tx);

                getItemStorage().extract(ITEM_INPUT, ItemResource.of(item),
                        recipe.getItemInput().count() * multiplier, tx);

                if (recipe.getOutputItem() != null)
                    for (int i = 0; i < multiplier; i++)
                        if (RandomUtil.chance(level, recipe.getOutputItem().chance()))
                            getItemStorage().insert(ITEM_OUTPUT, ItemResource.of(recipe.getOutputItem().item()),
                                    recipe.getOutputItem().item().count(), tx);

                tx.commit();
            }

            ticker = null;
        }

    }

    @Override
    public ItemStacksResourceHandler getItemStorage() {
        return getData(LibHandlers.ITEM_STORAGE);
    }

    @Override
    public int getSlots() {
        return 2;
    }

    @Override
    public FluidStacksResourceHandler getFluidStorage() {
        return getData(LibHandlers.FLUID_STORAGE);
    }

    @Override
    public int getTankCapacity() {
        return 16_000;
    }

    @Override
    public int getTanks() {
        return 1;
    }

    @Override
    public Ticker getTicker() {
        return ticker;
    }

    @Override
    public float getMultiplier() {
        return 1.0f / multiplier;
    }

    @Override
    public TimerStyle getStyle() {
        return TimerStyle.PROGRESS_BAR;
    }

}
