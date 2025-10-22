/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.paladium.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.paladium.PaladiumMod;

public class PaladiumModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PaladiumMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> POLYRISK = REGISTRY.register("polyrisk",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.paladium.polyrisk")).icon(() -> new ItemStack(PaladiumModBlocks.PORTAIL_BLOCK.get())).displayItems((parameters, tabData) -> {
				tabData.accept(PaladiumModBlocks.PORTAIL_BLOCK.get().asItem());
				tabData.accept(PaladiumModItems.PALADIUMINGOT.get());
				tabData.accept(PaladiumModItems.PALADIUMARMOR_HELMET.get());
				tabData.accept(PaladiumModItems.PALADIUMARMOR_CHESTPLATE.get());
				tabData.accept(PaladiumModItems.PALADIUMARMOR_LEGGINGS.get());
				tabData.accept(PaladiumModItems.PALADIUMARMOR_BOOTS.get());
				tabData.accept(PaladiumModItems.PALADIM_SWORD.get());
				tabData.accept(PaladiumModItems.PALADIUM_AXE.get());
				tabData.accept(PaladiumModItems.PALADIUM_PICKAXE.get());
				tabData.accept(PaladiumModItems.PALADIUM_SHOVEL.get());
				tabData.accept(PaladiumModItems.PALADIUM_HOE.get());
				tabData.accept(PaladiumModBlocks.PALADIUM_BLOCK.get().asItem());
				tabData.accept(PaladiumModItems.POLYRISK_1.get());
				tabData.accept(PaladiumModBlocks.HERBEROUGE.get().asItem());
				tabData.accept(PaladiumModBlocks.TERREROUGE.get().asItem());
			}).withSearchBar().build());
}