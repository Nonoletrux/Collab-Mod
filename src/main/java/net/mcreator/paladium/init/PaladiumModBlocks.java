/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.paladium.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import net.mcreator.paladium.block.PortailBlockBlock;
import net.mcreator.paladium.block.Polyrisk1PortalBlock;
import net.mcreator.paladium.block.PaladiumBlockBlock;
import net.mcreator.paladium.block.HerberougeBlock;
import net.mcreator.paladium.PaladiumMod;

import java.util.function.Function;

public class PaladiumModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(PaladiumMod.MODID);
	public static final DeferredBlock<Block> PORTAIL_BLOCK = register("portail_block", PortailBlockBlock::new);
	public static final DeferredBlock<Block> PALADIUM_BLOCK = register("paladium_block", PaladiumBlockBlock::new);
	public static final DeferredBlock<Block> POLYRISK_1_PORTAL = register("polyrisk_1_portal", Polyrisk1PortalBlock::new);
	public static final DeferredBlock<Block> HERBEROUGE = register("herberouge", HerberougeBlock::new);
	public static final DeferredBlock<Block> TERREROUGE = register("terrerouge", TerrerougeBlock::new);

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier, BlockBehaviour.Properties.of());
	}
}