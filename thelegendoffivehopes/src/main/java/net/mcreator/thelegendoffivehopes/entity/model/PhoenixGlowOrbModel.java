package net.mcreator.thelegendoffivehopes.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thelegendoffivehopes.entity.PhoenixGlowOrbEntity;

public class PhoenixGlowOrbModel extends GeoModel<PhoenixGlowOrbEntity> {
	@Override
	public ResourceLocation getAnimationResource(PhoenixGlowOrbEntity entity) {
		return new ResourceLocation("thelegendoffivehopes", "animations/phonix.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(PhoenixGlowOrbEntity entity) {
		return new ResourceLocation("thelegendoffivehopes", "geo/phonix.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(PhoenixGlowOrbEntity entity) {
		return new ResourceLocation("thelegendoffivehopes", "textures/entities/" + entity.getTexture() + ".png");
	}

}
