package ch.pinstudio.terramod.item;

public class TerraGemmeItem extends Item {
	public TerraGemmeItem(Item.Properties properties) {
		super(properties.rarity(Rarity.UNCOMMON).fireResistant());
	}
}