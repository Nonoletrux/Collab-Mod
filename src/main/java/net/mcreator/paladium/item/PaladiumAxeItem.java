package net.mcreator.paladium.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class PaladiumAxeItem extends AxeItem {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 5000, 10f, 0, 20, TagKey.create(Registries.ITEM, ResourceLocation.parse("paladium:paladium_axe_repair_items")));

	public PaladiumAxeItem(Item.Properties properties) {
		super(TOOL_MATERIAL, 14f, -1f, properties);
	}
}