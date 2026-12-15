package net.mcreator.thelegendoffivehopes.item.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thelegendoffivehopes.item.PhoenixWeapon4Item;

public class PhoenixWeapon4ItemModel extends GeoModel<PhoenixWeapon4Item> {
	@Override
	public ResourceLocation getAnimationResource(PhoenixWeapon4Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "animations/phoenix_weapon.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(PhoenixWeapon4Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "geo/phoenix_weapon.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(PhoenixWeapon4Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "textures/item/phoenixweapon4_formodel.png");
	}
}
