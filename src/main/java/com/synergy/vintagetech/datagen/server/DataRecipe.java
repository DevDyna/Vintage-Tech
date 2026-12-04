package com.synergy.vintagetech.datagen.server;

import static com.synergy.vintagetech.Main.MODULE_ID;

import java.util.concurrent.CompletableFuture;
import com.devdyna.cakesticklib.api.datagen.RecipeGenerators;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.common.recipes.jei_modifier.JeiModiferRecipeBuilder;
import com.devdyna.cakesticklib.setup.common.recipes.tool_durability.DurabilityConsumeBuilder;
import com.devdyna.cakesticklib.setup.registry.LibFluids;
import com.devdyna.cakesticklib.setup.registry.LibItems;
import com.devdyna.cakesticklib.setup.registry.LibTags;
import com.synergy.vintagetech.api.factories.beams.BeamFactory;
import com.synergy.vintagetech.api.factories.trees.TreeFactory;
import com.synergy.vintagetech.init.builder.centrifuge.recipe.CentrifugeBuilder;
import com.synergy.vintagetech.init.builder.crucible.recipe.CrucibleBuilder;
import com.synergy.vintagetech.init.builder.crushing_tub.recipe.CrushingTubBuilder;
import com.synergy.vintagetech.init.builder.drying_rack.recipe.DryingRackBuilder;
import com.synergy.vintagetech.init.builder.evaporation_basin.recipe.EvaporationBasinBuilder;
import com.synergy.vintagetech.init.builder.mechanical_farmland.recipe.FarmlandFuelsBuilder;
import com.synergy.vintagetech.init.builder.millstone.recipe.MillstoneBuilder;
import com.synergy.vintagetech.init.builder.treetap.recipe.TreeTapBuilder;
import com.synergy.vintagetech.init.types.zBlocks;
import com.synergy.vintagetech.init.types.zFluids;
import com.synergy.vintagetech.init.types.zItems;
import com.synergy.vintagetech.init.types.zTags;
import com.synergy.vintagetech.init.types.zTrees;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.Tags;

public class DataRecipe extends RecipeProvider implements RecipeGenerators {

        protected DataRecipe(Provider registries, RecipeOutput output) {
                super(registries, output);
        }

        @Override
        protected void buildRecipes() {

                for (var tree : TreeFactory.getAll()) {
                        planksFromLogs(tree.getPlanks().get(), tree.getItemTag(), 4);

                        DurabilityConsumeBuilder.of(registries)
                                        .tool(LibItems.SAW.get(), 4)
                                        .add(tree.getItemTag())
                                        .output(tree.getPlanks().get().asItem(), 6)
                                        .unlockedBy()
                                        .save(output);

                        stair(tree.getStairs().get(), tree.getPlanks().get(), output);
                        shelf(tree.getShelf().get(), tree.getStrippedLog().get());
                        slab(tree.getSlab().get(), tree.getPlanks().get(), output);

                        simplePacked(output, tree.getLog().get(), tree.getWood().get(), true, 3);
                        simplePacked(output, tree.getStrippedLog().get(), tree.getStrippedWood().get(), true, 3);

                        fenceBuilder(tree.getFence().get(), x.itemIngredient(tree.getPlanks().get()))
                                        .unlockedBy(getHasName(tree.getPlanks().get()), has(tree.getPlanks().get()))
                                        .save(output);

                        fenceGateBuilder(tree.getFenceGate().get(), x.itemIngredient(tree.getPlanks().get()))
                                        .unlockedBy(getHasName(tree.getPlanks().get()), has(tree.getPlanks().get()))
                                        .save(output);

                        doorBuilder(tree.getDoor().get(), x.itemIngredient(tree.getPlanks().get()))
                                        .unlockedBy(getHasName(tree.getPlanks().get()), has(tree.getPlanks().get()))
                                        .save(output);

                        trapdoorBuilder(tree.getTrapdoor().get(), x.itemIngredient(tree.getPlanks().get()))
                                        .unlockedBy(getHasName(tree.getPlanks().get()), has(tree.getPlanks().get()))
                                        .save(output);

                        pressurePlateBuilder(RecipeCategory.REDSTONE, tree.getPressurePlate().get(),
                                        x.itemIngredient(tree.getPlanks().get()))
                                        .unlockedBy(getHasName(tree.getPlanks().get()), has(tree.getPlanks().get()))
                                        .save(output);

                        buttonBuilder(tree.getButton().get(), x.itemIngredient(tree.getPlanks().get()))
                                        .unlockedBy(getHasName(tree.getPlanks().get()), has(tree.getPlanks().get()))
                                        .save(output);

                        signBuilder(tree.getSignItem().get(), x.itemIngredient(tree.getPlanks().get()))
                                        .unlockedBy(getHasName(tree.getPlanks().get()), has(tree.getPlanks().get()))
                                        .save(output);

                        hangingSign(tree.getHangingSignItem().get(), tree.getStrippedLog().get());
                }

                for (var beam : BeamFactory.getAll()) {
                        pillar(output, beam.beam_log().get(), beam.log().get(), 8);
                        pillar(output, beam.beam_stripped_log().get(), beam.log_stripped().get(), 8);

                        if (beam.isSpecial())
                                continue;

                        pillar(output, beam.beam_wood().get(),
                                        x.trasmute(beam.log().get(), rl -> rl.withPath(
                                                        p -> p.replace(beam.type().suffix4(), beam.type().suffix6()))),
                                        8);
                        pillar(output, beam.beam_stripped_wood().get(),
                                        x.trasmute(beam.log_stripped().get(),
                                                        rl -> rl.withPath(p -> p.replace(beam.type().suffix4(),
                                                                        beam.type().suffix6()))),
                                        8);

                        simplePacked(output, beam.beam_log().get(), beam.beam_wood().get(),
                                        true, 3);
                        simplePacked(output, beam.beam_stripped_log().get(),
                                        beam.beam_stripped_wood().get(), true, 3);

                }

                CrushingTubBuilder.of(registries)
                                .input(ItemTags.LEAVES)
                                .outputChance(Items.STICK, 0.5f)
                                .output(Fluids.WATER, 1000)
                                .unlockedBy(ItemTags.LEAVES, items)
                                .save(output);

                CrushingTubBuilder.of(registries)
                                .input(zItems.IRONBERRIES.get())
                                .outputChance(zItems.TINY_IRON_DUST.get(), 1.0f)
                                .output(zFluids.IRONBERRY_JUICE.getFluid(), 250)
                                .unlockedBy(zItems.IRONBERRIES.get())
                                .save(output);

                CrushingTubBuilder.of(registries)
                                .input(zItems.OLIVES.get())
                                .output(zFluids.OLIVE_OIL.getFluid(), 250)
                                .unlockedBy(zItems.OLIVES.get())
                                .save(output);

                EvaporationBasinBuilder.of(registries)
                                .fluid(Fluids.WATER, 125)
                                .output(zItems.SALT.get())
                                .unlockedBy(zBlocks.EVAPORATION_BASIN.get())
                                .save(output);

                EvaporationBasinBuilder.of(registries)
                                .fluid(LibFluids.LATEX.getFluid(), 125)
                                .output(zItems.GLUE.get())
                                .unlockedBy(getHasName(zBlocks.EVAPORATION_BASIN.get()),
                                                has(zBlocks.EVAPORATION_BASIN.get()))
                                .save(output);

                EvaporationBasinBuilder.of(registries)
                                .fluid(LibFluids.RESIN.getFluid(), 125)
                                .output(zItems.AMBER.get())
                                .unlockedBy(getHasName(zBlocks.EVAPORATION_BASIN.get()),
                                                has(zBlocks.EVAPORATION_BASIN.get()))
                                .save(output);

                EvaporationBasinBuilder.of(registries)
                                .fluid(LibFluids.CRUDE_OIL.getFluid(), 125)
                                .output(zItems.BITUMEN.get())
                                .unlockedBy(getHasName(zBlocks.EVAPORATION_BASIN.get()),
                                                has(zBlocks.EVAPORATION_BASIN.get()))
                                .save(output);

                EvaporationBasinBuilder.of(registries)
                                .fluid(LibFluids.SAP.getFluid(), 125)
                                .output(zItems.SAP.get())
                                .unlockedBy(getHasName(zBlocks.EVAPORATION_BASIN.get()),
                                                has(zBlocks.EVAPORATION_BASIN.get()))
                                .save(output);

                EvaporationBasinBuilder.of(registries)
                                .fluid(zFluids.IRONBERRY_JUICE.getFluid(), 125)
                                .output(zItems.TINY_IRON_DUST.get())
                                .unlockedBy(getHasName(zBlocks.EVAPORATION_BASIN.get()),
                                                has(zBlocks.EVAPORATION_BASIN.get()))
                                .save(output);

                EvaporationBasinBuilder.of(registries)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 25)
                                .output(LibItems.SULFUR_DUST.get())
                                .unlockedBy(getHasName(zBlocks.EVAPORATION_BASIN.get()),
                                                has(zBlocks.EVAPORATION_BASIN.get()))
                                .save(output);

                DryingRackBuilder.of(registries)
                                .input(ItemTags.SAPLINGS)
                                .output(Items.DEAD_BUSH)
                                .unlockedBy(getHasName(ItemTags.SAPLINGS), has(ItemTags.SAPLINGS))
                                .save(output);

                DryingRackBuilder.of(registries)
                                .input(Items.KELP)
                                .output(Items.DRIED_KELP)
                                .unlockedBy(getHasName(Items.KELP), has(Items.KELP))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.CROPS_WHEAT)
                                .output(LibItems.FLOUR.get(), 2)
                                .unlockedBy(getHasName(Tags.Items.CROPS_WHEAT), has(Tags.Items.CROPS_WHEAT))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(zItems.SOYBEANS.get())
                                .output(zItems.MASHED_SOYBEANS.get(), 2)
                                .unlockedBy(getHasName(zItems.SOYBEANS.get()), has(zItems.SOYBEANS.get()))
                                .save(output);

                CentrifugeBuilder.of(registries)
                                .input(zItems.MASHED_SOYBEANS.get())
                                .fluid(Fluids.WATER, 125)
                                .output(zFluids.SOYMILK.getFluid(), 125)
                                .outputChance(zItems.SOY_DOUGH.get(), 2, 1f)
                                .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                                .save(output);

                TreeTapBuilder.of(registries)
                                .log(Blocks.OAK_LOG)
                                .leaves(Blocks.OAK_LEAVES)
                                .output(LibFluids.SAP.getFluid(), 25)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output, "_from_oak");

                TreeTapBuilder.of(registries)
                                .log(Blocks.DARK_OAK_LOG)
                                .leaves(Blocks.DARK_OAK_LEAVES)
                                .output(LibFluids.SAP.getFluid(), 50)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output, "_from_dark_oak");

                TreeTapBuilder.of(registries)
                                .log(Blocks.PALE_OAK_LOG)
                                .leaves(Blocks.PALE_OAK_LEAVES)
                                .output(LibFluids.SAP.getFluid(), 75)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output, "_from_pale_oak");

                TreeTapBuilder.of(registries)
                                .log(Blocks.BIRCH_LOG)
                                .leaves(Blocks.BIRCH_LEAVES)
                                .output(LibFluids.SAP.getFluid(), 15)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output, "_from_birch");

                TreeTapBuilder.of(registries)
                                .log(Blocks.SPRUCE_LOG)
                                .leaves(Blocks.SPRUCE_LEAVES)
                                .output(LibFluids.RESIN.getFluid(), 25)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output, "_from_spruce");

                TreeTapBuilder.of(registries)
                                .log(Blocks.JUNGLE_LOG)
                                .leaves(Blocks.JUNGLE_LEAVES)
                                .output(LibFluids.LATEX.getFluid(), 50)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output, "_from_jungle");

                TreeTapBuilder.of(registries)
                                .log(Blocks.MANGROVE_LOG)
                                .leaves(Blocks.MANGROVE_LEAVES)
                                .output(LibFluids.LATEX.getFluid(), 75)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output, "_from_mangrove");

                TreeTapBuilder.of(registries)
                                .log(Blocks.CHERRY_LOG)
                                .leaves(Blocks.CHERRY_LEAVES)
                                .output(LibFluids.LATEX.getFluid(), 15)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output, "_from_cherry");

                TreeTapBuilder.of(registries)
                                .log(Blocks.ACACIA_LOG)
                                .leaves(Blocks.ACACIA_LEAVES)
                                .output(LibFluids.CRUDE_OIL.getFluid(), 25)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output, "_from_acacia");

                TreeTapBuilder.of(registries)
                                .log(Tags.Blocks.NETHER_NATURAL_LOGS)
                                .leaves(BlockTags.WART_BLOCKS)
                                .output(LibFluids.SULFURIC_ACID.getFluid(), 25)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output);

                TreeTapBuilder.of(registries)
                                .log(zTrees.IRONWOOD.getLog().get())
                                .leaves(zTrees.IRONWOOD.getLeaves().get())
                                .output(zFluids.IRONBERRY_JUICE.getFluid(), 5)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output);

                TreeTapBuilder.of(registries)
                                .log(zTrees.OLIVE.getLog().get())
                                .leaves(zTrees.OLIVE.getLeaves().get())
                                .output(zFluids.OLIVE_OIL.getFluid(), 5)
                                .unlockedBy(zBlocks.TREE_TAP.get())
                                .save(output);

                shapeless(RecipeCategory.MISC, zItems.HEMP_FIBER.get(), 3)
                                .requires(zItems.HEMP.get())
                                .unlockedBy(getHasName(zItems.HEMP.get()), has(zItems.HEMP.get()))
                                .save(output);

                shapeless(RecipeCategory.MISC, zBlocks.AXLE.get())
                                .requires(zTags.Items.BEAMS)
                                .requires(zBlocks.ROPE.get())
                                .unlockedBy(getHasName(zBlocks.ROPE.get()), has(zBlocks.ROPE.get()))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,
                                zBlocks.TREE_TAP.get(), 1)
                                .define('P', LibTags.Items.IRON_PLATE)
                                .define('N', Tags.Items.NUGGETS_IRON)
                                .define('I', Tags.Items.INGOTS_IRON)
                                .pattern("PIN")
                                .pattern(" N ")
                                .unlockedBy(getHasName(LibTags.Items.IRON_PLATE), has(LibTags.Items.IRON_PLATE))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,
                                zBlocks.ROPE.get(), 2)
                                .define('#', Items.STRING)
                                .pattern("###")
                                .unlockedBy(getHasName(Items.STRING), has(Items.STRING))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,
                                zBlocks.ROPE.get(), 8)
                                .define('#', zItems.HEMP_FIBER.get())
                                .pattern("###")
                                .unlockedBy(getHasName(zItems.HEMP_FIBER.get()), has(zItems.HEMP_FIBER.get()))
                                .save(output, MODULE_ID + ":rope_alt");

                twoByTwoPacker(output, Items.RAW_IRON, zItems.TINY_IRON_DUST.get());

                shapeless(RecipeCategory.MISC, zBlocks.JUNCTION.get())
                                .requires(zBlocks.AXLE.get())
                                .requires(zBlocks.AXLE.get())
                                .requires(zBlocks.AXLE.get())
                                .requires(zBlocks.ROPE.get())
                                .unlockedBy(getHasName(zBlocks.ROPE.get()), has(zBlocks.ROPE.get()))
                                .save(output);

                shapeless(RecipeCategory.MISC, Items.TORCH, 6)
                                .requires(zTags.Items.STICKY_GOO)
                                .requires(Items.STRING)
                                .requires(Items.STICK)
                                .unlockedBy(getHasName(zTags.Items.STICKY_GOO), has(zTags.Items.STICKY_GOO))
                                .save(output, MODULE_ID + ":torch_from_sticky_goo");

                shapeless(RecipeCategory.MISC, Items.MAGENTA_DYE, 2)
                                .requires(zBlocks.LAVENDER.get())
                                .unlockedBy(getHasName(zBlocks.LAVENDER.get()), has(zBlocks.LAVENDER.get()))
                                .save(output, MODULE_ID + ":magenta_dye_from_lavender");

                shapeless(RecipeCategory.MISC, Items.LIME_DYE, 2)
                                .requires(zItems.ALOE.get())
                                .unlockedBy(getHasName(zItems.ALOE.get()), has(zItems.ALOE.get()))
                                .save(output, MODULE_ID + ":lime_dye_from_aloe");

                MillstoneBuilder.of(registries)
                                .input(zItems.ALOE.get())
                                .output(Items.LIME_DYE, 4)
                                .unlockedBy(getHasName(zItems.ALOE.get()), has(zItems.ALOE.get()))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(zBlocks.LAVENDER.get())
                                .output(Items.MAGENTA_DYE, 4)
                                .unlockedBy(getHasName(zBlocks.LAVENDER.get()), has(zBlocks.LAVENDER.get()))
                                .save(output);

                shapeless(RecipeCategory.MISC, zItems.BLUEBERRIES_SOUP.get(), 1)
                                .requires(Items.BOWL)
                                .requires(zItems.BLUEBERRIES.get())
                                .requires(zItems.BLUEBERRIES.get())
                                .requires(zItems.BLUEBERRIES.get())
                                .requires(zItems.BLUEBERRIES.get())
                                .requires(zItems.BLUEBERRIES.get())
                                .requires(zItems.BLUEBERRIES.get())
                                .unlockedBy(getHasName(zItems.BLUEBERRIES.get()), has(zItems.BLUEBERRIES.get()))
                                .save(output);

                shapeless(RecipeCategory.MISC, zItems.IRONBERRIES_SOUP.get(), 1)
                                .requires(Items.BOWL)
                                .requires(zItems.IRONBERRIES.get())
                                .requires(zItems.IRONBERRIES.get())
                                .requires(zItems.IRONBERRIES.get())
                                .requires(zItems.IRONBERRIES.get())
                                .requires(zItems.IRONBERRIES.get())
                                .requires(zItems.IRONBERRIES.get())
                                .unlockedBy(getHasName(zItems.IRONBERRIES.get()), has(zItems.IRONBERRIES.get()))
                                .save(output);

                shapeless(RecipeCategory.MISC, zItems.GLOW_BERRIES_SOUP.get(), 1)
                                .requires(Items.BOWL)
                                .requires(Items.GLOW_BERRIES)
                                .requires(Items.GLOW_BERRIES)
                                .requires(Items.GLOW_BERRIES)
                                .requires(Items.GLOW_BERRIES)
                                .requires(Items.GLOW_BERRIES)
                                .requires(Items.GLOW_BERRIES)
                                .unlockedBy(getHasName(Items.GLOW_BERRIES), has(Items.GLOW_BERRIES))
                                .save(output);

                shapeless(RecipeCategory.MISC, zItems.SWEET_BERRIES_SOUP.get(), 1)
                                .requires(Items.BOWL)
                                .requires(Items.SWEET_BERRIES)
                                .requires(Items.SWEET_BERRIES)
                                .requires(Items.SWEET_BERRIES)
                                .requires(Items.SWEET_BERRIES)
                                .requires(Items.SWEET_BERRIES)
                                .requires(Items.SWEET_BERRIES)
                                .unlockedBy(getHasName(Items.SWEET_BERRIES), has(Items.SWEET_BERRIES))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,
                                zBlocks.DRYING_RACK.get(), 1)
                                .define('R', zBlocks.ROPE.get())
                                .define('L', ItemTags.LOGS)
                                .pattern(" L ")
                                .pattern("R R")
                                .pattern("LLL")
                                .unlockedBy(getHasName(ItemTags.LOGS), has(ItemTags.LOGS))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,
                                zBlocks.SAW.get(), 1)
                                .define('I', Tags.Items.INGOTS_IRON)
                                .define('P', ItemTags.PLANKS)
                                .pattern(" I ")
                                .pattern("PPP")
                                .unlockedBy(getHasName(Tags.Items.INGOTS_IRON), has(Tags.Items.INGOTS_IRON))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,
                                zBlocks.MILLSTONE.get(), 1)
                                .define('H', Items.HOPPER)
                                .define('G', LibTags.Items.WOODEN_GEAR)
                                .define('S', zTags.Items.STONE_SLABS)
                                .define('I', Tags.Items.INGOTS_IRON)
                                .define('P', Tags.Items.STONES)
                                .pattern(" H ")
                                .pattern("SGS")
                                .pattern("PIP")
                                .unlockedBy(getHasName(Tags.Items.INGOTS_IRON), has(Tags.Items.INGOTS_IRON))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,
                                zBlocks.FAN.get(), 1)
                                .define('N', Tags.Items.NUGGETS_IRON)
                                .define('I', Tags.Items.INGOTS_IRON)
                                .pattern(" I ")
                                .pattern("INI")
                                .pattern(" I ")
                                .unlockedBy(getHasName(Tags.Items.INGOTS_IRON), has(Tags.Items.INGOTS_IRON))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, zBlocks.CRUSHING_TUB.get().asItem())
                                .pattern("# #")
                                .pattern("###")
                                .define('#', ItemTags.WOODEN_SLABS)
                                .unlockedBy(getHasName(ItemTags.WOODEN_SLABS), has(ItemTags.WOODEN_SLABS))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, zBlocks.EVAPORATION_BASIN.get().asItem())
                                .pattern("# #")
                                .pattern("###")
                                .define('#', Items.TERRACOTTA)
                                .unlockedBy(getHasName(Items.TERRACOTTA), has(Items.TERRACOTTA))
                                .save(output);

                CentrifugeBuilder.of(registries)
                                .input(zItems.SAP.get())
                                .fluid(Fluids.WATER, 100)
                                .output(zFluids.FERTILIZER_NATURAL.getFluid(), 25)
                                .unlockedBy(getHasName(zItems.SAP.get()), has(zItems.SAP.get()))
                                .save(output, "_from_sap");

                CentrifugeBuilder.of(registries)
                                .input(zItems.OKARA.get())
                                .fluid(Fluids.WATER, 1000)
                                .output(zFluids.FERTILIZER_NATURAL.getFluid(), 750)
                                .unlockedBy(getHasName(zItems.OKARA.get()), has(zItems.OKARA.get()))
                                .save(output, "_from_okara");

                CentrifugeBuilder.of(registries)
                                .input(Items.BONE_MEAL)
                                .fluid(Fluids.WATER, 1000)
                                .output(zFluids.CALCIUM_CARBONATE.getFluid(), 250)
                                .unlockedBy(getHasName(Items.BONE_MEAL), has(Items.BONE_MEAL))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, zBlocks.MECHANICAL_FARMLAND.get().asItem())
                                .pattern("SDS")
                                .pattern("SAS")
                                .pattern("SCS")
                                .define('C', Items.COMPOSTER)
                                .define('D', ItemTags.DIRT)
                                .define('A', zBlocks.AXLE.get())
                                .define('S', ItemTags.WOODEN_SLABS)
                                .unlockedBy(getHasName(Items.COMPOSTER), has(Items.COMPOSTER))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, zBlocks.CENTRIFUGE.get().asItem())
                                .pattern("SBS")
                                .pattern("SAS")
                                .pattern("SFS")
                                .define('B', Items.BARREL)
                                .define('F', zBlocks.FAN.get())
                                .define('A', zBlocks.AXLE.get())
                                .define('S', ItemTags.WOODEN_SLABS)
                                .unlockedBy(getHasName(Items.BARREL), has(Items.BARREL))
                                .save(output);

                shapeless(RecipeCategory.MISC, zBlocks.CLUTCH.get())
                                .requires(zBlocks.AXLE.get())
                                .requires(Tags.Items.INGOTS_COPPER)
                                .requires(Tags.Items.DUSTS_REDSTONE)
                                .requires(Items.LEVER)
                                .unlockedBy(getHasName(zBlocks.AXLE.get()), has(zBlocks.AXLE.get()))
                                .save(output);

                shapeless(RecipeCategory.MISC, zBlocks.GEARSHIFT.get())
                                .requires(zBlocks.AXLE.get())
                                .requires(Tags.Items.INGOTS_COPPER)
                                .requires(Items.REPEATER)
                                .unlockedBy(getHasName(zBlocks.AXLE.get()), has(zBlocks.AXLE.get()))
                                .save(output);

                shapeless(RecipeCategory.MISC, zItems.BLUEBERRIES_MUFFIN.get(), 2)
                                .requires(LibItems.FLOUR.get())
                                .requires(zItems.BLUEBERRIES.get())
                                .requires(zItems.BLUEBERRIES.get())
                                .requires(Items.SUGAR)
                                .unlockedBy(getHasName(LibItems.FLOUR.get()), has(LibItems.FLOUR.get()))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, zItems.MESH.get(), 2)
                                .pattern("RR")
                                .pattern("RR")
                                .define('R', zBlocks.ROPE.get())
                                .unlockedBy(getHasName(zBlocks.ROPE.get()), has(zBlocks.ROPE.get()))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, zBlocks.BASKET.get())
                                .pattern("R R")
                                .pattern("R R")
                                .pattern("RBR")
                                .define('R', zItems.MESH.get())
                                .define('B', Items.BARREL)
                                .unlockedBy(getHasName(zItems.MESH.get()), has(zItems.MESH.get()))
                                .save(output);

                CrushingTubBuilder.of(registries)
                                .input(zItems.SOY_DOUGH.get())
                                .requireMesh()
                                .outputChance(zItems.OKARA.get(), 1f)
                                .output(zFluids.SOYMILK.getFluid(), 100)
                                .unlockedBy(getHasName(zItems.SOY_DOUGH.get()), has(zItems.SOY_DOUGH.get()))
                                .save(output);

                CrushingTubBuilder.of(registries)
                                .input(zItems.SOY_RENNET.get())
                                .outputChance(zItems.TOFU.get(), 1f)
                                .unlockedBy(getHasName(zItems.SOY_RENNET.get()), has(zItems.SOY_RENNET.get()))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(zItems.HEMP.get())
                                .output(zItems.HEMP_FIBER.get(), 6)
                                .unlockedBy(getHasName(zItems.HEMP.get()),
                                                has(zItems.HEMP.get()))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.COBBLESTONES_NORMAL)
                                .output(Items.GRAVEL)
                                .unlockedBy(getHasName(Tags.Items.COBBLESTONES_NORMAL),
                                                has(Tags.Items.COBBLESTONES_NORMAL))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.GRAVELS)
                                .output(Items.SAND)
                                .unlockedBy(getHasName(Tags.Items.GRAVELS), has(Tags.Items.GRAVELS))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(Items.STONE)
                                .output(Items.COBBLESTONE)
                                .unlockedBy(getHasName(Items.STONE), has(Items.STONE))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(Items.DEEPSLATE)
                                .output(Items.COBBLED_DEEPSLATE)
                                .unlockedBy(getHasName(Items.DEEPSLATE), has(Items.DEEPSLATE))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.RAW_MATERIALS_COPPER)
                                .output(LibItems.COPPER_DUST.get(), 2)
                                .unlockedBy(getHasName(Tags.Items.RAW_MATERIALS_COPPER),
                                                has(Tags.Items.RAW_MATERIALS_COPPER))
                                .save(output, "_from_raw");

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.RAW_MATERIALS_GOLD)
                                .output(LibItems.GOLD_DUST.get(), 2)
                                .unlockedBy(getHasName(Tags.Items.RAW_MATERIALS_GOLD),
                                                has(Tags.Items.RAW_MATERIALS_GOLD))
                                .save(output, "_from_raw");

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.RAW_MATERIALS_IRON)
                                .output(LibItems.IRON_DUST.get(), 2)
                                .unlockedBy(getHasName(Tags.Items.RAW_MATERIALS_IRON),
                                                has(Tags.Items.RAW_MATERIALS_IRON))
                                .save(output, "_from_raw");

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.INGOTS_COPPER)
                                .output(LibItems.COPPER_DUST.get())
                                .unlockedBy(getHasName(Tags.Items.INGOTS_COPPER), has(Tags.Items.INGOTS_COPPER))
                                .save(output, "_from_ingot");

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.INGOTS_GOLD)
                                .output(LibItems.GOLD_DUST.get())
                                .unlockedBy(getHasName(Tags.Items.INGOTS_GOLD), has(Tags.Items.INGOTS_GOLD))
                                .save(output, "_from_ingot");

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.INGOTS_IRON)
                                .output(LibItems.IRON_DUST.get())
                                .unlockedBy(getHasName(Tags.Items.INGOTS_IRON), has(Tags.Items.INGOTS_IRON))
                                .save(output, "_from_ingot");

                MillstoneBuilder.of(registries)
                                .input(ItemTags.COALS)
                                .output(LibItems.CARBON_DUST.get())
                                .unlockedBy(getHasName(ItemTags.COALS), has(ItemTags.COALS))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.CROPS_SUGAR_CANE)
                                .output(Items.SUGAR, 2)
                                .unlockedBy(getHasName(Tags.Items.CROPS_SUGAR_CANE), has(Tags.Items.CROPS_SUGAR_CANE))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(ItemTags.LOGS)
                                .output(LibItems.SAWDUST.get(), 4)
                                .unlockedBy(getHasName(ItemTags.LOGS), has(ItemTags.LOGS))
                                .save(output, "_from_logs");

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.GEMS_QUARTZ)
                                .output(LibItems.QUARTZ_DUST.get())
                                .unlockedBy(getHasName(Tags.Items.GEMS_QUARTZ), has(Tags.Items.GEMS_QUARTZ))
                                .save(output);
                MillstoneBuilder.of(registries)
                                .input(Tags.Items.GEMS_LAPIS)
                                .output(LibItems.LAPIS_DUST.get())
                                .unlockedBy(getHasName(Tags.Items.GEMS_LAPIS), has(Tags.Items.GEMS_LAPIS))
                                .save(output);
                MillstoneBuilder.of(registries)
                                .input(Tags.Items.GEMS_EMERALD)
                                .output(LibItems.EMERALD_DUST.get())
                                .unlockedBy(getHasName(Tags.Items.GEMS_EMERALD), has(Tags.Items.GEMS_EMERALD))
                                .save(output);
                MillstoneBuilder.of(registries)
                                .input(Tags.Items.GEMS_DIAMOND)
                                .output(LibItems.DIAMOND_DUST.get())
                                .unlockedBy(getHasName(Tags.Items.GEMS_DIAMOND), has(Tags.Items.GEMS_DIAMOND))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(Tags.Items.GEMS_AMETHYST)
                                .output(LibItems.AMETHYST_DUST.get())
                                .unlockedBy(getHasName(Tags.Items.GEMS_AMETHYST), has(Tags.Items.GEMS_AMETHYST))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(Items.PRISMARINE_SHARD)
                                .output(Items.PRISMARINE_CRYSTALS)
                                .unlockedBy(getHasName(Items.PRISMARINE_SHARD), has(Items.PRISMARINE_CRYSTALS))
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(Items.AMETHYST_BLOCK)
                                .output(Items.AMETHYST_SHARD, 4)
                                .unlockedBy(getHasName(Items.AMETHYST_BLOCK), has(Items.AMETHYST_BLOCK))
                                .save(output);

                FarmlandFuelsBuilder.of(registries)
                                .fluid(Fluids.WATER, 5000)
                                .unlockedBy(getHasName(zBlocks.MECHANICAL_FARMLAND.get()),
                                                has(zBlocks.MECHANICAL_FARMLAND.get()))
                                .save(output);

                FarmlandFuelsBuilder.of(registries)
                                .fluid(zFluids.WHEY.getFluid(), 250)
                                .unlockedBy(getHasName(zBlocks.MECHANICAL_FARMLAND.get()),
                                                has(zBlocks.MECHANICAL_FARMLAND.get()))
                                .save(output);

                FarmlandFuelsBuilder.of(registries)
                                .fluid(zFluids.CALCIUM_CARBONATE.getFluid(), 450)
                                .unlockedBy(getHasName(zBlocks.MECHANICAL_FARMLAND.get()),
                                                has(zBlocks.MECHANICAL_FARMLAND.get()))
                                .save(output);

                FarmlandFuelsBuilder.of(registries)
                                .fluid(zFluids.FERTILIZER_NATURAL.getFluid(), 350)
                                .unlockedBy(getHasName(zBlocks.MECHANICAL_FARMLAND.get()),
                                                has(zBlocks.MECHANICAL_FARMLAND.get()))
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(zItems.SALT.get())
                                .add(LibTags.Items.SULFUR_DUST)
                                .fluid(zFluids.SOYMILK.getFluid(), 250)
                                .output(zItems.SOY_RENNET.get(), 2, 1f)
                                .output(zFluids.WHEY.getFluid(), 150)
                                .unlockedBy(getHasName(zItems.SALT.get()), has(zItems.SALT.get()))
                                .save(output, "_from_tofu");

                CrucibleBuilder.of(registries)
                                .add(Tags.Items.SLIME_BALLS)
                                .add(Tags.Items.STRINGS, 3)
                                .add(zItems.MESH.get())
                                .fluid(LibFluids.SAP.getFluid(), 100)
                                .output(zItems.CLOTH.get(), 1, 1f)
                                .output(zItems.CLOTH.get(), 1, 0.05f)
                                .output(zItems.MESH.get(), 1, 0.95f)
                                .unlockedBy(getHasName(Tags.Items.SLIME_BALLS), has(Tags.Items.SLIME_BALLS))
                                .save(output, "_from_slime");

                EvaporationBasinBuilder.of(registries)
                                .fluid(Tags.Fluids.MILK, 250)
                                .output(zItems.CONDENSED_MILK.get(), 1)
                                .unlockedBy(Items.MILK_BUCKET)
                                .save(output);

                CentrifugeBuilder.of(registries)
                                .fluid(zFluids.CALCIUM_CARBONATE.getFluid(), 50)
                                .input(zItems.CONDENSED_MILK.get())
                                .output(zFluids.WHEY.getFluid(), 125)
                                .outputChance(zItems.MILK_CURD.get(), 1, 1f)
                                .unlockedBy(zItems.CONDENSED_MILK.get())
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(zItems.MILK_CURD.get())
                                .add(LibTags.Items.SULFUR_DUST, 2)
                                .fluid(Tags.Fluids.WATER, 500)
                                .output(zItems.MOZZARELLA_CURD.get(), 1, 1f)
                                .output(zItems.CONDENSED_MILK.get(), 1, 0.15f)
                                .unlockedBy(zItems.MILK_CURD.get())
                                .save(output, "_from_mozzarella_curd");

                CrucibleBuilder.of(registries)
                                .add(zItems.MILK_CURD.get(), 5)
                                .add(zItems.SALT.get(), 6)
                                .fluid(Tags.Fluids.WATER, 250)
                                .output(zItems.CHEESE_CURD.get(), 1, 1f)
                                .output(zItems.CONDENSED_MILK.get(), 2, 0.75f)
                                .output(zItems.CONDENSED_MILK.get(), 1, 0.50f)
                                .output(zItems.CONDENSED_MILK.get(), 1, 0.25f)
                                .unlockedBy(zItems.MILK_CURD.get())
                                .save(output, "_from_cheese_curd");

                CrucibleBuilder.of(registries)
                                .add(zItems.CORK.get(), 8)
                                .add(zItems.GLUE.get(), 2)
                                .fluid(Tags.Fluids.WATER, 250)
                                .output(zItems.TREATED_CORK.get(), 2, 1f)
                                .output(zItems.TREATED_CORK.get(), 1, 0.75f)
                                .output(zItems.CORK.get(), 1, 0.15f)
                                .output(LibFluids.LATEX.getFluid(), 150)
                                .unlockedBy(zItems.CORK.get())
                                .save(output);

                CrushingTubBuilder.of(registries)
                                .requireMesh()
                                .input(zItems.CHEESE_CURD.get())
                                .outputChance(zBlocks.FRESH_CHEESE.get(), 1f)
                                .output(zFluids.WHEY.getFluid(), 25)
                                .unlockedBy(zItems.CHEESE_CURD.get())
                                .save(output);

                CrushingTubBuilder.of(registries)
                                .requireMesh()
                                .input(zItems.MOZZARELLA_CURD.get())
                                .outputChance(zItems.MOZZARELLA.get(), 1f)
                                .output(zFluids.WHEY.getFluid(), 25)
                                .unlockedBy(zItems.MOZZARELLA_CURD.get())
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(zTags.Items.STICKY_GOO, 2)
                                .add(Tags.Items.STRINGS, 5)
                                .add(zItems.MESH.get())
                                .fluid(LibFluids.SAP.getFluid(), 5)
                                .output(zItems.CLOTH.get(), 1, 1f)
                                .output(zItems.CLOTH.get(), 1, 0.25f)
                                .output(zItems.MESH.get(), 1, 0.25f)
                                .unlockedBy(getHasName(zTags.Items.STICKY_GOO), has(zTags.Items.STICKY_GOO))
                                .save(output, "_from_amber");

                shaped(RecipeCategory.BUILDING_BLOCKS,
                                zBlocks.WINDMILL.get())
                                .define('R', zBlocks.ROPE.get())
                                .define('B', LibTags.Items.COPPER_COIL)
                                .define('T', zItems.CLOTH.get())
                                .pattern("RTR")
                                .pattern("TBT")
                                .pattern("RTR")
                                .unlockedBy(getHasName(LibTags.Items.COPPER_COIL), has(LibTags.Items.COPPER_COIL))
                                .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,
                                zBlocks.CRUCIBLE.get())
                                .define('I', Tags.Items.INGOTS_IRON)
                                .define('B', Items.BONE)
                                .define('C', Items.CAULDRON)
                                .pattern("IBI")
                                .pattern("ICI")
                                .pattern("III")
                                .unlockedBy(getHasName(Tags.Items.INGOTS_IRON), has(Tags.Items.INGOTS_IRON))
                                .save(output);

                createRecycleRecipe(
                                output,
                                Items.COPPER_INGOT,
                                Items.COPPER_NUGGET,
                                LibTags.Items.RECYCLE_COPPER_1,
                                LibTags.Items.RECYCLE_COPPER_2,
                                LibTags.Items.RECYCLE_COPPER_3,
                                LibTags.Items.RECYCLE_COPPER_4,
                                LibTags.Items.RECYCLE_COPPER_5,
                                LibTags.Items.RECYCLE_COPPER_6,
                                LibTags.Items.RECYCLE_COPPER_7,
                                LibTags.Items.RECYCLE_COPPER_8,
                                LibTags.Items.RECYCLE_COPPER_9);

                createRecycleRecipe(
                                output,
                                Items.IRON_INGOT,
                                Items.IRON_NUGGET,
                                LibTags.Items.RECYCLE_IRON_1,
                                LibTags.Items.RECYCLE_IRON_2,
                                LibTags.Items.RECYCLE_IRON_3,
                                LibTags.Items.RECYCLE_IRON_4,
                                LibTags.Items.RECYCLE_IRON_5,
                                LibTags.Items.RECYCLE_IRON_6,
                                LibTags.Items.RECYCLE_IRON_7,
                                LibTags.Items.RECYCLE_IRON_8,
                                LibTags.Items.RECYCLE_IRON_9);

                createRecycleRecipe(
                                output,
                                Items.GOLD_INGOT,
                                Items.GOLD_NUGGET,
                                LibTags.Items.RECYCLE_GOLD_1,
                                LibTags.Items.RECYCLE_GOLD_2,
                                LibTags.Items.RECYCLE_GOLD_3,
                                LibTags.Items.RECYCLE_GOLD_4,
                                LibTags.Items.RECYCLE_GOLD_5,
                                LibTags.Items.RECYCLE_GOLD_6,
                                LibTags.Items.RECYCLE_GOLD_7,
                                LibTags.Items.RECYCLE_GOLD_8,
                                LibTags.Items.RECYCLE_GOLD_9);

                twoByTwoPacker(output, zBlocks.FRESH_CHEESE.get(), zItems.FRESH_CHEESE_SLICE.get(),
                                MODULE_ID + ":cheese_from_slice/fresh");

                twoByTwoPacker(output, zBlocks.MATURED_CHEESE.get(), zItems.MATURED_CHEESE_SLICE.get(),
                                MODULE_ID + ":cheese_from_slice/mature");

                twoByTwoPacker(output, zBlocks.AGED_CHEESE.get(), zItems.AGED_CHEESE_SLICE.get(),
                                MODULE_ID + ":cheese_from_slice/aged");

                EvaporationBasinBuilder.of(registries)
                                .fluid(zFluids.WHEY.getFluid(), 250)
                                .output(zItems.CONDENSED_WHEY.get(), 1)
                                .unlockedBy(Items.MILK_BUCKET)
                                .save(output);

                MillstoneBuilder.of(registries)
                                .input(zItems.TREATED_CORK.get())
                                .output(LibItems.SAWDUST.get(), 16)
                                .unlockedBy(getHasName(zItems.TREATED_CORK.get()), has(zItems.TREATED_CORK.get()))
                                .save(output, "_from_treated_cork");

                MillstoneBuilder.of(registries)
                                .input(ItemTags.WOOL_CARPETS)
                                .output(Items.STRING, 2)
                                .unlockedBy(getHasName(ItemTags.WOOL_CARPETS), has(ItemTags.WOOL_CARPETS))
                                .save(output, "_from_wool_carpets");

                MillstoneBuilder.of(registries)
                                .input(ItemTags.WOOL)
                                .output(Items.STRING, 4)
                                .unlockedBy(getHasName(ItemTags.WOOL), has(ItemTags.WOOL))
                                .save(output, "_from_wool");

                CentrifugeBuilder.of(registries)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 250)
                                .input(Items.SLIME_BALL)
                                .outputChance(zItems.SULFUR_GOO.get(), 4, 1f)
                                .unlockedBy(Items.SLIME_BALL)
                                .save(output);

                JeiModiferRecipeBuilder.of(registries)
                                .strippable(zTrees.CORK_OAK.getStrippedLog().get())
                                .outputChance(zItems.CORK.get(), 2, 0.75f)
                                .unlockedBy()
                                .save(output);

        }

        public static final class RecipeRunner extends RecipeProvider.Runner {
                public RecipeRunner(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
                        super(output, lookupProvider);
                }

                @Override
                protected RecipeProvider createRecipeProvider(
                                HolderLookup.Provider lookupProvider,
                                RecipeOutput output) {
                        return new DataRecipe(lookupProvider, output);
                }

                @Override
                public String getName() {
                        return "Vintage Tech";
                }
        }

        @Override
        public HolderGetter<Item> getItems() {
                return items;
        }

        @Override
        public String getModName() {
                return MODULE_ID;
        }

        @Override
        public Provider getProvider() {
                return registries;
        }

        private void createRecycleRecipe(
                        RecipeOutput output, Item ingot, Item nugget,
                        TagKey<Item> t1, TagKey<Item> t2, TagKey<Item> t3,
                        TagKey<Item> t4, TagKey<Item> t5, TagKey<Item> t6,
                        TagKey<Item> t7, TagKey<Item> t8, TagKey<Item> t9) {

                var baseDelay = 80;

                CrucibleBuilder.of(registries)
                                .add(t1)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 5)
                                .time(baseDelay)
                                .output(nugget, 2, 1f)
                                .output(nugget, 2, 0.9f)
                                .output(nugget, 1, 0.75f)
                                .output(nugget, 1, 0.15f)
                                .unlockedBy(getHasName(t1), has(t1))
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(t2)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 10)
                                .time(baseDelay * 2)
                                .output(ingot, 1, 1f)
                                .output(nugget, 2, 1f)
                                .output(nugget, 2, 0.9f)
                                .output(nugget, 1, 0.5f)
                                .unlockedBy(getHasName(t2), has(t2))
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(t3)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 15)
                                .time(baseDelay * 3)
                                .output(ingot, 2, 1f)
                                .output(nugget, 2, 1f)
                                .output(nugget, 1, 0.9f)
                                .output(nugget, 1, 0.35f)
                                .unlockedBy(getHasName(t3), has(t3))
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(t4)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 20)
                                .time(baseDelay * 4)
                                .output(ingot, 3, 1f)
                                .output(nugget, 2, 1f)
                                .output(nugget, 1, 0.9f)
                                .output(nugget, 1, 0.35f)
                                .unlockedBy(getHasName(t4), has(t4))
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(t5)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 25)
                                .time(baseDelay * 5)
                                .output(ingot, 3, 1f)
                                .output(ingot, 1, 0.75f)
                                .output(nugget, 2, 1f)
                                .output(nugget, 1, 0.75f)
                                .unlockedBy(getHasName(t5), has(t5))
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(t6)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 30)
                                .time(baseDelay * 6)
                                .output(ingot, 4, 1f)
                                .output(nugget, 3, 1f)
                                .output(nugget, 2, 0.5f)
                                .output(nugget, 1, 0.5f)
                                .unlockedBy(getHasName(t6), has(t6))
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(t7)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 35)
                                .time(baseDelay * 7)
                                .output(ingot, 5, 1f)
                                .output(nugget, 2, 1f)
                                .output(nugget, 2, 0.5f)
                                .output(nugget, 1, 0.75f)
                                .unlockedBy(getHasName(t7), has(t7))
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(t8)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 40)
                                .time(baseDelay * 8)
                                .output(ingot, 6, 1f)
                                .output(nugget, 2, 1f)
                                .output(nugget, 1, 0.9f)
                                .output(nugget, 1, 0.1f)
                                .unlockedBy(getHasName(t8), has(t8))
                                .save(output);

                CrucibleBuilder.of(registries)
                                .add(t9)
                                .fluid(LibFluids.SULFURIC_ACID.getFluid(), 45)
                                .time(baseDelay * 9)
                                .output(ingot, 6, 1f)
                                .output(nugget, 4, 1f)
                                .output(nugget, 2, 0.8f)
                                .output(nugget, 1, 0.75f)
                                .unlockedBy(getHasName(t9), has(t9))
                                .save(output);
        }

}