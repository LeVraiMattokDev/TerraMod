package ch.pinstudio.terramod.item;

public class TerraSwordItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3026, 10f, 0, 17, TagKey.create(Registries.ITEM, ResourceLocation.parse("terramod:terra_sword_repair_items")));

	public TerraSwordItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 9f, -2.4f).fireResistant());
	}
}