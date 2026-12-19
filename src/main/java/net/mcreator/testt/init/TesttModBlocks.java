/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.testt.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import net.mcreator.testt.block.TestblockBlock;
import net.mcreator.testt.TesttMod;

import java.util.function.Function;

public class TesttModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(TesttMod.MODID);
	public static final DeferredBlock<Block> TESTBLOCK;
	static {
		TESTBLOCK = register("testblock", TestblockBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}