package ch.pinstudio.terramod.block;

import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class TerraGemmeOreBlock extends Block {
	public TerraGemmeOreBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.ANCIENT_DEBRIS).strength(1f, 10f).requiresCorrectToolForDrops());
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 15;
	}

	@Override
	public int getExpDrop(BlockState state, LevelAccessor level, BlockPos pos, BlockEntity blockEntity, Entity breaker, ItemStack tool) {
		return Mth.randomBetweenInclusive(level.getRandom(), 10, 100);
	}
}