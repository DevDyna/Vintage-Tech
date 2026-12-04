package com.synergy.vintagetech.init.types;

import static com.synergy.vintagetech.Main.MODULE_ID;

import com.devdyna.cakesticklib.api.RegistryUtils;
import com.devdyna.cakesticklib.api.utils.x;
import com.synergy.vintagetech.api.datagen.builders.*;
import com.synergy.vintagetech.api.datagen.builders.deposits.DepositFeature;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.*;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class zWorldGenFeatures {
        public static void register(IEventBus bus) {
                TrunkPlacer.register(bus);
                Features.register(bus);
                // unused
                StructureTypes.register(bus);
                StructurePieces.register(bus);
        }

        // TODO deprecate RegistryUtils to x.key or something else

        public class Structures {
                public static final ResourceKey<Structure> BAMBOO_ARCH = x.key(Registries.STRUCTURE,
                                x.rl(MODULE_ID, "bamboo_arch"));

                public static final ResourceKey<Structure> BURIED_POT = x.key(Registries.STRUCTURE,
                                x.rl(MODULE_ID, "buried_pot"));

        }

        public class StructureSets {

                public static final ResourceKey<StructureSet> BAMBOO_ARCH = x.key(Registries.STRUCTURE_SET,
                                x.rl(MODULE_ID, "bamboo_arch"));

                public static final ResourceKey<StructureSet> BURIED_POT = x.key(Registries.STRUCTURE_SET,
                                x.rl(MODULE_ID, "buried_pot"));

        }

        public class TemplatePools {

                public static final ResourceKey<StructureTemplatePool> BAMBOO_ARCH = x.key(Registries.TEMPLATE_POOL,
                                x.rl(MODULE_ID, "bamboo_arch"));

                public static final ResourceKey<StructureTemplatePool> BURIED_POT_MIDDLE = x.key(
                                Registries.TEMPLATE_POOL,
                                x.rl(MODULE_ID, "buried_pot/middle"));

                public static final ResourceKey<StructureTemplatePool> BURIED_POT_TOP = x.key(Registries.TEMPLATE_POOL,
                                x.rl(MODULE_ID, "buried_pot/top"));

        }

        public class StructureTypes {
                public static void register(IEventBus bus) {
                        zStructures.register(bus);
                }

                public static final DeferredRegister<StructureType<?>> zStructures = DeferredRegister
                                .create(BuiltInRegistries.STRUCTURE_TYPE, MODULE_ID);
                // unused

        }

        public class StructurePieces {
                public static void register(IEventBus bus) {
                        zPieces.register(bus);
                }

                public static final DeferredRegister<StructurePieceType> zPieces = DeferredRegister
                                .create(BuiltInRegistries.STRUCTURE_PIECE, MODULE_ID);

                // unused
        }

        public class Features {
                public static void register(IEventBus bus) {
                        zFeatures.register(bus);
                }

                public static final DeferredRegister<Feature<?>> zFeatures = DeferredRegister
                                .create(Registries.FEATURE, MODULE_ID);

                public static final DeferredHolder<Feature<?>, DepositFeature> DEPOSIT = zFeatures
                                .register("deposit", () -> new DepositFeature());

        }

        public class TrunkPlacer {
                public static void register(IEventBus bus) {
                        zTrunks.register(bus);
                }

                public static final DeferredRegister<TrunkPlacerType<?>> zTrunks = DeferredRegister
                                .create(Registries.TRUNK_PLACER_TYPE, MODULE_ID);

                public static final DeferredHolder<TrunkPlacerType<?>, TrunkPlacerType<OliveTrunkPlacer>> OLIVE_TRUNK_PLACER = zTrunks
                                .register("olive_trunk_placer", () -> new TrunkPlacerType<>(OliveTrunkPlacer.CODEC));

        }

        public class PlacedFeatures {
                public static final ResourceKey<PlacedFeature> IRONWOOD = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "ironwood_tree");

                public static final ResourceKey<PlacedFeature> CORK_OAK = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "cork_oak_tree");

                public static final ResourceKey<PlacedFeature> OLIVE_COMMON = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "olive_tree/common");

                public static final ResourceKey<PlacedFeature> OLIVE_RARE = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "olive_tree/rare");

                public static final ResourceKey<PlacedFeature> CAVE_WHEAT = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "cave_wheat");

                public static final ResourceKey<PlacedFeature> BLUEBERRIES = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "blueberries");

                public static final ResourceKey<PlacedFeature> ALOE = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "aloe");

                public static final ResourceKey<PlacedFeature> LAVENDER = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "lavender");

                public static final ResourceKey<PlacedFeature> HEMP = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "hemp");

                public static final ResourceKey<PlacedFeature> SOYBEANS = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "soybeans");

                public static final ResourceKey<PlacedFeature> SALT_DEPOSIT = RegistryUtils
                                .createPlacedFeature(MODULE_ID, "salt_deposit");

        }

        public class ConfiguredFeatures {
                public static final ResourceKey<ConfiguredFeature<?, ?>> CORK_OAK = RegistryUtils
                                .createConfiguredFeature(MODULE_ID, "cork_oak_tree");

                public static final ResourceKey<ConfiguredFeature<?, ?>> IRONWOOD = RegistryUtils
                                .createConfiguredFeature(MODULE_ID, "ironwood_tree");

                public static final ResourceKey<ConfiguredFeature<?, ?>> OLIVE = RegistryUtils
                                .createConfiguredFeature(MODULE_ID, "olive_tree");

                public static final ResourceKey<ConfiguredFeature<?, ?>> CAVE_WHEAT = RegistryUtils
                                .createConfiguredFeature(MODULE_ID, "cave_wheat");

                public static final ResourceKey<ConfiguredFeature<?, ?>> BLUEBERRIES = RegistryUtils
                                .createConfiguredFeature(MODULE_ID, "blueberries");

                public static final ResourceKey<ConfiguredFeature<?, ?>> ALOE = RegistryUtils
                                .createConfiguredFeature(MODULE_ID, "aloe");

                public static final ResourceKey<ConfiguredFeature<?, ?>> LAVENDER = RegistryUtils
                                .createConfiguredFeature(MODULE_ID, "lavender");

                public static final ResourceKey<ConfiguredFeature<?, ?>> HEMP = RegistryUtils
                                .createConfiguredFeature(MODULE_ID, "hemp");

                public static final ResourceKey<ConfiguredFeature<?, ?>> SOYBEANS = RegistryUtils
                                .createConfiguredFeature(MODULE_ID, "soybeans");

                public static final ResourceKey<ConfiguredFeature<?, ?>> SALT_DEPOSIT = RegistryUtils
                                .createConfiguredFeature(MODULE_ID, "salt_deposit");

        }

        public class BiomeModifiers {
                public static final ResourceKey<BiomeModifier> IRONWOOD = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "ironwood_tree");

                public static final ResourceKey<BiomeModifier> CORK_OAK = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "cork_oak_tree");

                public static final ResourceKey<BiomeModifier> OLIVE_COMMON = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "olive_tree/common");
                public static final ResourceKey<BiomeModifier> OLIVE_RARE = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "olive_tree/rare");

                public static final ResourceKey<BiomeModifier> CAVE_WHEAT = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "cave_wheat");

                public static final ResourceKey<BiomeModifier> BLUEBERRIES = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "blueberries");

                public static final ResourceKey<BiomeModifier> ALOE = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "aloe");

                public static final ResourceKey<BiomeModifier> LAVENDER = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "lavender");

                public static final ResourceKey<BiomeModifier> HEMP = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "hemp");

                public static final ResourceKey<BiomeModifier> SOYBEANS = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "soybeans");

                public static final ResourceKey<BiomeModifier> SALT_DEPOSIT = RegistryUtils
                                .createBiomeModifier(MODULE_ID, "salt_deposit");
        }

}
