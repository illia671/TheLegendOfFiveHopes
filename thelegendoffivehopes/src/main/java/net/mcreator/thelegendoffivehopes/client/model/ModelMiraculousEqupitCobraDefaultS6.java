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
public class ModelMiraculousEqupitCobraDefaultS6<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("thelegendoffivehopes", "model_miraculous_equpit_cobra_default_s_6"), "main");
	public final ModelPart Head;
	public final ModelPart Body;
	public final ModelPart RightArm;
	public final ModelPart bone;
	public final ModelPart bone2;
	public final ModelPart bone3;
	public final ModelPart LeftArm;
	public final ModelPart RightLeg;
	public final ModelPart LeftLeg;

	public ModelMiraculousEqupitCobraDefaultS6(ModelPart root) {
		this.Head = root.getChild("Head");
		this.Body = root.getChild("Body");
		this.RightArm = root.getChild("RightArm");
		this.bone = this.RightArm.getChild("bone");
		this.bone2 = this.bone.getChild("bone2");
		this.bone3 = this.bone2.getChild("bone3");
		this.LeftArm = root.getChild("LeftArm");
		this.RightLeg = root.getChild("RightLeg");
		this.LeftLeg = root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(24, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
		PartDefinition bone = RightArm.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0F, 8.0F, -20.0F, 3.0283F, 0.0794F, -3.1394F));
		PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3035F, 2.108F, -17.3693F, 2.8727F, 1.4354F, 1.3008F));
		PartDefinition cube_r1 = bone2.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(116, 100).addBox(-0.1448F, -0.1611F, 4.6244F, 0.3F, 0.6F, 1.0F, new CubeDeformation(-0.077F)).texOffs(116, 100).addBox(-0.1448F, -0.1611F, 3.8244F, 0.3F, 0.6F, 1.0F, new CubeDeformation(-0.079F))
						.texOffs(116, 100).addBox(-0.1448F, -0.1611F, 3.1244F, 0.3F, 0.6F, 1.0F, new CubeDeformation(-0.0785F)).texOffs(116, 100).addBox(-0.1448F, -0.1611F, 2.3244F, 0.3F, 0.6F, 1.0F, new CubeDeformation(-0.079F)).texOffs(116, 100)
						.addBox(-0.1448F, -0.1611F, 1.5244F, 0.3F, 0.6F, 1.0F, new CubeDeformation(-0.08F)),
				PartPose.offsetAndRotation(5.0448F, 3.0611F, 0.1756F, -1.5706F, 0.0F, 3.0069F));
		PartDefinition cube_r2 = bone2.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(116, 100).addBox(0.0052F, -0.1611F, 1.9744F, 0.3F, 0.6F, 1.0F, new CubeDeformation(-0.08F)).texOffs(116, 100).addBox(0.0052F, -0.1611F, 1.1244F, 0.3F, 0.6F, 1.3F, new CubeDeformation(-0.07F)),
				PartPose.offsetAndRotation(2.0448F, 2.0611F, 0.1756F, -1.5706F, 0.0F, -1.7055F));
		PartDefinition cube_r3 = bone2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(116, 100).addBox(-0.1448F, -0.1462F, 0.9244F, 0.3F, 0.6F, 1.3F, new CubeDeformation(-0.05F)),
				PartPose.offsetAndRotation(1.0448F, 2.0611F, 0.1756F, -1.5706F, 0.0F, -1.7055F));
		PartDefinition cube_r4 = bone2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(116, 100).addBox(-0.3448F, -0.1462F, 0.7244F, 0.3F, 0.6F, 1.3F, new CubeDeformation(-0.03F)),
				PartPose.offsetAndRotation(0.0448F, 2.0611F, 0.1756F, -1.5706F, 0.0F, -1.7055F));
		PartDefinition cube_r5 = bone2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(116, 100).addBox(-0.8F, -0.1462F, 0.8244F, 0.3F, 0.6F, 1.3F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0448F, 0.0611F, 0.1756F, -1.571F, 0.0001F, -0.1347F));
		PartDefinition cube_r6 = bone2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(116, 104).addBox(-0.9F, -0.1962F, -1.1756F, 0.4F, 0.7F, 1.0F, new CubeDeformation(-0.01F)),
				PartPose.offsetAndRotation(1.0448F, 1.0611F, 0.1756F, -1.571F, 0.0001F, -0.1347F));
		PartDefinition cube_r7 = bone2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(113, 91).addBox(-1.0872F, -0.2962F, -0.6373F, 0.5F, 1.0F, 1.5F, new CubeDeformation(-0.02F)),
				PartPose.offsetAndRotation(1.0448F, -0.9389F, 0.1756F, -1.5708F, 0.0F, -0.0873F));
		PartDefinition cube_r8 = bone2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(116, 106).addBox(-1.11F, -1.3F, -2.3F, 0.6F, 1.0F, 0.8F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0448F, 0.0611F, -0.8244F, -1.5708F, 0.0F, -0.0873F));
		PartDefinition bone3 = bone2.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(1.0448F, 0.0611F, -0.8244F));
		PartDefinition cube_r9 = bone3.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(116, 112).addBox(-1.7F, -1.1F, -2.35F, 0.2F, 0.5F, 0.5F, new CubeDeformation(0.01F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 0.1745F));
		PartDefinition cube_r10 = bone3.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(116, 108).addBox(-0.9F, -1.1F, -2.7F, 0.2F, 0.5F, 0.7F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, -0.0873F));
		PartDefinition cube_r11 = bone3.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(116, 110).addBox(0.0525F, -0.1F, -0.6476F, 0.1F, 0.5F, 0.7F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, -2.0F, 1.0F, -1.5708F, 0.0F, 0.2618F));
		PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(0, 32).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(5.0F, 2.0F, 0.0F));
		PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(32, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(-1.9F, 12.0F, 0.0F));
		PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(16, 32).addBox(-0.1F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 24.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 128, 128);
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
