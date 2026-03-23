package ch.pinstudio.terramod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class TerraAxeItem extends AxeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3026, 10f, 0, 17, TagKey.create(Registries.ITEM, ResourceLocation.parse("terramod:terra_axe_repair_items")));

	public TerraAxeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 10f, -3f, properties.fireResistant());
	}
}