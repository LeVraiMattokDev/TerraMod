package ch.pinstudio.terramod.block;

import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class TerraGemmeBlocBlock extends Block {
	public TerraGemmeBlocBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.NETHERITE_BLOCK).strength(1f, 10f));
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 15;
	}
}