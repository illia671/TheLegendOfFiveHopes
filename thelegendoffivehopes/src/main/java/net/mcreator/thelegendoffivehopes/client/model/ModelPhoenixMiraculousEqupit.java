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

// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelPhoenixMiraculousEqupit<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("thelegendoffivehopes", "model_phoenix_miraculous_equpit"), "main");
	public final ModelPart Head;
	public final ModelPart Body;
	public final ModelPart bone20;
	public final ModelPart RightArm;
	public final ModelPart bone12;
	public final ModelPart LeftArm;
	public final ModelPart RightLeg;
	public final ModelPart LeftLeg;

	public ModelPhoenixMiraculousEqupit(ModelPart root) {
		this.Head = root.getChild("Head");
		this.Body = root.getChild("Body");
		this.bone20 = this.Body.getChild("bone20");
		this.RightArm = root.getChild("RightArm");
		this.bone12 = this.RightArm.getChild("bone12");
		this.LeftArm = root.getChild("LeftArm");
		this.RightLeg = root.getChild("RightLeg");
		this.LeftLeg = root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition bone20 = Body.addOrReplaceChild("bone20",
				CubeListBuilder.create().texOffs(56, 54).addBox(-0.29F, -1.77F, -0.55F, 1.55F, 1.57F, 1.0F, new CubeDeformation(-0.425F)).texOffs(58, 57).addBox(-0.1F, -2.3F, -0.45F, 1.2F, 1.2F, 1.0F, new CubeDeformation(-0.425F)).texOffs(58, 60)
						.addBox(-0.05F, -1.975F, -0.45F, 1.1F, 1.1F, 1.0F, new CubeDeformation(-0.45F)).texOffs(48, 50).addBox(-2.075F, -3.4F, -0.35F, 5.8F, 2.3F, 0.8F, new CubeDeformation(-0.425F)).texOffs(45, 60).mirror()
						.addBox(0.075F, -2.475F, -0.425F, 3.2F, 2.4F, 0.8F, new CubeDeformation(-0.425F)).mirror(false).texOffs(45, 60).addBox(-2.275F, -2.475F, -0.45F, 3.2F, 2.4F, 0.8F, new CubeDeformation(-0.425F)).texOffs(56, 0).mirror()
						.addBox(0.075F, -2.475F, -0.35F, 3.2F, 2.4F, 0.8F, new CubeDeformation(-0.425F)).mirror(false).texOffs(56, 0).addBox(-2.275F, -2.475F, -0.35F, 3.2F, 2.4F, 0.8F, new CubeDeformation(-0.425F)),
				PartPose.offset(-0.4F, 2.9F, -2.1F));
		PartDefinition cube_r1 = bone20.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(48, 46).addBox(-3.4F, -1.925F, -3.35F, 5.8F, 2.3F, 0.8F, new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(1.325F, 0.0F, 0.0F, -1.5708F, 0.0F, 0.0F));
		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(24, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
		PartDefinition bone12 = RightArm.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offsetAndRotation(15.0F, -1.0F, 2.0F, -0.1309F, 0.0F, 0.0F));
		PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(0, 32).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(5.0F, 2.0F, 0.0F));
		PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(32, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(-1.9F, 12.0F, 0.0F));
		PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(16, 32).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(1.9F, 12.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
