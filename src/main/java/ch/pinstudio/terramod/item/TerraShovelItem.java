package ch.pinstudio.terramod.item;

public class TerraShovelItem extends ShovelItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3026, 10f, 0, 17, TagKey.create(Registries.ITEM, ResourceLocation.parse("terramod:terra_shovel_repair_items")));

	public TerraShovelItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 3f, -3f, properties.fireResistant());
	}
}