package com.synergy.vintagetech.datagen.server;

import static com.synergy.vintagetech.Main.MODULE_ID;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

import com.devdyna.cakesticklib.api.datagen.WorldgenUtils;
import com.devdyna.cakesticklib.api.utils.x;
import com.mojang.datafixers.util.Pair;
import com.synergy.vintagetech.api.datagen.builders.OliveTrunkPlacer;
import com.synergy.vintagetech.api.datagen.builders.deposits.DepositConfiguration;
import com.synergy.vintagetech.api.factories.plants.NaturalCrop;
import com.synergy.vintagetech.init.builder.plants.*;
import com.synergy.vintagetech.init.types.zBlocks;
import com.synergy.vintagetech.init.types.zTags;
import com.synergy.vintagetech.init.types.zTrees;
import com.synergy.vintagetech.init.types.zWorldGenFeatures;
import com.synergy.vintagetech.init.types.zWorldGenFeatures.PlacedFeatures;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.heightproviders.ConstantHeight;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.RandomOffsetPlacement;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class DataWorldgen extends DatapackBuiltinEntriesProvider {

        private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
                        .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, DataWorldgen::biomeModifiers)
                        .add(Registries.CONFIGURED_FEATURE, DataWorldgen::configuredFeatures)
                        .add(Registries.PLACED_FEATURE, DataWorldgen::placedFeatures)
                        .add(Registries.STRUCTURE, DataWorldgen::structures)
                        .add(Registries.STRUCTURE_SET, DataWorldgen::structureSets)
                        .add(Registries.TEMPLATE_POOL, DataWorldgen::templatePool);

        public DataWorldgen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
                super(output, registries, BUILDER, Set.of(MODULE_ID));
        }

        // boostraps

        protected static void biomeModifiers(BootstrapContext<BiomeModifier> c) {

                // var config = c.lookup(Registries.CONFIGURED_FEATURE);
                var placed = c.lookup(Registries.PLACED_FEATURE);
                var biome = c.lookup(Registries.BIOME);

                WorldgenUtils.registerBiomeModifer(c, zWorldGenFeatures.BiomeModifiers.BLUEBERRIES,
                                biome.getOrThrow(zTags.Biomes.BLUEBERRIES_SPAWN),
                                HolderSet.direct(placed.getOrThrow(zWorldGenFeatures.PlacedFeatures.BLUEBERRIES)),
                                Decoration.VEGETAL_DECORATION);

                WorldgenUtils.registerBiomeModifer(c, zWorldGenFeatures.BiomeModifiers.ALOE,
                                biome.getOrThrow(zTags.Biomes.ALOE_SPAWN),
                                HolderSet.direct(placed.getOrThrow(zWorldGenFeatures.PlacedFeatures.ALOE)),
                                Decoration.VEGETAL_DECORATION);

                WorldgenUtils.registerBiomeModifer(c, zWorldGenFeatures.BiomeModifiers.LAVENDER,
                                biome.getOrThrow(zTags.Biomes.LAVENDER_SPAWN),
                                HolderSet.direct(placed.getOrThrow(zWorldGenFeatures.PlacedFeatures.LAVENDER)),
                                Decoration.VEGETAL_DECORATION);

                WorldgenUtils.registerBiomeModifer(c, zWorldGenFeatures.BiomeModifiers.CAVE_WHEAT,
                                biome.getOrThrow(zTags.Biomes.CAVE_WHEAT_SPAWN),
                                HolderSet.direct(placed.getOrThrow(zWorldGenFeatures.PlacedFeatures.CAVE_WHEAT)),
                                Decoration.VEGETAL_DECORATION);

                WorldgenUtils.registerBiomeModifer(c, zWorldGenFeatures.BiomeModifiers.IRONWOOD,
                                biome.getOrThrow(zTags.Biomes.IRONWOOD_TREE_SPAWN),
                                HolderSet.direct(placed.getOrThrow(PlacedFeatures.IRONWOOD)),
                                GenerationStep.Decoration.VEGETAL_DECORATION);

                WorldgenUtils.registerBiomeModifer(c, zWorldGenFeatures.BiomeModifiers.CORK_OAK,
                                biome.getOrThrow(zTags.Biomes.CORK_OAK_TREE_SPAWN),
                                HolderSet.direct(placed.getOrThrow(PlacedFeatures.CORK_OAK)),
                                GenerationStep.Decoration.VEGETAL_DECORATION);

                WorldgenUtils.registerBiomeModifer(c, zWorldGenFeatures.BiomeModifiers.OLIVE_COMMON,
                                biome.getOrThrow(zTags.Biomes.OLIVE_TREE_COMMON_SPAWN),
                                HolderSet.direct(placed.getOrThrow(PlacedFeatures.OLIVE_COMMON)),
                                GenerationStep.Decoration.VEGETAL_DECORATION);

                WorldgenUtils.registerBiomeModifer(c, zWorldGenFeatures.BiomeModifiers.OLIVE_RARE,
                                biome.getOrThrow(zTags.Biomes.OLIVE_TREE_RARE_SPAWN),
                                HolderSet.direct(placed.getOrThrow(PlacedFeatures.OLIVE_RARE)),
                                GenerationStep.Decoration.VEGETAL_DECORATION);

                WorldgenUtils.registerBiomeModifer(c, zWorldGenFeatures.BiomeModifiers.HEMP,
                                biome.getOrThrow(zTags.Biomes.HEMP_SPAWN),
                                HolderSet.direct(placed.getOrThrow(PlacedFeatures.HEMP)),
                                GenerationStep.Decoration.VEGETAL_DECORATION);

                WorldgenUtils.registerBiomeModifer(c, zWorldGenFeatures.BiomeModifiers.SOYBEANS,
                                biome.getOrThrow(zTags.Biomes.SOYBEANS_SPAWN),
                                HolderSet.direct(placed.getOrThrow(PlacedFeatures.SOYBEANS)),
                                GenerationStep.Decoration.VEGETAL_DECORATION);

                WorldgenUtils.registerBiomeModifer(c,
                                zWorldGenFeatures.BiomeModifiers.SALT_DEPOSIT,
                                biome.getOrThrow(zTags.Biomes.SALT_DEPOSIT_SPAWN),
                                HolderSet.direct(placed.getOrThrow(zWorldGenFeatures.PlacedFeatures.SALT_DEPOSIT)),
                                GenerationStep.Decoration.VEGETAL_DECORATION);

        }

        protected static void configuredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> c) {

                // var config = c.lookup(Registries.CONFIGURED_FEATURE);
                // var placed = c.lookup(Registries.PLACED_FEATURE);
                // var biome = c.lookup(Registries.BIOME);

                registerPatchConfig(c, zWorldGenFeatures.ConfiguredFeatures.BLUEBERRIES,

                                zBlocks.BLUEBERRY_BUSH
                                                .get().defaultBlockState().setValue(BlueBerry.AGE, 0),
                                8,
                                zBlocks.BLUEBERRY_BUSH
                                                .get().defaultBlockState().setValue(BlueBerry.AGE, 1),
                                4,
                                zBlocks.BLUEBERRY_BUSH.get().defaultBlockState().setValue(BlueBerry.AGE,
                                                2),
                                2,
                                zBlocks.BLUEBERRY_BUSH.get().defaultBlockState().setValue(BlueBerry.AGE,
                                                3),
                                1);

                registerPatchConfig(c, zWorldGenFeatures.ConfiguredFeatures.ALOE,

                                zBlocks.ALOE_PLANT.get().defaultBlockState().setValue(Aloe.AGE, 0), 2,
                                zBlocks.ALOE_PLANT.get().defaultBlockState().setValue(Aloe.AGE, 1), 2,
                                zBlocks.ALOE_PLANT.get().defaultBlockState().setValue(Aloe.AGE, 2), 1

                );

                registerPatchConfig(c, zWorldGenFeatures.ConfiguredFeatures.LAVENDER,

                                zBlocks.LAVENDER.get().defaultBlockState(), 1

                );

                registerPatchConfig(c, zWorldGenFeatures.ConfiguredFeatures.CAVE_WHEAT,

                                zBlocks.CAVE_WHEAT.get().defaultBlockState().setValue(CaveWheat.AGE, 3),
                                4,
                                zBlocks.CAVE_WHEAT.get().defaultBlockState().setValue(CaveWheat.AGE, 4),
                                2,
                                zBlocks.CAVE_WHEAT.get().defaultBlockState().setValue(CaveWheat.AGE, 5),
                                1

                );

                registerPatchConfig(c, zWorldGenFeatures.ConfiguredFeatures.HEMP,

                                zBlocks.HEMP.get().defaultBlockState().setValue(Hemp.AGE, 1)
                                                .setValue(NaturalCrop.NATURAL, true),
                                4,
                                zBlocks.HEMP.get().defaultBlockState().setValue(Hemp.AGE, 2)
                                                .setValue(NaturalCrop.NATURAL, true),
                                2,
                                zBlocks.HEMP.get().defaultBlockState().setValue(Hemp.AGE, 3)
                                                .setValue(NaturalCrop.NATURAL, true),
                                1

                );

                registerPatchConfig(c, zWorldGenFeatures.ConfiguredFeatures.SOYBEANS,

                                zBlocks.SOYBEANS.get().defaultBlockState().setValue(SoyBeans.AGE, 3)
                                                .setValue(NaturalCrop.NATURAL, true),
                                4,
                                zBlocks.SOYBEANS.get().defaultBlockState().setValue(SoyBeans.AGE, 4)
                                                .setValue(NaturalCrop.NATURAL, true),
                                2,
                                zBlocks.SOYBEANS.get().defaultBlockState().setValue(SoyBeans.AGE, 5)
                                                .setValue(NaturalCrop.NATURAL, true),
                                1);

                c.register(zWorldGenFeatures.ConfiguredFeatures.IRONWOOD,
                                new ConfiguredFeature<>(Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                                                BlockStateProvider.simple(zTrees.IRONWOOD.getLog().get()),
                                                new StraightTrunkPlacer(5, 8, 0),
                                                BlockStateProvider.simple(zTrees.IRONWOOD.getLeaves().get()),
                                                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                                                new TwoLayersFeatureSize(1, 0, 1))
                                                .ignoreVines()
                                                .build()));

                c.register(zWorldGenFeatures.ConfiguredFeatures.CORK_OAK,
                                new ConfiguredFeature<>(Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                                                BlockStateProvider.simple(zTrees.CORK_OAK.getLog().get()),
                                                new StraightTrunkPlacer(5, 8, 0),
                                                BlockStateProvider.simple(zTrees.CORK_OAK.getLeaves().get()),
                                                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 2),
                                                new TwoLayersFeatureSize(1, 0, 1))
                                                .ignoreVines()
                                                .build()));

                c.register(zWorldGenFeatures.ConfiguredFeatures.OLIVE,
                                new ConfiguredFeature<>(Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                                                BlockStateProvider.simple(zTrees.OLIVE.getLog().get()),
                                                new OliveTrunkPlacer(3, 2, 2),
                                                BlockStateProvider.simple(zTrees.OLIVE.getLeaves().get()),
                                                new AcaciaFoliagePlacer(ConstantInt.of(1), ConstantInt.of(0)),
                                                new TwoLayersFeatureSize(1, 0, 2))
                                                .ignoreVines()
                                                .build()));

                c.register(zWorldGenFeatures.ConfiguredFeatures.SALT_DEPOSIT,
                                new ConfiguredFeature<>(zWorldGenFeatures.Features.DEPOSIT.get(),
                                                new DepositConfiguration(
                                                                BlockStateProvider.simple(zBlocks.SALT.get()),
                                                                false, false, 4)));

        }

        protected static void placedFeatures(BootstrapContext<PlacedFeature> c) {

                var config = c.lookup(Registries.CONFIGURED_FEATURE);
                // var placed = c.lookup(Registries.PLACED_FEATURE);
                // var biome = c.lookup(Registries.BIOME);

                registerPatchPlaced(c, zWorldGenFeatures.PlacedFeatures.LAVENDER,
                                zWorldGenFeatures.ConfiguredFeatures.LAVENDER, 5, 15, 20, 120);

                registerPatchPlaced(c, zWorldGenFeatures.PlacedFeatures.BLUEBERRIES,
                                zWorldGenFeatures.ConfiguredFeatures.BLUEBERRIES, 6, 18, 40, 80);

                registerPatchPlaced(c, zWorldGenFeatures.PlacedFeatures.ALOE,
                                zWorldGenFeatures.ConfiguredFeatures.ALOE, 5, 16, 40, 80);

                registerPatchPlaced(c, zWorldGenFeatures.PlacedFeatures.HEMP,
                                zWorldGenFeatures.ConfiguredFeatures.HEMP, 4, 3, 50, 120);

                registerPatchPlaced(c, zWorldGenFeatures.PlacedFeatures.SOYBEANS,
                                zWorldGenFeatures.ConfiguredFeatures.SOYBEANS, 7, 5, 40, 90);

                registerUndergroundPatchPlaced(c, zWorldGenFeatures.PlacedFeatures.CAVE_WHEAT,
                                zWorldGenFeatures.ConfiguredFeatures.CAVE_WHEAT, 32, 1, -56, 24);

                c.register(zWorldGenFeatures.PlacedFeatures.IRONWOOD,
                                new PlacedFeature(config.getOrThrow(zWorldGenFeatures.ConfiguredFeatures.IRONWOOD),
                                                VegetationPlacements.treePlacement(
                                                                RarityFilter.onAverageOnceEvery(30),
                                                                zTrees.IRONWOOD.getSapling().get())));

                c.register(zWorldGenFeatures.PlacedFeatures.CORK_OAK,
                                new PlacedFeature(config.getOrThrow(zWorldGenFeatures.ConfiguredFeatures.CORK_OAK),
                                                VegetationPlacements.treePlacement(
                                                                RarityFilter.onAverageOnceEvery(10),
                                                                zTrees.CORK_OAK.getSapling().get())));

                c.register(zWorldGenFeatures.PlacedFeatures.OLIVE_COMMON,
                                new PlacedFeature(config.getOrThrow(zWorldGenFeatures.ConfiguredFeatures.OLIVE),
                                                VegetationPlacements.treePlacement(
                                                                PlacementUtils.countExtra(0, 0.1F, 1),
                                                                zTrees.OLIVE.getSapling().get())));

                c.register(zWorldGenFeatures.PlacedFeatures.OLIVE_RARE,
                                new PlacedFeature(config.getOrThrow(zWorldGenFeatures.ConfiguredFeatures.OLIVE),
                                                VegetationPlacements.treePlacement(
                                                                RarityFilter.onAverageOnceEvery(60),
                                                                zTrees.OLIVE.getSapling().get())));

                c.register(zWorldGenFeatures.PlacedFeatures.SALT_DEPOSIT,
                                new PlacedFeature(config.getOrThrow(zWorldGenFeatures.ConfiguredFeatures.SALT_DEPOSIT),
                                                List.of(
                                                                RarityFilter.onAverageOnceEvery(8),
                                                                InSquarePlacement.spread(),
                                                                PlacementUtils.HEIGHTMAP,
                                                                BlockPredicateFilter.forPredicate(
                                                                                BlockPredicate.allOf(
                                                                                                BlockPredicate.ONLY_IN_AIR_PREDICATE,
                                                                                                BlockPredicate.matchesTag(
                                                                                                                new Vec3i(0, -1, 0),
                                                                                                                zTags.Blocks.SUPPORT_SALT_DEPOSIT))),

                                                                BiomeFilter.biome())));

        }

        protected static void structures(BootstrapContext<Structure> c) {
                var biomes = c.lookup(Registries.BIOME);
                var pools = c.lookup(Registries.TEMPLATE_POOL);

                c.register(zWorldGenFeatures.Structures.BAMBOO_ARCH,
                                new JigsawStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(zTags.Biomes.BAMBOO_ARCH_SPAWN),
                                                                Map.of(), Decoration.TOP_LAYER_MODIFICATION,
                                                                TerrainAdjustment.NONE),
                                                pools.getOrThrow(zWorldGenFeatures.TemplatePools.BAMBOO_ARCH), 1,
                                                ConstantHeight.of(VerticalAnchor.absolute(0)), false,
                                                Heightmap.Types.WORLD_SURFACE_WG));

                c.register(zWorldGenFeatures.Structures.BURIED_POT,
                                new JigsawStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(zTags.Biomes.BURIED_POT_SPAWN),
                                                                Map.of(), Decoration.TOP_LAYER_MODIFICATION,
                                                                TerrainAdjustment.NONE),
                                                pools.getOrThrow(zWorldGenFeatures.TemplatePools.BURIED_POT_TOP), 6,
                                                ConstantHeight.of(VerticalAnchor.absolute(0)), true,
                                                Heightmap.Types.OCEAN_FLOOR_WG));
        }

        protected static void structureSets(BootstrapContext<StructureSet> c) {
                var structures = c.lookup(Registries.STRUCTURE);

                c.register(zWorldGenFeatures.StructureSets.BAMBOO_ARCH, new StructureSet(
                                structures.getOrThrow(zWorldGenFeatures.Structures.BAMBOO_ARCH),
                                new RandomSpreadStructurePlacement(20, 8, RandomSpreadType.LINEAR, 372454)));

                c.register(zWorldGenFeatures.StructureSets.BURIED_POT, new StructureSet(
                                structures.getOrThrow(zWorldGenFeatures.Structures.BURIED_POT),
                                new RandomSpreadStructurePlacement(3, 2, RandomSpreadType.TRIANGULAR, 424174)));

        }

        protected static void templatePool(BootstrapContext<StructureTemplatePool> c) {
                var pools = c.lookup(Registries.TEMPLATE_POOL);
                var processors = c.lookup(Registries.PROCESSOR_LIST);
                // TODO : MOVE TO API due vanilla is private
                var empty = x.key(Registries.PROCESSOR_LIST, x.mcLoc("empty"));

                c.register(zWorldGenFeatures.TemplatePools.BAMBOO_ARCH, new StructureTemplatePool(
                                pools.getOrThrow(Pools.EMPTY), List.of(
                                                Pair.of(StructurePoolElement
                                                                .single(MODULE_ID + ":bamboo_arch/cake",
                                                                                processors.getOrThrow(empty))
                                                                .apply(StructureTemplatePool.Projection.RIGID), 1),
                                                Pair.of(StructurePoolElement
                                                                .single(MODULE_ID + ":bamboo_arch/bell",
                                                                                processors.getOrThrow(empty))
                                                                .apply(StructureTemplatePool.Projection.RIGID), 1),
                                                Pair.of(StructurePoolElement
                                                                .single(MODULE_ID + ":bamboo_arch/lantern",
                                                                                processors.getOrThrow(empty))
                                                                .apply(StructureTemplatePool.Projection.RIGID), 2),
                                                Pair.of(StructurePoolElement
                                                                .single(MODULE_ID + ":bamboo_arch/drying_rack",
                                                                                processors.getOrThrow(empty))
                                                                .apply(StructureTemplatePool.Projection.RIGID), 2),
                                                Pair.of(StructurePoolElement
                                                                .single(MODULE_ID + ":bamboo_arch/crushing_tub",
                                                                                processors.getOrThrow(empty))
                                                                .apply(StructureTemplatePool.Projection.RIGID), 2))));

                c.register(zWorldGenFeatures.TemplatePools.BURIED_POT_MIDDLE, new StructureTemplatePool(
                                pools.getOrThrow(Pools.EMPTY), List.of(
                                                Pair.of(StructurePoolElement
                                                                .single(MODULE_ID + ":buried_pot/middle",
                                                                                processors.getOrThrow(empty))
                                                                .apply(StructureTemplatePool.Projection.RIGID), 3),
                                                Pair.of(StructurePoolElement
                                                                .single(MODULE_ID + ":buried_pot/treasure",
                                                                                processors.getOrThrow(empty))
                                                                .apply(StructureTemplatePool.Projection.RIGID), 1))));

                c.register(zWorldGenFeatures.TemplatePools.BURIED_POT_TOP, new StructureTemplatePool(
                                pools.getOrThrow(Pools.EMPTY), List.of(
                                                Pair.of(StructurePoolElement
                                                                .single(MODULE_ID + ":buried_pot/top",
                                                                                processors.getOrThrow(empty))
                                                                .apply(StructureTemplatePool.Projection.RIGID), 1))));
        }

        // ..............................................................................//

        public static void registerPatchConfig(BootstrapContext<ConfiguredFeature<?, ?>> c,
                        ResourceKey<ConfiguredFeature<?, ?>> k, Object... states) {

                var builder = WeightedList.<BlockState>builder();

                for (int i = 0; i < states.length; i += 2)
                        builder.add((BlockState) states[i], (int) states[i + 1]);

                FeatureUtils.register(c, k, Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(new WeightedStateProvider(builder)));
        }

        public static void registerPatchPlaced(BootstrapContext<PlacedFeature> c, ResourceKey<PlacedFeature> k,
                        ResourceKey<ConfiguredFeature<?, ?>> configured, int count, int rarity, int minY, int maxY) {

                PlacementUtils.register(c, k, c.lookup(Registries.CONFIGURED_FEATURE)
                                .getOrThrow(configured),

                                RarityFilter.onAverageOnceEvery(rarity),
                                InSquarePlacement.spread(),

                                CountPlacement.of(count),

                                HeightRangePlacement.uniform(
                                                VerticalAnchor.absolute(minY),
                                                VerticalAnchor.absolute(maxY)),

                                RandomOffsetPlacement.ofTriangle(3, 2),

                                PlacementUtils.HEIGHTMAP,

                                BiomeFilter.biome(),

                                BlockPredicateFilter.forPredicate(
                                                BlockPredicate.anyOf(BlockPredicate.matchesTag(
                                                                BlockTags.REPLACEABLE),
                                                                BlockPredicate.ONLY_IN_AIR_PREDICATE)));

        }

        public static void registerUndergroundPatchPlaced(BootstrapContext<PlacedFeature> c,
                        ResourceKey<PlacedFeature> k, ResourceKey<ConfiguredFeature<?, ?>> configured, int count,
                        int rarity, int minY, int maxY) {

                PlacementUtils.register(c, k, c.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(configured),

                                CountPlacement.of(count),
                                InSquarePlacement.spread(),
                                RarityFilter.onAverageOnceEvery(rarity),

                                HeightRangePlacement.uniform(
                                                VerticalAnchor.absolute(minY),
                                                VerticalAnchor.absolute(maxY)),

                                BiomeFilter.biome(),

                                BlockPredicateFilter.forPredicate(
                                                BlockPredicate.allOf(
                                                                BlockPredicate.ONLY_IN_AIR_PREDICATE,
                                                                BlockPredicate.matchesTag(new Vec3i(0, -1, 0),
                                                                                zTags.Blocks.SUPPORT_CAVE_WHEAT_PLANT))));
        }

}