// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelbase<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "base"), "main");
	private final ModelPart Head;
	private final ModelPart Head2;
	private final ModelPart Body;
	private final ModelPart Body2;
	private final ModelPart bone;
	private final ModelPart bone13;
	private final ModelPart bone2;
	private final ModelPart bone3;
	private final ModelPart bone4;
	private final ModelPart bone5;
	private final ModelPart bone6;
	private final ModelPart bone7;
	private final ModelPart bone8;
	private final ModelPart bone9;
	private final ModelPart bone10;
	private final ModelPart bone18;
	private final ModelPart bone16;
	private final ModelPart bone17;
	private final ModelPart bone15;
	private final ModelPart bone14;
	private final ModelPart bone11;
	private final ModelPart bone19;
	private final ModelPart RightArm;
	private final ModelPart bone12;
	private final ModelPart RightArm2;
	private final ModelPart LeftArm;
	private final ModelPart LeftArm2;
	private final ModelPart RightLeg;
	private final ModelPart LeftLeg;

	public Modelbase(ModelPart root) {
		this.Head = root.getChild("Head");
		this.Head2 = this.Head.getChild("Head2");
		this.Body = root.getChild("Body");
		this.Body2 = this.Body.getChild("Body2");
		this.bone = this.Body.getChild("bone");
		this.bone13 = this.bone.getChild("bone13");
		this.bone2 = this.bone.getChild("bone2");
		this.bone3 = this.bone.getChild("bone3");
		this.bone4 = this.bone.getChild("bone4");
		this.bone5 = this.bone4.getChild("bone5");
		this.bone6 = this.bone4.getChild("bone6");
		this.bone7 = this.bone.getChild("bone7");
		this.bone8 = this.bone7.getChild("bone8");
		this.bone9 = this.bone7.getChild("bone9");
		this.bone10 = this.bone.getChild("bone10");
		this.bone18 = this.bone10.getChild("bone18");
		this.bone16 = this.bone10.getChild("bone16");
		this.bone17 = this.bone10.getChild("bone17");
		this.bone15 = this.bone10.getChild("bone15");
		this.bone14 = this.bone10.getChild("bone14");
		this.bone11 = this.bone10.getChild("bone11");
		this.bone19 = this.bone10.getChild("bone19");
		this.RightArm = root.getChild("RightArm");
		this.bone12 = this.RightArm.getChild("bone12");
		this.RightArm2 = this.RightArm.getChild("RightArm2");
		this.LeftArm = root.getChild("LeftArm");
		this.LeftArm2 = this.LeftArm.getChild("LeftArm2");
		this.RightLeg = root.getChild("RightLeg");
		this.LeftLeg = root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(
				-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Head2 = Head.addOrReplaceChild("Head2",
				CubeListBuilder.create().texOffs(84, 13)
						.addBox(-4.5F, -5.0929F, 0.475F, 9.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(104, 22)
						.addBox(-4.0F, -7.0929F, 0.45F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(84, 22)
						.addBox(-0.5F, -9.2468F, -4.725F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.2F)).texOffs(84, 33)
						.addBox(-0.5F, -9.2218F, -4.325F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.2F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Head2.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(89, 95).addBox(0.0F, -2.0F, -1.6F, 2.0F, 7.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.95F, -6.776F, -0.1318F, 0.6873F, 1.5045F, -2.5519F));

		PartDefinition cube_r2 = Head2.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(102, 96).addBox(0.0F, -2.0F, -1.6F, 2.0F, 7.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.075F, -5.976F, 1.8682F, 1.4684F, 1.0465F, -1.7583F));

		PartDefinition Head_r1 = Head2.addOrReplaceChild("Head_r1",
				CubeListBuilder.create().texOffs(104, 35).addBox(-0.1376F, 0.1958F, 0.0518F, 0.0F, 7.0F, 3.0F,
						new CubeDeformation(0.0025F)),
				PartPose.offsetAndRotation(5.541F, -0.4648F, -3.5233F, -0.0122F, -0.3924F, 0.7886F));

		PartDefinition Head_r2 = Head2.addOrReplaceChild("Head_r2",
				CubeListBuilder.create().texOffs(72, 51).addBox(-0.001F, 0.0F, 0.0F, 0.0F, 7.0F, 1.0F,
						new CubeDeformation(0.0025F)),
				PartPose.offsetAndRotation(5.4603F, -0.2844F, -4.4998F, -0.0116F, -0.2179F, 0.7864F));

		PartDefinition Head_r3 = Head2.addOrReplaceChild("Head_r3",
				CubeListBuilder.create().texOffs(104, 28).addBox(-4.5F, -2.5F, -1.5F, 9.0F, 5.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.4019F, 1.974F, -1.1781F, 0.0F, 0.0F));

		PartDefinition Head_r4 = Head2.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(64, 0).mirror()
				.addBox(-1.0F, 0.0F, 0.0F, 1.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(64, 17)
				.mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 8.0F, 9.0F, new CubeDeformation(-0.05F)).mirror(false),
				PartPose.offsetAndRotation(4.1736F, -8.181F, -4.5F, 0.0F, 0.0F, -0.1614F));

		PartDefinition Head_r5 = Head2.addOrReplaceChild("Head_r5",
				CubeListBuilder.create().texOffs(84, 0).mirror()
						.addBox(-1.5F, -4.0F, -4.525F, 2.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(4.0654F, -7.6929F, 0.0F, 0.0F, 0.0F, -1.3526F));

		PartDefinition Head_r6 = Head2.addOrReplaceChild("Head_r6",
				CubeListBuilder.create().texOffs(84, 0).addBox(-0.5F, -4.0F, -4.525F, 2.0F, 4.0F, 9.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.0654F, -7.6929F, 0.0F, 0.0F, 0.0F, 1.3526F));

		PartDefinition Head_r7 = Head2.addOrReplaceChild("Head_r7",
				CubeListBuilder.create().texOffs(78, 40).addBox(0.1376F, 0.1958F, 0.0518F, 0.0F, 7.0F, 3.0F,
						new CubeDeformation(0.0025F)),
				PartPose.offsetAndRotation(-5.541F, -0.4648F, -3.5233F, -0.0122F, 0.3924F, -0.7886F));

		PartDefinition Head_r8 = Head2.addOrReplaceChild("Head_r8",
				CubeListBuilder.create().texOffs(82, 50).addBox(0.001F, 0.0F, 0.0F, 0.0F, 7.0F, 1.0F,
						new CubeDeformation(0.0025F)),
				PartPose.offsetAndRotation(-5.4603F, -0.2844F, -4.4998F, -0.0116F, 0.2179F, -0.7864F));

		PartDefinition Head_r9 = Head2.addOrReplaceChild("Head_r9",
				CubeListBuilder.create().texOffs(64, 17)
						.addBox(0.0F, 0.0F, 0.0F, 1.0F, 8.0F, 9.0F, new CubeDeformation(-0.05F)).texOffs(64, 0)
						.addBox(0.0F, 0.0F, 0.0F, 1.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.1736F, -8.181F, -4.5F, 0.0F, 0.0F, 0.1614F));

		PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 16).addBox(
				-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Body2 = Body.addOrReplaceChild("Body2", CubeListBuilder.create().texOffs(96, 45)
				.addBox(-4.85F, 7.375F, -0.475F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.775F)).texOffs(74, 50)
				.addBox(-4.6F, 8.375F, -2.65F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.475F)).texOffs(92, 50)
				.addBox(-4.7F, 7.375F, -1.7F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.575F)).texOffs(106, 45)
				.addBox(-4.775F, 7.375F, -1.55F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.675F)).texOffs(108, 50)
				.addBox(-4.7F, 3.475F, -1.7F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.575F)).texOffs(64, 46)
				.addBox(-4.775F, 3.475F, -1.55F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.675F)).texOffs(110, 0)
				.addBox(-4.85F, 3.475F, -0.475F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.775F)).texOffs(110, 5)
				.addBox(-4.85F, 5.425F, -0.475F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.775F)).texOffs(110, 10)
				.addBox(-4.775F, 5.425F, -1.55F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.675F)).texOffs(64, 51)
				.addBox(-4.7F, 5.425F, -1.7F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.575F)).texOffs(116, 43)
				.addBox(-4.6F, 5.725F, -2.65F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.475F)).texOffs(96, 45).mirror()
				.addBox(2.85F, 7.375F, -0.475F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.775F)).mirror(false)
				.texOffs(74, 50).mirror().addBox(2.6F, 8.375F, -2.65F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.475F))
				.mirror(false).texOffs(92, 50).mirror()
				.addBox(2.7F, 7.375F, -1.7F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.575F)).mirror(false)
				.texOffs(106, 45).mirror()
				.addBox(2.775F, 7.375F, -1.55F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.675F)).mirror(false)
				.texOffs(108, 50).mirror().addBox(2.7F, 3.475F, -1.7F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.575F))
				.mirror(false).texOffs(64, 46).mirror()
				.addBox(2.775F, 3.475F, -1.55F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.675F)).mirror(false)
				.texOffs(110, 0).mirror().addBox(2.85F, 3.475F, -0.475F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.775F))
				.mirror(false).texOffs(110, 5).mirror()
				.addBox(2.85F, 5.425F, -0.475F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.775F)).mirror(false)
				.texOffs(110, 10).mirror()
				.addBox(2.775F, 5.425F, -1.55F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.675F)).mirror(false)
				.texOffs(64, 51).mirror().addBox(2.7F, 5.425F, -1.7F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.575F))
				.mirror(false).texOffs(116, 43).mirror()
				.addBox(2.6F, 5.725F, -2.65F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.475F)).mirror(false),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Head_r10 = Body2.addOrReplaceChild("Head_r10", CubeListBuilder.create().texOffs(80, 34).mirror()
				.addBox(-1.0025F, -6.0025F, 0.0025F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0025F)).mirror(false),
				PartPose.offsetAndRotation(-0.0879F, 4.1107F, -2.1324F, -0.0113F, 0.0002F, 0.7839F));

		PartDefinition Head_r11 = Body2.addOrReplaceChild("Head_r11",
				CubeListBuilder.create().texOffs(80, 34).addBox(0.0025F, -6.0025F, 0.0025F, 1.0F, 6.0F, 0.0F,
						new CubeDeformation(0.0025F)),
				PartPose.offsetAndRotation(0.0879F, 4.1107F, -2.1324F, -0.0113F, -0.0002F, -0.7839F));

		PartDefinition Body_r1 = Body2.addOrReplaceChild("Body_r1",
				CubeListBuilder.create().texOffs(106, 0).addBox(-0.5F, -5.4963F, -0.3293F, 1.0F, 11.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1207F, 6.0F, -1.5738F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r3 = Body2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(102, 54).mirror()
				.addBox(-1.3949F, -0.9593F, -0.45F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false),
				PartPose.offsetAndRotation(2.515F, 6.5496F, -2.025F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r4 = Body2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(96, 54).mirror()
				.addBox(-0.6628F, -0.9259F, -0.55F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.375F)).mirror(false),
				PartPose.offsetAndRotation(2.515F, 6.5496F, -2.025F, 0.0F, 0.0F, 0.1309F));

		PartDefinition cube_r5 = Body2.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(120, 0).mirror()
						.addBox(-0.95F, -0.95F, -0.45F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false),
				PartPose.offsetAndRotation(2.1199F, 9.274F, -2.025F, 0.0F, 0.0F, 0.0873F));

		PartDefinition cube_r6 = Body2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(84, 53).mirror()
				.addBox(-0.6354F, -0.9315F, -0.525F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.375F)).mirror(false),
				PartPose.offsetAndRotation(2.4871F, 9.3266F, -2.05F, 0.0F, 0.0F, -0.0436F));

		PartDefinition cube_r7 = Body2.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(102, 54).addBox(-0.6051F, -0.9593F, -0.45F, 2.0F, 2.0F, 1.0F,
						new CubeDeformation(-0.25F)),
				PartPose.offsetAndRotation(-2.515F, 6.5496F, -2.025F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r8 = Body2.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(96, 54).addBox(-1.3372F, -0.9259F, -0.55F, 2.0F, 2.0F, 1.0F,
						new CubeDeformation(-0.375F)),
				PartPose.offsetAndRotation(-2.515F, 6.5496F, -2.025F, 0.0F, 0.0F, -0.1309F));

		PartDefinition cube_r9 = Body2.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(120, 0).addBox(-1.05F, -0.95F, -0.45F, 2.0F, 2.0F, 1.0F,
						new CubeDeformation(-0.25F)),
				PartPose.offsetAndRotation(-2.1199F, 9.274F, -2.025F, 0.0F, 0.0F, -0.0873F));

		PartDefinition cube_r10 = Body2.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(84, 53).addBox(-1.3646F, -0.9315F, -0.525F, 2.0F, 2.0F, 1.0F,
						new CubeDeformation(-0.375F)),
				PartPose.offsetAndRotation(-2.4871F, 9.3266F, -2.05F, 0.0F, 0.0F, 0.0436F));

		PartDefinition bone = Body.addOrReplaceChild("bone", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition bone13 = bone.addOrReplaceChild("bone13", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.0F, 2.0F));

		PartDefinition cube_r11 = bone13
				.addOrReplaceChild("cube_r11",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r12 = bone13
				.addOrReplaceChild("cube_r12",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r13 = bone2
				.addOrReplaceChild("cube_r13",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r14 = bone2
				.addOrReplaceChild("cube_r14",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone3 = bone.addOrReplaceChild("bone3", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r15 = bone3
				.addOrReplaceChild("cube_r15",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r16 = bone3
				.addOrReplaceChild("cube_r16",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone4 = bone.addOrReplaceChild("bone4", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r17 = bone4
				.addOrReplaceChild("cube_r17",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r18 = bone4
				.addOrReplaceChild("cube_r18",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone5 = bone4.addOrReplaceChild("bone5", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r19 = bone5
				.addOrReplaceChild("cube_r19",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r20 = bone5
				.addOrReplaceChild("cube_r20",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone6 = bone4.addOrReplaceChild("bone6", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r21 = bone6
				.addOrReplaceChild("cube_r21",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r22 = bone6
				.addOrReplaceChild("cube_r22",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone7 = bone.addOrReplaceChild("bone7", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r23 = bone7
				.addOrReplaceChild("cube_r23",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r24 = bone7
				.addOrReplaceChild("cube_r24",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone8 = bone7.addOrReplaceChild("bone8", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r25 = bone8
				.addOrReplaceChild("cube_r25",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r26 = bone8
				.addOrReplaceChild("cube_r26",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone9 = bone7.addOrReplaceChild("bone9", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r27 = bone9
				.addOrReplaceChild("cube_r27",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r28 = bone9
				.addOrReplaceChild("cube_r28",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone10 = bone.addOrReplaceChild("bone10", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 1.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition bone18 = bone10.addOrReplaceChild("bone18", CubeListBuilder.create(),
				PartPose.offset(-6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r29 = bone18.addOrReplaceChild("cube_r29",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r30 = bone18.addOrReplaceChild("cube_r30",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1705F, -0.0376F, 0.215F));

		PartDefinition bone16 = bone10.addOrReplaceChild("bone16", CubeListBuilder.create(),
				PartPose.offset(6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r31 = bone16.addOrReplaceChild("cube_r31",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition cube_r32 = bone16.addOrReplaceChild("cube_r32",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1705F, 0.0376F, -0.215F));

		PartDefinition bone17 = bone10.addOrReplaceChild("bone17", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.924F, 1.8682F));

		PartDefinition cube_r33 = bone17
				.addOrReplaceChild("cube_r33",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r34 = bone17
				.addOrReplaceChild("cube_r34",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone15 = bone10.addOrReplaceChild("bone15", CubeListBuilder.create(),
				PartPose.offset(3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r35 = bone15
				.addOrReplaceChild("cube_r35",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r36 = bone15.addOrReplaceChild("cube_r36",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition bone14 = bone10.addOrReplaceChild("bone14", CubeListBuilder.create(),
				PartPose.offset(-3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r37 = bone14
				.addOrReplaceChild("cube_r37",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r38 = bone14.addOrReplaceChild("cube_r38",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition bone11 = bone10.addOrReplaceChild("bone11", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r39 = bone11.addOrReplaceChild("cube_r39",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r40 = bone11
				.addOrReplaceChild("cube_r40",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone19 = bone10.addOrReplaceChild("bone19", CubeListBuilder.create(),
				PartPose.offsetAndRotation(6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r41 = bone19.addOrReplaceChild("cube_r41",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition cube_r42 = bone19
				.addOrReplaceChild("cube_r42",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm",
				CubeListBuilder.create().texOffs(0, 32).mirror()
						.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)).mirror(false),
				PartPose.offset(-5.0F, 2.0F, 0.0F));

		PartDefinition bone12 = RightArm.addOrReplaceChild("bone12", CubeListBuilder.create(),
				PartPose.offsetAndRotation(15.0F, -1.0F, 2.0F, -0.1309F, 0.0F, 0.0F));

		PartDefinition RightArm2 = RightArm.addOrReplaceChild("RightArm2",
				CubeListBuilder.create().texOffs(64, 40)
						.addBox(-1.175F, 7.0F, -2.125F, 3.0F, 2.0F, 4.0F, new CubeDeformation(-0.6F)).texOffs(110, 39)
						.addBox(-1.25F, 7.0F, 0.75F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.525F)).texOffs(84, 44)
						.addBox(-3.575F, 7.0F, 0.725F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.475F)).texOffs(84, 48)
						.addBox(-3.675F, 7.0F, -0.35F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.4F)).texOffs(110, 15)
						.addBox(-3.6F, 7.0F, -2.625F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.325F)).texOffs(108, 54)
						.addBox(-2.275F, 7.0F, -2.6F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.225F)).texOffs(64, 55)
						.addBox(-1.0F, 7.0F, -2.55F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.125F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(0, 32)
				.addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)),
				PartPose.offset(5.0F, 2.0F, 0.0F));

		PartDefinition LeftArm2 = LeftArm.addOrReplaceChild("LeftArm2", CubeListBuilder.create().texOffs(64, 40)
				.mirror().addBox(-1.825F, 7.0F, -2.125F, 3.0F, 2.0F, 4.0F, new CubeDeformation(-0.6F)).mirror(false)
				.texOffs(110, 39).mirror().addBox(-1.75F, 7.0F, 0.75F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.525F))
				.mirror(false).texOffs(84, 44).mirror()
				.addBox(-0.425F, 7.0F, 0.725F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.475F)).mirror(false)
				.texOffs(84, 48).mirror().addBox(2.675F, 7.0F, -0.35F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.4F))
				.mirror(false).texOffs(110, 15).mirror()
				.addBox(1.6F, 7.0F, -2.625F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.325F)).mirror(false)
				.texOffs(108, 54).mirror().addBox(0.275F, 7.0F, -2.6F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.225F))
				.mirror(false).texOffs(64, 55).mirror()
				.addBox(-1.0F, 7.0F, -2.55F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.125F)).mirror(false),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg",
				CubeListBuilder.create().texOffs(16, 32).mirror()
						.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)).mirror(false),
				PartPose.offset(-1.9F, 12.0F, 0.0F));

		PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(16, 32)
				.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)),
				PartPose.offset(1.9F, 12.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}