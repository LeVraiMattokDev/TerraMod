/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import ch.pinstudio.terramod.TerramodMod;

@EventBusSubscriber
public class TerramodModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TerramodMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TERRA_MOD = REGISTRY.register("terra_mod",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.terramod.terra_mod")).icon(() -> new ItemStack(TerramodModItems.TERRA_GEMME.get())).displayItems((parameters, tabData) -> {
				tabData.accept(TerramodModItems.TERRA_SHOVEL.get());
				tabData.accept(TerramodModItems.TERRA_AXE.get());
				tabData.accept(TerramodModBlocks.TERRA_GEMME_ORE.get().asItem());
				tabData.accept(TerramodModBlocks.TERRA_GEMME_BLOC.get().asItem());
				tabData.accept(TerramodModItems.TERRA_PICKAXE.get());
				tabData.accept(TerramodModItems.TERRA_GEMME.get());
				tabData.accept(TerramodModItems.TERRA_SWORD.get());
				tabData.accept(TerramodModItems.TERRA_HOE.get());
				tabData.accept(TerramodModItems.TERRA_ARMOR_HELMET.get());
				tabData.accept(TerramodModItems.TERRA_ARMOR_CHESTPLATE.get());
				tabData.accept(TerramodModItems.TERRA_ARMOR_LEGGINGS.get());
				tabData.accept(TerramodModItems.TERRA_ARMOR_BOOTS.get());
				tabData.accept(TerramodModItems.TERRA_GEMME_RAFINEE.get());
				tabData.accept(TerramodModBlocks.NOCTURITE_ORE.get().asItem());
				tabData.accept(TerramodModItems.NOCTURITE.get());
				tabData.accept(TerramodModBlocks.NOCTURITE_BLOCK.get().asItem());
				tabData.accept(TerramodModItems.NOCTURITE_SWORD.get());
			}).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(TerramodModItems.TESTPICK.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(TerramodModItems.PATRICK_SPAWN_EGG.get());
			tabData.accept(TerramodModItems.CANARD_SPAWN_EGG.get());
			tabData.accept(TerramodModItems.TERRAWOLFTEST_SPAWN_EGG.get());
		}
	}
}