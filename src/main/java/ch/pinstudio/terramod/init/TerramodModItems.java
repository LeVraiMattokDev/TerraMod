/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import java.util.function.Function;

import ch.pinstudio.terramod.item.TestcdItem;
import ch.pinstudio.terramod.TerramodMod;

public class TerramodModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(TerramodMod.MODID);
	public static final DeferredItem<Item> TESTCD;
	public static final DeferredItem<Item> PLANT;
	static {
		TESTCD = register("testcd", TestcdItem::new);
		PLANT = block(TerramodModBlocks.PLANT);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), properties);
	}
}