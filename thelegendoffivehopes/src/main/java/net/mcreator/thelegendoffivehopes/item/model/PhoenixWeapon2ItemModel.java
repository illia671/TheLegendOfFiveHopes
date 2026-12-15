package net.mcreator.thelegendoffivehopes.item.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thelegendoffivehopes.item.PhoenixWeapon2Item;

public class PhoenixWeapon2ItemModel extends GeoModel<PhoenixWeapon2Item> {
	@Override
	public ResourceLocation getAnimationResource(PhoenixWeapon2Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "animations/phoenix_weapon.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(PhoenixWeapon2Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "geo/phoenix_weapon.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(PhoenixWeapon2Item animatable) {
		return new ResourceLocation("thelegendoffivehopes", "textures/item/phoenixweapon2_formodel.png");
	}
}
