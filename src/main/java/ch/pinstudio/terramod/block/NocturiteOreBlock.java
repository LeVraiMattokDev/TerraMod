package ch.pinstudio.terramod.block;

import org.checkerframework.checker.units.qual.s;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class NocturiteOreBlock extends Block {
	public NocturiteOreBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.METAL).strength(1f, 10f).lightLevel(s -> 4).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BANJO));
	}

	@Override
	public int getLightBlock(BlockState state) {
		return 15;
	}
}