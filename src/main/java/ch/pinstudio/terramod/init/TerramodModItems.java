/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Item;

import java.util.function.Function;

import ch.pinstudio.terramod.item.TestcdItem;
import ch.pinstudio.terramod.item.SuperitemItem;
import ch.pinstudio.terramod.TerramodMod;

public class TerramodModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(TerramodMod.MODID);
	public static final DeferredItem<Item> TESTPICK;
	public static final DeferredItem<Item> SUPERITEM;
	public static final DeferredItem<Item> PATRICK_SPAWN_EGG;
	public static final DeferredItem<Item> CANARD_SPAWN_EGG;
	static {
		TESTPICK = register("testpick", TestcdItem::new);
		SUPERITEM = register("superitem", SuperitemItem::new);
		PATRICK_SPAWN_EGG = register("patrick_spawn_egg", properties -> new SpawnEggItem(TerramodModEntities.PATRICK.get(), properties));
		CANARD_SPAWN_EGG = register("canard_spawn_egg", properties -> new SpawnEggItem(TerramodModEntities.CANARD.get(), properties));
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, new Item.Properties());
	}
}