/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.paladium.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.paladium.item.Polyrisk1Item;
import net.mcreator.paladium.item.PaladiumingotItem;
import net.mcreator.paladium.item.PaladiumarmorItem;
import net.mcreator.paladium.item.PaladiumShovelItem;
import net.mcreator.paladium.item.PaladiumPickaxeItem;
import net.mcreator.paladium.item.PaladiumHoeItem;
import net.mcreator.paladium.item.PaladiumAxeItem;
import net.mcreator.paladium.item.PaladimSwordItem;
import net.mcreator.paladium.PaladiumMod;

import java.util.function.Function;

public class PaladiumModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(PaladiumMod.MODID);
	public static final DeferredItem<Item> PORTAIL_BLOCK = block(PaladiumModBlocks.PORTAIL_BLOCK, new Item.Properties().rarity(Rarity.EPIC));
	public static final DeferredItem<Item> PALADIUMINGOT = register("paladiumingot", PaladiumingotItem::new);
	public static final DeferredItem<Item> PALADIUMARMOR_HELMET = register("paladiumarmor_helmet", PaladiumarmorItem.Helmet::new);
	public static final DeferredItem<Item> PALADIUMARMOR_CHESTPLATE = register("paladiumarmor_chestplate", PaladiumarmorItem.Chestplate::new);
	public static final DeferredItem<Item> PALADIUMARMOR_LEGGINGS = register("paladiumarmor_leggings", PaladiumarmorItem.Leggings::new);
	public static final DeferredItem<Item> PALADIUMARMOR_BOOTS = register("paladiumarmor_boots", PaladiumarmorItem.Boots::new);
	public static final DeferredItem<Item> PALADIM_SWORD = register("paladim_sword", PaladimSwordItem::new);
	public static final DeferredItem<Item> PALADIUM_AXE = register("paladium_axe", PaladiumAxeItem::new);
	public static final DeferredItem<Item> PALADIUM_PICKAXE = register("paladium_pickaxe", PaladiumPickaxeItem::new);
	public static final DeferredItem<Item> PALADIUM_SHOVEL = register("paladium_shovel", PaladiumShovelItem::new);
	public static final DeferredItem<Item> PALADIUM_HOE = register("paladium_hoe", PaladiumHoeItem::new);
	public static final DeferredItem<Item> PALADIUM_BLOCK = block(PaladiumModBlocks.PALADIUM_BLOCK);
	public static final DeferredItem<Item> POLYRISK_1 = register("polyrisk_1", Polyrisk1Item::new);
	public static final DeferredItem<Item> HERBEROUGE = block(PaladiumModBlocks.HERBEROUGE);
	public static final DeferredItem<Item> TERREROUGE = block(PaladiumModBlocks.TERREROUGE);

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), properties);
	}
}