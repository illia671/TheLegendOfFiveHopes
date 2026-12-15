
package net.mcreator.thelegendoffivehopes.item;

import top.theillusivec4.curios.api.type.capability.ICurioItem;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class PhoenixCamoItem extends Item implements ICurioItem {
	public PhoenixCamoItem() {
		super(new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
	}
}
