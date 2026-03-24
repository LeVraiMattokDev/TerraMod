package ch.pinstudio.terramod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class NocturiteSwordItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2350, 4f, 0, 2, TagKey.create(Registries.ITEM, ResourceLocation.parse("terramod:nocturite_sword_repair_items")));

	public NocturiteSwordItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 3f, -2.4f));
	}
}