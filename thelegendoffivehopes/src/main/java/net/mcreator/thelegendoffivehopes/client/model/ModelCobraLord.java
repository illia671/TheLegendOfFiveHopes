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
public class ModelCobraLord<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("thelegendoffivehopes", "model_cobra_lord"), "main");
	public final ModelPart Head;
	public final ModelPart bone2;
	public final ModelPart Body;
	public final ModelPart belt;
	public final ModelPart longcoat;
	public final ModelPart bone7;
	public final ModelPart LeftArm;
	public final ModelPart shoulder2;
	public final ModelPart bone6;
	public final ModelPart RightArm;
	public final ModelPart shoulder;
	public final ModelPart bone5;
	public final ModelPart RightLeg;
	public final ModelPart LeftLeg;

	public ModelCobraLord(ModelPart root) {
		this.Head = root.getChild("Head");
		this.bone2 = this.Head.getChild("bone2");
		this.Body = root.getChild("Body");
		this.belt = this.Body.getChild("belt");
		this.longcoat = this.Body.getChild("longcoat");
		this.bone7 = this.Body.getChild("bone7");
		this.LeftArm = root.getChild("LeftArm");
		this.shoulder2 = this.LeftArm.getChild("shoulder2");
		this.bone6 = this.LeftArm.getChild("bone6");
		this.RightArm = root.getChild("RightArm");
		this.shoulder = this.RightArm.getChild("shoulder");
		this.bone5 = this.RightArm.getChild("bone5");
		this.RightLeg = root.getChild("RightLeg");
		this.LeftLeg = root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.025F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition bone2 = Head.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(0.0F, -7.0F, 0.0F));
		PartDefinition cube_r1 = bone2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 16).addBox(-5.0F, -4.0F, -4.5F, 6.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2182F));
		PartDefinition cube_r2 = bone2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 115).mirror().addBox(-1.0F, -4.0F, -4.45F, 6.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3054F));
		PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition belt = Body.addOrReplaceChild("belt",
				CubeListBuilder.create().texOffs(0, 0).addBox(0.5F, -14.0F, -3.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(106, 81).addBox(1.0F, -13.0F, -2.5F, 2.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.3F, 0.0F));
		PartDefinition Body_r1 = belt.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(94, 108).addBox(-4.0F, -1.0F, -2.0F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.35F)),
				PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, 0.0F, 0.0F, -0.1745F));
		PartDefinition longcoat = Body.addOrReplaceChild("longcoat", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.425F, 16.55F, 1.375F, -0.2182F, 0.0F, 0.0F));
		PartDefinition Body_r2 = longcoat.addOrReplaceChild("Body_r2", CubeListBuilder.create().texOffs(3, 84).mirror().addBox(-2.5F, -6.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)).mirror(false),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4837F, -0.0114F, 0.1533F));
		PartDefinition Body_r3 = longcoat.addOrReplaceChild("Body_r3", CubeListBuilder.create().texOffs(3, 84).addBox(-3.5F, -6.0F, -2.0F, 6.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)),
				PartPose.offsetAndRotation(4.85F, 0.0F, 0.0F, 0.4837F, 0.0114F, -0.1533F));
		PartDefinition bone7 = Body.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)), PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offset(5.0F, 2.0F, 0.0F));
		PartDefinition shoulder2 = LeftArm.addOrReplaceChild("shoulder2", CubeListBuilder.create(), PartPose.offset(1.5F, -2.0F, 0.0F));
		PartDefinition cube_r3 = shoulder2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 75).mirror().addBox(-2.4F, -0.5F, -2.0F, 6.0F, 2.0F, 4.0F, new CubeDeformation(0.1F)).mirror(false),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1745F));
		PartDefinition bone6 = LeftArm.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(0, 36).mirror().addBox(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)).mirror(false), PartPose.offset(-5.0F, 22.0F, 0.0F));
		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));
		PartDefinition shoulder = RightArm.addOrReplaceChild("shoulder", CubeListBuilder.create(), PartPose.offset(-1.5F, -2.0F, 0.0F));
		PartDefinition cube_r4 = shoulder.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 75).addBox(-3.6F, -0.5F, -2.0F, 6.0F, 2.0F, 4.0F, new CubeDeformation(0.1F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1745F));
		PartDefinition bone5 = RightArm.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(0, 36).addBox(-8.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)), PartPose.offset(5.0F, 22.0F, 0.0F));
		PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(32, 42).addBox(-1.9F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offset(-2.0F, 12.0F, 0.0F));
		PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(32, 42).mirror().addBox(-2.1F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.1F)).mirror(false),
				PartPose.offset(2.0F, 12.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
