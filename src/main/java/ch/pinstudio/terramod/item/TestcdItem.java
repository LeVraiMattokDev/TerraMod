package ch.pinstudio.terramod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class TestcdItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2000, 1500f, 0, 15, TagKey.create(Registries.ITEM, ResourceLocation.parse("terramod:testpick_repair_items")));

	public TestcdItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 5f, -2f).fireResistant());
	}
}