
package net.mcreator.thelegendoffivehopes.client.renderer;

import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.cache.object.BakedGeoModel;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import net.mcreator.thelegendoffivehopes.entity.model.PhoenixGlowOrbModel;
import net.mcreator.thelegendoffivehopes.entity.layer.PhoenixGlowOrbLayer;
import net.mcreator.thelegendoffivehopes.entity.PhoenixGlowOrbEntity;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class PhoenixGlowOrbRenderer extends GeoEntityRenderer<PhoenixGlowOrbEntity> {
	public PhoenixGlowOrbRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new PhoenixGlowOrbModel());
		this.shadowRadius = 0f;
		this.addRenderLayer(new PhoenixGlowOrbLayer(this));
	}

	@Override
	public RenderType getRenderType(PhoenixGlowOrbEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}

	@Override
	public void preRender(PoseStack poseStack, PhoenixGlowOrbEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green,
			float blue, float alpha) {
		float scale = 1f;
		this.scaleHeight = scale;
		this.scaleWidth = scale;
		super.preRender(poseStack, entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
