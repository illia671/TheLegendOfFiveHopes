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
public class ModelDelaksDeleS6<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("thelegendoffivehopes", "model_delaks_dele_s_6"), "main");
	public final ModelPart Head;
	public final ModelPart Body;
	public final ModelPart bone;
	public final ModelPart bone5;
	public final ModelPart bone7;
	public final ModelPart bone9;
	public final ModelPart bone10;
	public final ModelPart bone18;
	public final ModelPart bone16;
	public final ModelPart bone17;
	public final ModelPart bone15;
	public final ModelPart bone14;
	public final ModelPart bone11;
	public final ModelPart bone19;
	public final ModelPart bone8;
	public final ModelPart bone12;
	public final ModelPart bone13;
	public final ModelPart bone20;
	public final ModelPart bone21;
	public final ModelPart bone22;
	public final ModelPart bone23;
	public final ModelPart bone24;
	public final ModelPart bone25;
	public final ModelPart bone26;
	public final ModelPart bone27;
	public final ModelPart bone28;
	public final ModelPart bone2;
	public final ModelPart RightArm;
	public final ModelPart LeftArm;
	public final ModelPart RightLeg;
	public final ModelPart LeftLeg;

	public ModelDelaksDeleS6(ModelPart root) {
		this.Head = root.getChild("Head");
		this.Body = root.getChild("Body");
		this.bone = this.Body.getChild("bone");
		this.bone5 = this.bone.getChild("bone5");
		this.bone7 = this.bone.getChild("bone7");
		this.bone9 = this.bone7.getChild("bone9");
		this.bone10 = this.bone.getChild("bone10");
		this.bone18 = this.bone10.getChild("bone18");
		this.bone16 = this.bone10.getChild("bone16");
		this.bone17 = this.bone10.getChild("bone17");
		this.bone15 = this.bone10.getChild("bone15");
		this.bone14 = this.bone10.getChild("bone14");
		this.bone11 = this.bone10.getChild("bone11");
		this.bone19 = this.bone10.getChild("bone19");
		this.bone8 = this.bone.getChild("bone8");
		this.bone12 = this.bone8.getChild("bone12");
		this.bone13 = this.bone8.getChild("bone13");
		this.bone20 = this.bone13.getChild("bone20");
		this.bone21 = this.bone8.getChild("bone21");
		this.bone22 = this.bone21.getChild("bone22");
		this.bone23 = this.bone21.getChild("bone23");
		this.bone24 = this.bone21.getChild("bone24");
		this.bone25 = this.bone21.getChild("bone25");
		this.bone26 = this.bone21.getChild("bone26");
		this.bone27 = this.bone21.getChild("bone27");
		this.bone28 = this.bone21.getChild("bone28");
		this.bone2 = this.Body.getChild("bone2");
		this.RightArm = root.getChild("RightArm");
		this.LeftArm = root.getChild("LeftArm");
		this.RightLeg = root.getChild("RightLeg");
		this.LeftLeg = root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition Body = partdefinition.addOrReplaceChild("Body",
				CubeListBuilder.create().texOffs(0, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)).texOffs(44, 71).addBox(0.5F, 10.0F, -2.51F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition cube_r1 = Body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(2, 2).mirror().addBox(-2.9962F, -3.0F, 2.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-1.0F, 4.0F, -4.0F, 0.0F, -0.3054F, 0.0F));
		PartDefinition cube_r2 = Body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(2, 2).addBox(1.0F, -3.0F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 4.0F, -2.0F, 0.0F, 0.1309F, 0.0F));
		PartDefinition cube_r3 = Body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(70, 7).addBox(-4.5F, -1.0F, -2.5F, 9.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.0F, 0.0F, -0.1309F));
		PartDefinition bone = Body.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition bone5 = bone.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		PartDefinition cube_r4 = bone5.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition cube_r5 = bone5.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition bone7 = bone.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));
		PartDefinition bone9 = bone7.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));
		PartDefinition cube_r6 = bone9.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition cube_r7 = bone9.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition bone10 = bone.addOrReplaceChild("bone10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.0F, 2.0F, -0.3927F, 0.0F, 0.0F));
		PartDefinition bone18 = bone10.addOrReplaceChild("bone18", CubeListBuilder.create(), PartPose.offset(-6.0F, 1.924F, 1.8682F));
		PartDefinition cube_r8 = bone18.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));
		PartDefinition bone16 = bone10.addOrReplaceChild("bone16", CubeListBuilder.create(), PartPose.offset(6.0F, 1.924F, 1.8682F));
		PartDefinition cube_r9 = bone16.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));
		PartDefinition bone17 = bone10.addOrReplaceChild("bone17", CubeListBuilder.create(), PartPose.offset(0.0F, 2.924F, 1.8682F));
		PartDefinition cube_r10 = bone17.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition bone15 = bone10.addOrReplaceChild("bone15", CubeListBuilder.create(), PartPose.offset(3.0F, 1.924F, 1.8682F));
		PartDefinition cube_r11 = bone15.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition bone14 = bone10.addOrReplaceChild("bone14", CubeListBuilder.create(), PartPose.offset(-3.0F, 1.924F, 1.8682F));
		PartDefinition cube_r12 = bone14.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition bone11 = bone10.addOrReplaceChild("bone11", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, 0.3927F));
		PartDefinition cube_r13 = bone11.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));
		PartDefinition bone19 = bone10.addOrReplaceChild("bone19", CubeListBuilder.create(), PartPose.offsetAndRotation(6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, -0.3491F));
		PartDefinition cube_r14 = bone19.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));
		PartDefinition bone8 = bone.addOrReplaceChild("bone8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 5.3768F, -0.3005F, -0.1309F, 0.0F, 0.0F));
		PartDefinition bone12 = bone8.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		PartDefinition bone13 = bone8.addOrReplaceChild("bone13", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));
		PartDefinition bone20 = bone13.addOrReplaceChild("bone20", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));
		PartDefinition bone21 = bone8.addOrReplaceChild("bone21", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.0F, 2.0F, -0.3927F, 0.0F, 0.0F));
		PartDefinition bone22 = bone21.addOrReplaceChild("bone22", CubeListBuilder.create(), PartPose.offset(-6.0F, 1.924F, 1.8682F));
		PartDefinition cube_r15 = bone22.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));
		PartDefinition bone23 = bone21.addOrReplaceChild("bone23", CubeListBuilder.create(), PartPose.offset(6.0F, 1.924F, 1.8682F));
		PartDefinition cube_r16 = bone23.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));
		PartDefinition bone24 = bone21.addOrReplaceChild("bone24", CubeListBuilder.create(), PartPose.offset(0.0F, 2.924F, 1.8682F));
		PartDefinition cube_r17 = bone24.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition bone25 = bone21.addOrReplaceChild("bone25", CubeListBuilder.create(), PartPose.offset(3.0F, 1.924F, 1.8682F));
		PartDefinition cube_r18 = bone25.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition bone26 = bone21.addOrReplaceChild("bone26", CubeListBuilder.create(), PartPose.offset(-3.0F, 1.924F, 1.8682F));
		PartDefinition cube_r19 = bone26.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1745F, 0.0F, 0.0F));
		PartDefinition bone27 = bone21.addOrReplaceChild("bone27", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, 0.3927F));
		PartDefinition cube_r20 = bone27.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));
		PartDefinition bone28 = bone21.addOrReplaceChild("bone28", CubeListBuilder.create(), PartPose.offsetAndRotation(6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, -0.3491F));
		PartDefinition cube_r21 = bone28.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));
		PartDefinition bone2 = Body.addOrReplaceChild("bone2",
				CubeListBuilder.create().texOffs(52, 43).addBox(-0.05F, -0.77F, -0.45F, 1.1F, 1.17F, 1.0F, new CubeDeformation(-0.425F)).texOffs(20, 16).addBox(-0.95F, -1.15F, -0.4F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.425F)),
				PartPose.offset(-0.5F, 2.9F, -2.1F));
		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(0, 32).mirror().addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)).mirror(false),
				PartPose.offset(-5.0F, 2.0F, 0.0F));
		PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(0, 32).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(5.0F, 2.0F, 0.0F));
		PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(16, 32).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)).mirror(false),
				PartPose.offset(-1.9F, 12.0F, 0.0F));
		PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(16, 32).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(1.9F, 12.0F, 0.0F));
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
