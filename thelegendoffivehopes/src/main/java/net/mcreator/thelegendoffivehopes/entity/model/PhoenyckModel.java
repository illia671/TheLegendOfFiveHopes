package net.mcreator.thelegendoffivehopes.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.thelegendoffivehopes.entity.PhoenyckEntity;

public class PhoenyckModel extends GeoModel<PhoenyckEntity> {
	@Override
	public ResourceLocation getAnimationResource(PhoenyckEntity entity) {
		return new ResourceLocation("thelegendoffivehopes", "animations/phonyck.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(PhoenyckEntity entity) {
		return new ResourceLocation("thelegendoffivehopes", "geo/phonyck.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(PhoenyckEntity entity) {
		return new ResourceLocation("thelegendoffivehopes", "textures/entities/" + entity.getTexture() + ".png");
	}

}
