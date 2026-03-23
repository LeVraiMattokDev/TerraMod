package ch.pinstudio.terramod.item;

public class TerraPickaxeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3026, 4f, 0, 17, TagKey.create(Registries.ITEM, ResourceLocation.parse("terramod:terra_pickaxe_repair_items")));

	public TerraPickaxeItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 3f, -3f).fireResistant());
	}
}