package net.mcreator.thelegendoffivehopes.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelGuardianSenseiClothes<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("thelegendoffivehopes", "model_guardian_sensei_clothes"), "main");
	public final ModelPart boady;
	public final ModelPart right_arm;
	public final ModelPart left_arm;
	public final ModelPart right_leg;
	public final ModelPart left_leg;

	public ModelGuardianSenseiClothes(ModelPart root) {
		this.boady = root.getChild("boady");
		this.right_arm = root.getChild("right_arm");
		this.left_arm = root.getChild("left_arm");
		this.right_leg = root.getChild("right_leg");
		this.left_leg = root.getChild("left_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition boady = partdefinition.addOrReplaceChild("boady", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -0.3F, 0.0F));
		PartDefinition torso_r1 = boady.addOrReplaceChild("torso_r1", CubeListBuilder.create().texOffs(0, 67).addBox(-5.5F, -4.5F, 0.0F, 11.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 14.1F, -3.75F, -0.3927F, 0.0F, 0.0F));
		PartDefinition torso_r2 = boady.addOrReplaceChild("torso_r2", CubeListBuilder.create().texOffs(0, 67).addBox(-5.5F, -4.5F, 0.0F, 11.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 14.1F, 3.75F, 2.7489F, 0.0F, -3.1416F));
		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(16, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(40, 37).mirror()
				.addBox(-3.0F, 4.0415F, -1.925F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.2232F)).mirror(false).texOffs(48, 20).addBox(-3.0F, 6.339F, -1.8F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.4658F)), PartPose.offset(-5.0F, 1.7F, 0.0F));
		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(16, 16).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(40, 26)
				.addBox(-1.0F, 4.0415F, -1.925F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.2232F)).texOffs(48, 14).addBox(-1.0F, 6.339F, -1.8F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.4658F)), PartPose.offset(5.0F, 1.7F, 0.0F));
		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg",
				CubeListBuilder.create().texOffs(28, 28).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(12, 46).addBox(-1.9F, 5.2512F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).texOffs(41, 43)
						.addBox(-1.9F, 4.6659F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.5F)).texOffs(12, 52).addBox(-1.9F, 2.5927F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).texOffs(0, 32).mirror()
						.addBox(-1.9F, 0.15F, -2.0F, 4.0F, 4.15F, 4.0F, new CubeDeformation(0.2F)).mirror(false),
				PartPose.offset(-2.0F, 11.7F, 0.0F));
		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg",
				CubeListBuilder.create().texOffs(28, 28).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(-0.025F)).texOffs(0, 32).addBox(-2.1F, 0.15F, -2.0F, 4.0F, 4.15F, 4.0F, new CubeDeformation(0.2F)).texOffs(52, 28)
						.addBox(-2.1F, 2.5927F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).texOffs(0, 48).addBox(-2.1F, 5.2512F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).texOffs(48, 8)
						.addBox(-2.1F, 4.6659F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.5F)),
				PartPose.offset(2.0F, 11.7F, 0.0F));
		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		boady.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
