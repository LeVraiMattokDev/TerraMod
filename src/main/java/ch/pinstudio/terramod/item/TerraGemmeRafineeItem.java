package ch.pinstudio.terramod.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class TerraGemmeRafineeItem extends Item {
	public TerraGemmeRafineeItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE));
	}
}