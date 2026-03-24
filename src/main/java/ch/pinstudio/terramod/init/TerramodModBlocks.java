/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

import ch.pinstudio.terramod.block.TerraGemmeOreBlock;
import ch.pinstudio.terramod.block.TerraGemmeBlocBlock;
import ch.pinstudio.terramod.block.NocturiteOreBlock;
import ch.pinstudio.terramod.block.NocturiteBlockBlock;
import ch.pinstudio.terramod.TerramodMod;

public class TerramodModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(TerramodMod.MODID);
	public static final DeferredBlock<Block> TERRA_GEMME_ORE;
	public static final DeferredBlock<Block> TERRA_GEMME_BLOC;
	public static final DeferredBlock<Block> NOCTURITE_ORE;
	public static final DeferredBlock<Block> NOCTURITE_BLOCK;
	static {
		TERRA_GEMME_ORE = register("terra_gemme_ore", TerraGemmeOreBlock::new);
		TERRA_GEMME_BLOC = register("terra_gemme_bloc", TerraGemmeBlocBlock::new);
		NOCTURITE_ORE = register("nocturite_ore", NocturiteOreBlock::new);
		NOCTURITE_BLOCK = register("nocturite_block", NocturiteBlockBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}