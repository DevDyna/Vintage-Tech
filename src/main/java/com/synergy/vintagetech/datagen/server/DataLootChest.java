package com.synergy.vintagetech.datagen.server;

import static com.synergy.vintagetech.Main.MODULE_ID;

import java.util.function.BiConsumer;

import com.devdyna.cakesticklib.api.datagen.LootGenerator;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.registry.LibItems;
import com.synergy.vintagetech.init.types.zBlocks;
import com.synergy.vintagetech.init.types.zItems;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootTable.Builder;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

public class DataLootChest implements LootTableSubProvider, LootGenerator {

        public static final ResourceKey<LootTable> BAMBOO_ARCH_POT = x.key.loot(MODULE_ID, "bamboo_arch/pot");
        public static final ResourceKey<LootTable> BURIED_POT = x.key.loot(MODULE_ID, "buried_pot");

        // private HolderLookup.Provider provider;

        public DataLootChest(HolderLookup.Provider provider) {
                // this.provider = provider;
        }

        // TODO move to LootGenerator
        private LootPoolSingletonContainer.Builder<?> itemPool(ItemLike i, int weight, int min, int max) {

                var pool = LootItem.lootTableItem(i).setWeight(weight);

                if (min > 0 || max > 0)
                        pool.apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)));

                return pool;
        }

        private LootPoolSingletonContainer.Builder<?> itemPool(ItemLike i, int weight) {
                return itemPool(i, weight, 0, 0);
        }

        @Override
        public void generate(BiConsumer<ResourceKey<LootTable>, Builder> b) {

                b.accept(BAMBOO_ARCH_POT, LootTable.lootTable()
                                .withPool(LootPool.lootPool()
                                                .setRolls(ConstantValue.exactly(1))

                                                .add(itemPool(Items.DIAMOND, 1))

                                                .add(itemPool(LibItems.DYNAMITE.get(), 5, 1, 5))

                                                .add(itemPool(zItems.TOFU.get(), 15, 5, 18))
                                                .add(itemPool(zItems.MOZZARELLA.get(), 15, 4, 12))

                                                .add(itemPool(zItems.BLUEBERRIES_MUFFIN.get(), 27, 4, 12))

                                                .add(itemPool(zItems.BLUEBERRIES_SOUP.get(), 25, 1, 6))
                                                .add(itemPool(zItems.IRONBERRIES_SOUP.get(), 25, 1, 6))
                                                .add(itemPool(zItems.GLOW_BERRIES_SOUP.get(), 25, 1, 6))
                                                .add(itemPool(zItems.SWEET_BERRIES_SOUP.get(), 25, 1, 6))

                                                .add(itemPool(zItems.FRESH_CHEESE_SLICE.get(), 10, 4, 16))
                                                .add(itemPool(zItems.MATURED_CHEESE_SLICE.get(), 11, 4, 16))
                                                .add(itemPool(zItems.AGED_CHEESE_SLICE.get(), 12, 4, 16))

                                                .add(itemPool(zItems.SALT.get(), 20, 12, 32))

                                                .add(itemPool(zBlocks.FRESH_CHEESE.get(), 8, 1, 3))
                                                .add(itemPool(zBlocks.SEALED_CHEESE.get(), 7, 1, 3))
                                                .add(itemPool(zBlocks.MATURED_CHEESE.get(), 6, 1, 3))
                                                .add(itemPool(zBlocks.AGED_CHEESE.get(), 5, 1, 3))

                                ));

                b.accept(BURIED_POT, LootTable.lootTable()
                                .withPool(LootPool.lootPool()
                                                .setRolls(ConstantValue.exactly(1))

                                                .add(itemPool(LibItems.SAW.get(), 2))
                                                .add(itemPool(LibItems.HAMMER.get(), 2))

                                                .add(itemPool(Items.RAW_COPPER, 5, 3, 12))
                                                .add(itemPool(Items.RAW_IRON, 3, 3, 8))
                                                .add(itemPool(Items.RAW_GOLD, 1, 3, 5))

                                                .add(itemPool(LibItems.COPPER_COIL.get(), 5, 2, 5))
                                                .add(itemPool(LibItems.PATINA.get(), 5, 2, 6))
                                                .add(itemPool(LibItems.SAWDUST.get(), 5, 4, 12))

                                                .add(itemPool(zItems.AMBER.get(), 15, 5, 18))
                                                .add(itemPool(zItems.SAP.get(), 15, 4, 12))
                                                .add(itemPool(zItems.GLUE.get(), 15, 4, 12))
                                                .add(itemPool(zItems.BITUMEN.get(), 15, 4, 12))

                                                .add(itemPool(zItems.SOYBEANS.get(), 20, 4, 12))
                                                .add(itemPool(zItems.CAVE_WHEAT_SEEDS.get(), 20, 4, 12))
                                                .add(itemPool(zItems.HEMP_SEEDS.get(), 20, 4, 12))

                                                .add(itemPool(zItems.BLUEBERRIES_SOUP.get(), 25, 1, 6))
                                                .add(itemPool(zItems.IRONBERRIES_SOUP.get(), 25, 1, 6))
                                                .add(itemPool(zItems.GLOW_BERRIES_SOUP.get(), 25, 1, 6))
                                                .add(itemPool(zItems.SWEET_BERRIES_SOUP.get(), 25, 1, 6))

                                                .add(itemPool(zItems.HEMP.get(), 40, 4, 16))
                                                .add(itemPool(zItems.BLUEBERRIES.get(), 40, 4, 16))
                                                .add(itemPool(zItems.OLIVES.get(), 40, 4, 16))
                                                .add(itemPool(zItems.ALOE.get(), 40, 4, 16))
                                                .add(itemPool(zBlocks.LAVENDER.get(), 40, 4, 16))
                                                .add(itemPool(zItems.IRONBERRIES.get(), 40, 4, 16))

                                                .add(itemPool(zItems.CLOTH.get(), 5, 2, 5))
                                                .add(itemPool(zBlocks.ROPE.get(), 5, 5, 15))
                                                .add(itemPool(zItems.CORK.get(), 5, 5, 15))

                                                .add(itemPool(zItems.SULFUR_GOO.get(), 3, 5, 15))

                                                .add(itemPool(zItems.TREATED_CORK.get(), 1, 5, 15))

                                ));

        }

}