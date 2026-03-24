package ch.pinstudio.terramod.block;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class NocturiteBlockBlock extends Block {
	public NocturiteBlockBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.METAL).strength(1f, 20f));
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 15;
	}
}