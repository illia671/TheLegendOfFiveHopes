package net.mcreator.thelegendoffivehopes.item.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thelegendoffivehopes.item.PhoenixWeapon1Item;

public class PhoenixWeapon1ItemModel extends GeoModel<PhoenixWeapon1Item> {
	@Override
	public ResourceLocation getAnimationResource(PhoenixWeapon1Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "animations/phoenix_weapon.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(PhoenixWeapon1Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "geo/phoenix_weapon.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(PhoenixWeapon1Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "textures/item/phoenixweapon1_formodel.png");
	}
}
