/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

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
	public static final DeferredItem<Item> TERRAWOLFTEST_SPAWN_EGG;
	public static final DeferredItem<Item> COMMUN_KEY;
	public static final DeferredItem<Item> RARE_KEY;
	public static final DeferredItem<Item> EPIC_KEY;
	public static final DeferredItem<Item> PREMIUM_KEY;
	public static final DeferredItem<Item> CRATE_TEST;
	static {
		TESTPICK = REGISTRY.register("testpick", TestcdItem::new);
		SUPERITEM = REGISTRY.register("superitem", SuperitemItem::new);
		PATRICK_SPAWN_EGG = REGISTRY.register("patrick_spawn_egg", () -> new DeferredSpawnEggItem(TerramodModEntities.PATRICK, -16777216, -16724890, new Item.Properties()));
		TERRA_SHOVEL = REGISTRY.register("terra_shovel", TerraShovelItem::new);
		TERRA_AXE = REGISTRY.register("terra_axe", TerraAxeItem::new);
		TERRA_GEMME_ORE = block(TerramodModBlocks.TERRA_GEMME_ORE, new Item.Properties().rarity(Rarity.UNCOMMON));
		TERRA_GEMME_BLOC = block(TerramodModBlocks.TERRA_GEMME_BLOC);
		TERRA_PICKAXE = REGISTRY.register("terra_pickaxe", TerraPickaxeItem::new);
		TERRA_GEMME = REGISTRY.register("terra_gemme", TerraGemmeItem::new);
		TERRA_SWORD = REGISTRY.register("terra_sword", TerraSwordItem::new);
		TERRA_HOE = REGISTRY.register("terra_hoe", TerraHoeItem::new);
		TERRA_ARMOR_HELMET = REGISTRY.register("terra_armor_helmet", TerraArmorItem.Helmet::new);
		TERRA_ARMOR_CHESTPLATE = REGISTRY.register("terra_armor_chestplate", TerraArmorItem.Chestplate::new);
		TERRA_ARMOR_LEGGINGS = REGISTRY.register("terra_armor_leggings", TerraArmorItem.Leggings::new);
		TERRA_ARMOR_BOOTS = REGISTRY.register("terra_armor_boots", TerraArmorItem.Boots::new);
		CANARD_SPAWN_EGG = REGISTRY.register("canard_spawn_egg", () -> new DeferredSpawnEggItem(TerramodModEntities.CANARD, -205, -10066432, new Item.Properties()));
		TERRA_GEMME_RAFINEE = REGISTRY.register("terra_gemme_rafinee", TerraGemmeRafineeItem::new);
		NOCTURITE_ORE = block(TerramodModBlocks.NOCTURITE_ORE);
		NOCTURITE = REGISTRY.register("nocturite", NocturiteItem::new);
		NOCTURITE_BLOCK = block(TerramodModBlocks.NOCTURITE_BLOCK);
		NOCTURITE_SWORD = REGISTRY.register("nocturite_sword", NocturiteSwordItem::new);
		TERRAWOLFTEST_SPAWN_EGG = REGISTRY.register("terrawolftest_spawn_egg", () -> new DeferredSpawnEggItem(TerramodModEntities.TERRAWOLFTEST, -13369498, -16764160, new Item.Properties()));
		COMMUN_KEY = REGISTRY.register("commun_key", CommunKeyItem::new);
		RARE_KEY = REGISTRY.register("rare_key", RareKeyItem::new);
		EPIC_KEY = REGISTRY.register("epic_key", EpicKeyItem::new);
		PREMIUM_KEY = REGISTRY.register("premium_key", PremiumKeyItem::new);
		CRATE_TEST = block(TerramodModBlocks.CRATE_TEST);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}