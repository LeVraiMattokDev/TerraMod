/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import ch.pinstudio.terramod.block.TerraGemmeOreBlock;
import ch.pinstudio.terramod.block.TerraGemmeBlocBlock;
import ch.pinstudio.terramod.block.NocturiteOreBlock;
import ch.pinstudio.terramod.block.NocturiteBlockBlock;
import ch.pinstudio.terramod.block.CrateTestBlock;
import ch.pinstudio.terramod.TerramodMod;

public class TerramodModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(TerramodMod.MODID);
	public static final DeferredBlock<Block> TERRA_GEMME_ORE;
	public static final DeferredBlock<Block> TERRA_GEMME_BLOC;
	public static final DeferredBlock<Block> NOCTURITE_ORE;
	public static final DeferredBlock<Block> NOCTURITE_BLOCK;
	public static final DeferredBlock<Block> CRATE_TEST;
	static {
		TERRA_GEMME_ORE = REGISTRY.register("terra_gemme_ore", TerraGemmeOreBlock::new);
		TERRA_GEMME_BLOC = REGISTRY.register("terra_gemme_bloc", TerraGemmeBlocBlock::new);
		NOCTURITE_ORE = REGISTRY.register("nocturite_ore", NocturiteOreBlock::new);
		NOCTURITE_BLOCK = REGISTRY.register("nocturite_block", NocturiteBlockBlock::new);
		CRATE_TEST = REGISTRY.register("crate_test", CrateTestBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}