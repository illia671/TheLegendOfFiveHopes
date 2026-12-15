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

// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelguardianform<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("thelegendoffivehopes", "modelguardianform"), "main");
	public final ModelPart body;
	public final ModelPart torso;
	public final ModelPart right_arm;
	public final ModelPart left_arm;
	public final ModelPart right_leg;
	public final ModelPart left_leg;
	public final ModelPart right_boots;
	public final ModelPart left_boots;

	public Modelguardianform(ModelPart root) {
		this.body = root.getChild("body");
		this.torso = this.body.getChild("torso");
		this.right_arm = this.body.getChild("right_arm");
		this.left_arm = this.body.getChild("left_arm");
		this.right_leg = this.body.getChild("right_leg");
		this.left_leg = this.body.getChild("left_leg");
		this.right_boots = this.body.getChild("right_boots");
		this.left_boots = this.body.getChild("left_boots");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 11.7F, 0.0F));
		PartDefinition torso = body
				.addOrReplaceChild("torso",
						CubeListBuilder.create().texOffs(228, 202).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(-0.025F)).texOffs(28, 13).addBox(-4.0F, 8.3F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.1732F)).texOffs(0, 0)
								.addBox(-0.2439F, 3.7317F, -2.4146F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3902F)).texOffs(0, 0).addBox(-1.2195F, 3.7317F, -2.4146F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3902F)),
						PartPose.offset(0.0F, -12.0F, 0.0F));
		PartDefinition torso_r1 = torso.addOrReplaceChild("torso_r1", CubeListBuilder.create().texOffs(42, 49).mirror().addBox(-2.0F, -2.5F, -1.5F, 4.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-2.5637F, 11.9643F, -0.9683F, -0.2079F, -0.011F, 0.218F));
		PartDefinition torso_r2 = torso.addOrReplaceChild("torso_r2", CubeListBuilder.create().texOffs(42, 49).addBox(-2.0F, -2.5F, -1.5F, 4.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.5637F, 11.9643F, -0.9683F, -0.2079F, 0.011F, -0.218F));
		PartDefinition torso_r3 = torso.addOrReplaceChild("torso_r3", CubeListBuilder.create().texOffs(40, 0).mirror().addBox(-2.0F, -2.5F, -1.5F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-2.5637F, 11.9643F, 0.8909F, 0.2079F, 0.011F, 0.218F));
		PartDefinition torso_r4 = torso.addOrReplaceChild("torso_r4", CubeListBuilder.create().texOffs(40, 0).addBox(-3.0F, -2.5F, -1.5F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.5637F, 11.9643F, 0.8909F, 0.2079F, -0.011F, -0.218F));
		PartDefinition right_arm = body.addOrReplaceChild(
				"right_arm", CubeListBuilder.create().texOffs(16, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(25, 42).addBox(-3.0F, 3.5683F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3195F))
						.texOffs(48, 20).addBox(-3.0F, 2.739F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.4658F)).texOffs(40, 37).addBox(-3.0F, 0.6415F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.2232F)),
				PartPose.offset(-5.0F, -10.0F, 0.0F));
		PartDefinition left_arm = body
				.addOrReplaceChild(
						"left_arm", CubeListBuilder.create().texOffs(16, 16).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 42).addBox(-1.0F, 3.5683F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3195F))
								.texOffs(48, 14).addBox(-1.0F, 2.739F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.4658F)).texOffs(40, 26).addBox(-1.0F, 0.6415F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.2232F)),
						PartPose.offset(5.0F, -10.0F, 0.0F));
		PartDefinition right_leg = body.addOrReplaceChild(
				"right_leg", CubeListBuilder.create().texOffs(12, 46).addBox(-1.9F, 5.2512F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).texOffs(41, 43).addBox(-1.9F, 4.6659F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.5F))
						.texOffs(12, 52).addBox(-1.9F, 2.5927F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).texOffs(0, 32).mirror().addBox(-1.9F, 0.15F, -2.0F, 4.0F, 4.15F, 4.0F, new CubeDeformation(0.2F)).mirror(false),
				PartPose.offset(-2.0F, 0.0F, 0.0F));
		PartDefinition left_leg = body.addOrReplaceChild("left_leg",
				CubeListBuilder.create().texOffs(0, 32).addBox(-2.1F, 0.15F, -2.0F, 4.0F, 4.15F, 4.0F, new CubeDeformation(0.2F)).texOffs(52, 28).addBox(-2.1F, 2.5927F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).texOffs(0, 48)
						.addBox(-2.1F, 5.2512F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.3F)).texOffs(48, 8).addBox(-2.1F, 4.6659F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.5F)),
				PartPose.offset(2.0F, 0.0F, 0.0F));
		PartDefinition right_boots = body.addOrReplaceChild("right_boots", CubeListBuilder.create().texOffs(28, 28).addBox(-4.0F, -12.3F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.3F, 0.0F));
		PartDefinition left_boots = body.addOrReplaceChild("left_boots", CubeListBuilder.create().texOffs(28, 28).addBox(0.0F, -12.3F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(-0.025F)), PartPose.offset(0.0F, 12.3F, 0.0F));
		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
