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
public class ModelIllia<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("thelegendoffivehopes", "model_illia"), "main");
	public final ModelPart Head;
	public final ModelPart bone;
	public final ModelPart Body;
	public final ModelPart bone7;
	public final ModelPart Body2;
	public final ModelPart bone6;
	public final ModelPart LeftArm;
	public final ModelPart RightArm;
	public final ModelPart RightLeg;
	public final ModelPart LeftLeg;

	public ModelIllia(ModelPart root) {
		this.Head = root.getChild("Head");
		this.bone = this.Head.getChild("bone");
		this.Body = root.getChild("Body");
		this.bone7 = this.Body.getChild("bone7");
		this.Body2 = this.bone7.getChild("Body2");
		this.bone6 = this.Body.getChild("bone6");
		this.LeftArm = root.getChild("LeftArm");
		this.RightArm = root.getChild("RightArm");
		this.RightLeg = root.getChild("RightLeg");
		this.LeftLeg = root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Head = partdefinition.addOrReplaceChild(
				"Head", CubeListBuilder.create().texOffs(212, 221).addBox(-4.5F, -5.0929F, 0.475F, 9.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(228, 185).addBox(-4.0F, -7.0929F, 0.45F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
						.texOffs(228, 174).addBox(-0.5F, -9.2468F, -4.725F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.2F)).texOffs(188, 238).addBox(-0.5F, -9.2218F, -4.325F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.2F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(174, 246).addBox(-0.1376F, 0.1958F, 0.0518F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0025F)),
				PartPose.offsetAndRotation(5.541F, -0.4648F, -3.5233F, -0.0122F, -0.3924F, 0.7886F));
		PartDefinition Head_r2 = Head.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(186, 240).addBox(-0.001F, 0.0F, 0.0F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0025F)),
				PartPose.offsetAndRotation(5.4603F, -0.2844F, -4.4998F, -0.0116F, -0.2179F, 0.7864F));
		PartDefinition Head_r3 = Head.addOrReplaceChild("Head_r3",
				CubeListBuilder.create().texOffs(168, 210).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(208, 174).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 8.0F, 9.0F, new CubeDeformation(-0.05F)).mirror(false),
				PartPose.offsetAndRotation(4.1736F, -8.181F, -4.5F, 0.0F, 0.0F, -0.1614F));
		PartDefinition Head_r4 = Head.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(216, 191).addBox(-1.5F, -4.0F, -4.525F, 2.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0654F, -7.6929F, 0.0F, 0.0F, 0.0F, -1.3526F));
		PartDefinition Head_r5 = Head.addOrReplaceChild("Head_r5", CubeListBuilder.create().texOffs(234, 204).addBox(-4.5F, -2.5F, -1.5F, 9.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.4019F, 1.974F, -1.1781F, 0.0F, 0.0F));
		PartDefinition Head_r6 = Head.addOrReplaceChild("Head_r6", CubeListBuilder.create().texOffs(212, 208).addBox(-0.5F, -4.0F, -4.525F, 2.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.0654F, -7.6929F, 0.0F, 0.0F, 0.0F, 1.3526F));
		PartDefinition Head_r7 = Head.addOrReplaceChild("Head_r7", CubeListBuilder.create().texOffs(174, 246).mirror().addBox(0.1376F, 0.1958F, 0.0518F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0025F)).mirror(false),
				PartPose.offsetAndRotation(-5.541F, -0.4648F, -3.5233F, -0.0122F, 0.3924F, -0.7886F));
		PartDefinition Head_r8 = Head.addOrReplaceChild("Head_r8", CubeListBuilder.create().texOffs(186, 240).mirror().addBox(0.001F, 0.0F, 0.0F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0025F)).mirror(false),
				PartPose.offsetAndRotation(-5.4603F, -0.2844F, -4.4998F, -0.0116F, 0.2179F, -0.7864F));
		PartDefinition Head_r9 = Head.addOrReplaceChild("Head_r9",
				CubeListBuilder.create().texOffs(208, 174).addBox(0.0F, 0.0F, 0.0F, 1.0F, 8.0F, 9.0F, new CubeDeformation(-0.05F)).texOffs(168, 210).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-4.1736F, -8.181F, -4.5F, 0.0F, 0.0F, 0.1614F));
		PartDefinition bone = Head.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -32.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.025F)), PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition Head_r10 = Body.addOrReplaceChild("Head_r10", CubeListBuilder.create().texOffs(56, 87).mirror().addBox(-1.0025F, -6.0025F, 0.0025F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0025F)).mirror(false),
				PartPose.offsetAndRotation(-0.0879F, 4.1107F, -2.1324F, -0.0113F, 0.0002F, 0.7839F));
		PartDefinition Head_r11 = Body.addOrReplaceChild("Head_r11", CubeListBuilder.create().texOffs(56, 87).addBox(0.0025F, -6.0025F, 0.0025F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0025F)),
				PartPose.offsetAndRotation(0.0879F, 4.1107F, -2.1324F, -0.0113F, -0.0002F, -0.7839F));
		PartDefinition bone7 = Body.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition Body2 = bone7.addOrReplaceChild("Body2", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 0.0F));
		PartDefinition cube_r1 = Body2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(224, 63).addBox(-0.4431F, -1.3881F, -1.2353F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 13.5716F, -0.2381F, 0.394F, -0.0151F, -0.1739F));
		PartDefinition cube_r2 = Body2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(229, 99).addBox(0.5819F, -1.1928F, -2.3163F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 13.5716F, -0.2381F, -0.2867F, -0.0151F, -0.1739F));
		PartDefinition cube_r3 = Body2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(224, 63).mirror().addBox(-4.5569F, -1.3881F, -1.2353F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.0F, 13.5716F, -0.2381F, 0.394F, 0.0151F, 0.1739F));
		PartDefinition cube_r4 = Body2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(226, 91).addBox(-4.5819F, -1.1928F, -2.3163F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 13.5716F, -0.2381F, -0.2867F, 0.0151F, 0.1739F));
		PartDefinition bone6 = Body.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)), PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(0, 36).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)).mirror(false),
				PartPose.offset(5.0F, 2.0F, 0.0F));
		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(0, 36).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.025F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
		PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(0, 67).addBox(-1.9F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offset(-2.0F, 12.0F, 0.0F));
		PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(0, 67).mirror().addBox(-2.1F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.1F)).mirror(false), PartPose.offset(2.0F, 12.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 256, 256);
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
