package ch.pinstudio.terramod.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class TerraGemmeItem extends Item {
	public TerraGemmeItem(Item.Properties properties) {
		super(properties.rarity(Rarity.UNCOMMON).fireResistant());
	}
}