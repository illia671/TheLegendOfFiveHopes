package net.mcreator.thelegendoffivehopes.item.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thelegendoffivehopes.item.PhoenixWeapon3Item;

public class PhoenixWeapon3ItemModel extends GeoModel<PhoenixWeapon3Item> {
	@Override
	public ResourceLocation getAnimationResource(PhoenixWeapon3Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "animations/phoenix_weapon.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(PhoenixWeapon3Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "geo/phoenix_weapon.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(PhoenixWeapon3Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "textures/item/phoenixweapon3_formodel.png");
	}
}
