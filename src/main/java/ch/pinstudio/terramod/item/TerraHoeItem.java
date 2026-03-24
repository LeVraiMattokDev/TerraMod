package ch.pinstudio.terramod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.HoeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class TerraHoeItem extends HoeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3026, 5f, 0, 17, TagKey.create(Registries.ITEM, ResourceLocation.parse("terramod:terra_hoe_repair_items")));

	public TerraHoeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 4f, -3f, properties.fireResistant());
	}
}