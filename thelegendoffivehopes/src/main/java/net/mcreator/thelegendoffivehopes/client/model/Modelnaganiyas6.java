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
public class Modelnaganiyas6<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("thelegendoffivehopes", "modelnaganiyas_6"), "main");
	public final ModelPart Head;
	public final ModelPart bone2;
	public final ModelPart Body;
	public final ModelPart LeftArm;
	public final ModelPart RightArm;
	public final ModelPart RightLeg;
	public final ModelPart LeftLeg;

	public Modelnaganiyas6(ModelPart root) {
		this.Head = root.getChild("Head");
		this.bone2 = this.Head.getChild("bone2");
		this.Body = root.getChild("Body");
		this.LeftArm = root.getChild("LeftArm");
		this.RightArm = root.getChild("RightArm");
		this.RightLeg = root.getChild("RightLeg");
		this.LeftLeg = root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 37).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.025F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition bone2 = Head.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(0.0F, -6.4032F, 0.0F));
		PartDefinition cube_r1 = bone2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-14.0F, -7.3974F, -9.1418F, 28.0F, 22.0F, 15.0F, new CubeDeformation(-6.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.1432F, 0.0F, 0.0F));
		PartDefinition cube_r2 = bone2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-14.0F, -7.3974F, -9.1418F, 28.0F, 22.0F, 15.0F, new CubeDeformation(-6.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.9984F, 0.0F, -3.1416F));
		PartDefinition cube_r3 = bone2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-14.0F, -7.3974F, -9.1418F, 28.0F, 22.0F, 15.0F, new CubeDeformation(-6.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 1.1432F));
		PartDefinition cube_r4 = bone2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 0).addBox(-14.0F, -7.3974F, -9.1418F, 28.0F, 22.0F, 15.0F, new CubeDeformation(-6.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, -1.1432F));
		PartDefinition Body = partdefinition.addOrReplaceChild("Body",
				CubeListBuilder.create().texOffs(0, 112).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)).texOffs(27, 112).addBox(-4.0F, 0.0F, -2.01F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)).texOffs(56, 37)
						.addBox(-4.0F, 9.85F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.225F)).texOffs(0, 0).addBox(-1.6F, 9.3F, -3.2F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.64F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition cube_r5 = Body.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(78, 122).addBox(-1.0F, -2.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.3F, 11.8F, -2.5F, -0.1708F, -0.0361F, -0.2063F));
		PartDefinition cube_r6 = Body.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(69, 122).addBox(-2.0F, -2.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.3F, 11.8F, -2.5F, -0.1632F, 0.0623F, 0.3614F));
		PartDefinition Body_r1 = Body.addOrReplaceChild("Body_r1", CubeListBuilder.create().texOffs(64, 52).addBox(-4.0F, 0.75F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.2211F)),
				PartPose.offsetAndRotation(-0.3F, 9.2F, 0.0F, 0.0F, 0.0F, -0.1745F));
		PartDefinition Body_r2 = Body.addOrReplaceChild("Body_r2", CubeListBuilder.create().texOffs(56, 47).addBox(-4.0F, 0.75F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.2211F)),
				PartPose.offsetAndRotation(0.2F, 8.4F, 0.0F, 0.0F, 0.0F, 0.2094F));
		PartDefinition Body_r3 = Body.addOrReplaceChild("Body_r3", CubeListBuilder.create().texOffs(64, 57).addBox(-4.0F, 0.75F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.2225F)),
				PartPose.offsetAndRotation(0.2F, 9.6F, 0.0F, 0.0F, 0.0F, 0.1222F));
		PartDefinition Body_r4 = Body.addOrReplaceChild("Body_r4", CubeListBuilder.create().texOffs(56, 42).addBox(-4.0F, 0.75F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.2225F)),
				PartPose.offsetAndRotation(-0.2F, 8.3F, 0.0F, 0.0F, 0.0F, -0.1571F));
		PartDefinition cube_r7 = Body.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(57, 126).addBox(-0.95F, -0.025F, -4.173F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)),
				PartPose.offsetAndRotation(1.7451F, 7.0306F, 1.615F, 0.0F, 0.0F, -0.829F));
		PartDefinition cube_r8 = Body.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(57, 126).addBox(-0.95F, -0.025F, -4.173F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)),
				PartPose.offsetAndRotation(1.7451F, 6.1306F, 1.615F, 0.0F, 0.0F, -0.829F));
		PartDefinition cube_r9 = Body.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(57, 126).addBox(-0.95F, -0.025F, -4.173F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)),
				PartPose.offsetAndRotation(1.7451F, 4.5306F, 1.615F, 0.0F, 0.0F, -0.829F));
		PartDefinition cube_r10 = Body.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(57, 126).addBox(-0.95F, -0.025F, -4.173F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)),
				PartPose.offsetAndRotation(1.7451F, 3.7306F, 1.615F, 0.0F, 0.0F, -0.829F));
		PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm",
				CubeListBuilder.create().texOffs(16, 53).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)).texOffs(0, 73).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)),
				PartPose.offset(5.0F, 2.0F, 0.0F));
		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(16, 53).mirror().addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)).mirror(false).texOffs(0, 73).mirror()
				.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offset(-5.0F, 2.0F, 0.0F));
		PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg",
				CubeListBuilder.create().texOffs(32, 53).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)).texOffs(112, 76).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)).mirror(false),
				PartPose.offset(-1.9F, 12.0F, 0.0F));
		PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg",
				CubeListBuilder.create().texOffs(32, 53).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)).mirror(false).texOffs(112, 76).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.2F)),
				PartPose.offset(1.9F, 12.0F, 0.0F));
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
