/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import java.util.function.Function;

import ch.pinstudio.terramod.item.*;
import ch.pinstudio.terramod.TerramodMod;

public class TerramodModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(TerramodMod.MODID);
	public static final DeferredItem<Item> TESTPICK;
	public static final DeferredItem<Item> SUPERITEM;
	public static final DeferredItem<Item> PATRICK_SPAWN_EGG;
	public static final DeferredItem<Item> TERRA_SHOVEL;
	public static final DeferredItem<Item> TERRA_AXE;
	public static final DeferredItem<Item> TERRA_GEMME_ORE;
	public static final DeferredItem<Item> TERRA_GEMME_BLOC;
	public static final DeferredItem<Item> TERRA_PICKAXE;
	public static final DeferredItem<Item> TERRA_GEMME;
	public static final DeferredItem<Item> TERRA_SWORD;
	public static final DeferredItem<Item> TERRA_HOE;
	public static final DeferredItem<Item> TERRA_ARMOR_HELMET;
	public static final DeferredItem<Item> TERRA_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> TERRA_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> TERRA_ARMOR_BOOTS;
	public static final DeferredItem<Item> CANARD_SPAWN_EGG;
	public static final DeferredItem<Item> TERRA_GEMME_RAFINEE;
	public static final DeferredItem<Item> NOCTURITE_ORE;
	public static final DeferredItem<Item> NOCTURITE;
	public static final DeferredItem<Item> NOCTURITE_BLOCK;
	public static final DeferredItem<Item> NOCTURITE_SWORD;
	static {
		TESTPICK = register("testpick", TestcdItem::new);
		SUPERITEM = register("superitem", SuperitemItem::new);
		PATRICK_SPAWN_EGG = register("patrick_spawn_egg", properties -> new SpawnEggItem(TerramodModEntities.PATRICK.get(), properties));
		TERRA_SHOVEL = register("terra_shovel", TerraShovelItem::new);
		TERRA_AXE = register("terra_axe", TerraAxeItem::new);
		TERRA_GEMME_ORE = block(TerramodModBlocks.TERRA_GEMME_ORE, new Item.Properties().rarity(Rarity.UNCOMMON));
		TERRA_GEMME_BLOC = block(TerramodModBlocks.TERRA_GEMME_BLOC);
		TERRA_PICKAXE = register("terra_pickaxe", TerraPickaxeItem::new);
		TERRA_GEMME = register("terra_gemme", TerraGemmeItem::new);
		TERRA_SWORD = register("terra_sword", TerraSwordItem::new);
		TERRA_HOE = register("terra_hoe", TerraHoeItem::new);
		TERRA_ARMOR_HELMET = register("terra_armor_helmet", TerraArmorItem.Helmet::new);
		TERRA_ARMOR_CHESTPLATE = register("terra_armor_chestplate", TerraArmorItem.Chestplate::new);
		TERRA_ARMOR_LEGGINGS = register("terra_armor_leggings", TerraArmorItem.Leggings::new);
		TERRA_ARMOR_BOOTS = register("terra_armor_boots", TerraArmorItem.Boots::new);
		CANARD_SPAWN_EGG = register("canard_spawn_egg", properties -> new SpawnEggItem(TerramodModEntities.CANARD.get(), properties));
		TERRA_GEMME_RAFINEE = register("terra_gemme_rafinee", TerraGemmeRafineeItem::new);
		NOCTURITE_ORE = block(TerramodModBlocks.NOCTURITE_ORE);
		NOCTURITE = register("nocturite", NocturiteItem::new);
		NOCTURITE_BLOCK = block(TerramodModBlocks.NOCTURITE_BLOCK);
		NOCTURITE_SWORD = register("nocturite_sword", NocturiteSwordItem::new);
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