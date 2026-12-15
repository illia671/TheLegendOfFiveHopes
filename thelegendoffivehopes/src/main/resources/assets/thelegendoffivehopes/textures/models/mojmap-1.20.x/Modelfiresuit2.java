// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelfiresuit2<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "firesuit2"), "main");
	private final ModelPart Head;
	private final ModelPart Body;
	private final ModelPart bone29;
	private final ModelPart bone;
	private final ModelPart bone5;
	private final ModelPart bone7;
	private final ModelPart bone9;
	private final ModelPart bone10;
	private final ModelPart bone18;
	private final ModelPart bone16;
	private final ModelPart bone17;
	private final ModelPart bone15;
	private final ModelPart bone14;
	private final ModelPart bone11;
	private final ModelPart bone19;
	private final ModelPart bone8;
	private final ModelPart bone12;
	private final ModelPart bone13;
	private final ModelPart bone20;
	private final ModelPart bone21;
	private final ModelPart bone22;
	private final ModelPart bone23;
	private final ModelPart bone24;
	private final ModelPart bone25;
	private final ModelPart bone26;
	private final ModelPart bone27;
	private final ModelPart bone28;
	private final ModelPart Body2;
	private final ModelPart bone6;
	private final ModelPart bone2;
	private final ModelPart bone3;
	private final ModelPart bone4;
	private final ModelPart RightArm;
	private final ModelPart LeftArm;
	private final ModelPart RightLeg;
	private final ModelPart LeftLeg;

	public Modelfiresuit2(ModelPart root) {
		this.Head = root.getChild("Head");
		this.Body = root.getChild("Body");
		this.bone29 = this.Body.getChild("bone29");
		this.bone = this.bone29.getChild("bone");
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
		this.bone8 = this.bone29.getChild("bone8");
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
		this.Body2 = this.Body.getChild("Body2");
		this.bone6 = this.Body2.getChild("bone6");
		this.bone2 = this.Body2.getChild("bone2");
		this.bone3 = this.Body2.getChild("bone3");
		this.bone4 = this.Body2.getChild("bone4");
		this.RightArm = root.getChild("RightArm");
		this.LeftArm = root.getChild("LeftArm");
		this.RightLeg = root.getChild("RightLeg");
		this.LeftLeg = root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Head = partdefinition.addOrReplaceChild("Head",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.05F)).texOffs(71, 31)
						.addBox(0.75F, -3.75F, -4.1F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(71, 31)
						.addBox(-2.25F, -3.75F, -4.1F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Body = partdefinition.addOrReplaceChild("Body",
				CubeListBuilder.create().texOffs(0, 16)
						.addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)).texOffs(44, 71)
						.addBox(0.5F, 9.0F, -2.51F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Body.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(2, 2).mirror()
						.addBox(-2.9962F, -3.0F, 2.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-1.0F, 4.0F, -4.0F, 0.0F, -0.3054F, 0.0F));

		PartDefinition cube_r2 = Body
				.addOrReplaceChild("cube_r2",
						CubeListBuilder.create().texOffs(2, 2).addBox(1.0F, -3.0F, 0.0F, 3.0F, 5.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(1.0F, 4.0F, -2.0F, 0.0F, 0.1309F, 0.0F));

		PartDefinition cube_r3 = Body.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(70, 7).addBox(-4.5F, -1.0F, -2.5F, 9.0F, 2.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition bone29 = Body.addOrReplaceChild("bone29", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition bone = bone29.addOrReplaceChild("bone", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.1422F, 0.2F, 0.9822F));

		PartDefinition bone5 = bone.addOrReplaceChild("bone5", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0472F));

		PartDefinition cube_r4 = bone5
				.addOrReplaceChild("cube_r4",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r5 = bone5
				.addOrReplaceChild("cube_r5",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone7 = bone.addOrReplaceChild("bone7", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition bone9 = bone7.addOrReplaceChild("bone9", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r6 = bone9
				.addOrReplaceChild("cube_r6",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r7 = bone9
				.addOrReplaceChild("cube_r7",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone10 = bone.addOrReplaceChild("bone10", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -1.0F, 2.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition bone18 = bone10.addOrReplaceChild("bone18", CubeListBuilder.create(),
				PartPose.offset(-6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r8 = bone18.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition bone16 = bone10.addOrReplaceChild("bone16", CubeListBuilder.create(),
				PartPose.offset(6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r9 = bone16.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition bone17 = bone10.addOrReplaceChild("bone17", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.924F, 1.8682F));

		PartDefinition cube_r10 = bone17
				.addOrReplaceChild("cube_r10",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone15 = bone10.addOrReplaceChild("bone15", CubeListBuilder.create(),
				PartPose.offset(3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r11 = bone15
				.addOrReplaceChild("cube_r11",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone14 = bone10.addOrReplaceChild("bone14", CubeListBuilder.create(),
				PartPose.offset(-3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r12 = bone14
				.addOrReplaceChild("cube_r12",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone11 = bone10.addOrReplaceChild("bone11", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r13 = bone11.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition bone19 = bone10.addOrReplaceChild("bone19", CubeListBuilder.create(),
				PartPose.offsetAndRotation(6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r14 = bone19.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition bone8 = bone29.addOrReplaceChild("bone8", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0325F, -0.114F, -1.0249F));

		PartDefinition bone12 = bone8.addOrReplaceChild("bone12", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0472F));

		PartDefinition cube_r15 = bone12
				.addOrReplaceChild("cube_r15",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r16 = bone12
				.addOrReplaceChild("cube_r16",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone13 = bone8.addOrReplaceChild("bone13", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition bone20 = bone13.addOrReplaceChild("bone20", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r17 = bone20
				.addOrReplaceChild("cube_r17",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r18 = bone20
				.addOrReplaceChild("cube_r18",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone21 = bone8.addOrReplaceChild("bone21", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -1.0F, 2.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition bone22 = bone21.addOrReplaceChild("bone22", CubeListBuilder.create(),
				PartPose.offset(-6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r19 = bone22.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition bone23 = bone21.addOrReplaceChild("bone23", CubeListBuilder.create(),
				PartPose.offset(6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r20 = bone23.addOrReplaceChild("cube_r20",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition bone24 = bone21.addOrReplaceChild("bone24", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.924F, 1.8682F));

		PartDefinition cube_r21 = bone24
				.addOrReplaceChild("cube_r21",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone25 = bone21.addOrReplaceChild("bone25", CubeListBuilder.create(),
				PartPose.offset(3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r22 = bone25
				.addOrReplaceChild("cube_r22",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone26 = bone21.addOrReplaceChild("bone26", CubeListBuilder.create(),
				PartPose.offset(-3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r23 = bone26
				.addOrReplaceChild("cube_r23",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone27 = bone21.addOrReplaceChild("bone27", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r24 = bone27.addOrReplaceChild("cube_r24",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition bone28 = bone21.addOrReplaceChild("bone28", CubeListBuilder.create(),
				PartPose.offsetAndRotation(6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r25 = bone28.addOrReplaceChild("cube_r25",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition Body2 = Body.addOrReplaceChild("Body2",
				CubeListBuilder.create().texOffs(46, 46)
						.addBox(-0.5F, 2.0F, -2.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F)).texOffs(46, 46)
						.addBox(-0.5F, 1.9F, -2.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.425F)).texOffs(52, 43)
						.addBox(-0.55F, 2.13F, -2.55F, 1.1F, 1.17F, 1.0F, new CubeDeformation(-0.425F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r26 = Body2.addOrReplaceChild("cube_r26",
				CubeListBuilder.create().texOffs(40, 40)
						.addBox(-1.4F, -1.9596F, -1.4309F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.7308F, -1.3758F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.1404F, -1.3941F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -2.3692F, -1.4492F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -2.7789F, -1.4676F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5125F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r27 = Body2.addOrReplaceChild("cube_r27",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.6125F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r28 = Body2.addOrReplaceChild("cube_r28",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.6125F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r29 = Body2.addOrReplaceChild("cube_r29",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2875F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r30 = Body2.addOrReplaceChild("cube_r30",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2875F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r31 = Body2.addOrReplaceChild("cube_r31",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.1125F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r32 = Body2.addOrReplaceChild("cube_r32",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.1125F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r33 = Body2.addOrReplaceChild("cube_r33",
				CubeListBuilder.create().texOffs(40, 40)
						.addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.5508F, -0.6308F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.5691F, -1.0404F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.6243F, -2.2692F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.6426F, -2.6789F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.6059F, -1.8596F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5125F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r34 = Body2.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(40, 40)
				.addBox(-1.6059F, -1.8596F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
				.addBox(-1.6426F, -2.6789F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
				.addBox(-1.6242F, -2.2692F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
				.addBox(-1.5691F, -1.0404F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
				.addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
				.addBox(-1.5507F, -0.6308F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
				.addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
				.mirror().addBox(2.1809F, -1.8596F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false)
				.texOffs(40, 40).mirror().addBox(2.2176F, -2.6789F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F))
				.mirror(false).texOffs(40, 40).mirror()
				.addBox(2.1993F, -2.2692F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false)
				.texOffs(40, 40).mirror().addBox(2.1441F, -1.0404F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F))
				.mirror(false).texOffs(40, 40).mirror()
				.addBox(2.1625F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false)
				.texOffs(40, 40).mirror().addBox(2.1258F, -0.6308F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F))
				.mirror(false).texOffs(40, 40).mirror()
				.addBox(2.1074F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(-1.7875F, 0.05F, -0.65F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r35 = Body2.addOrReplaceChild("cube_r35",
				CubeListBuilder.create().texOffs(40, 40)
						.addBox(-1.4F, -2.7789F, -1.4676F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -2.3692F, -1.4493F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.1404F, -1.3941F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.7308F, -1.3758F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.9596F, -1.4309F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.7875F, 0.05F, -0.65F, -1.5708F, 0.0F, -1.5708F));

		PartDefinition cube_r36 = Body2.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(40, 40).mirror()
				.addBox(-1.6F, -2.7789F, -1.4676F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false)
				.texOffs(40, 40).mirror()
				.addBox(-1.6F, -2.3692F, -1.4493F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false)
				.texOffs(40, 40).mirror()
				.addBox(-1.6F, -1.1404F, -1.3941F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false)
				.texOffs(40, 40).mirror().addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F))
				.mirror(false).texOffs(40, 40).mirror()
				.addBox(-1.6F, -0.7308F, -1.3758F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false)
				.texOffs(40, 40).mirror()
				.addBox(-1.6F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false)
				.texOffs(40, 40).mirror()
				.addBox(-1.6F, -1.9596F, -1.4309F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.7875F, 0.05F, -0.65F, -1.5708F, 0.0F, 1.5708F));

		PartDefinition cube_r37 = Body2.addOrReplaceChild("cube_r37",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.0625F, 0.85F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r38 = Body2.addOrReplaceChild("cube_r38",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.5625F, 0.2F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r39 = Body2.addOrReplaceChild("cube_r39",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5F, -1.4F, -1.45F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.8206F, -0.016F, -1.875F, -0.5672F, 0.0F, -0.6109F));

		PartDefinition cube_r40 = Body2.addOrReplaceChild("cube_r40",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.5F, -1.4F, -1.45F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.8206F, -0.016F, -1.875F, -0.5672F, 0.0F, 0.6109F));

		PartDefinition cube_r41 = Body2.addOrReplaceChild("cube_r41",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.5625F, 0.2F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r42 = Body2.addOrReplaceChild("cube_r42",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.3125F, 0.525F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r43 = Body2.addOrReplaceChild("cube_r43",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.3125F, 0.525F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r44 = Body2.addOrReplaceChild("cube_r44",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.5625F, 1.5F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r45 = Body2.addOrReplaceChild("cube_r45",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.5625F, 1.5F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r46 = Body2.addOrReplaceChild("cube_r46",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.8125F, 1.175F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r47 = Body2.addOrReplaceChild("cube_r47",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.8125F, 1.175F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r48 = Body2.addOrReplaceChild("cube_r48",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.3125F, 1.825F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r49 = Body2.addOrReplaceChild("cube_r49",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.3125F, 1.825F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r50 = Body2.addOrReplaceChild("cube_r50",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.0625F, 2.15F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r51 = Body2.addOrReplaceChild("cube_r51",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.0625F, 2.15F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r52 = Body2.addOrReplaceChild("cube_r52",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.0625F, 0.85F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r53 = Body2.addOrReplaceChild("cube_r53",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.0625F, 0.85F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r54 = Body2.addOrReplaceChild("cube_r54",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.0625F, 0.85F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r55 = Body2.addOrReplaceChild("cube_r55",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.5625F, 0.2F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r56 = Body2.addOrReplaceChild("cube_r56",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.5625F, 0.2F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r57 = Body2.addOrReplaceChild("cube_r57",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.3125F, 0.525F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r58 = Body2.addOrReplaceChild("cube_r58",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.3125F, 0.525F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r59 = Body2.addOrReplaceChild("cube_r59",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5625F, 1.5F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r60 = Body2.addOrReplaceChild("cube_r60",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5625F, 1.5F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r61 = Body2.addOrReplaceChild("cube_r61",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.8125F, 1.175F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r62 = Body2.addOrReplaceChild("cube_r62",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.8125F, 1.175F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r63 = Body2.addOrReplaceChild("cube_r63",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.3125F, 1.825F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r64 = Body2.addOrReplaceChild("cube_r64",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.3125F, 1.825F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r65 = Body2.addOrReplaceChild("cube_r65",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.0625F, 2.15F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r66 = Body2.addOrReplaceChild("cube_r66",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.0625F, 2.15F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition bone6 = Body2.addOrReplaceChild("bone6", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-0.5F, 1.7F, -2.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r67 = bone6.addOrReplaceChild("cube_r67",
				CubeListBuilder.create().texOffs(52, 43).addBox(-0.355F, -1.07F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(0.6F, 1.2F, -0.1F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r68 = bone6.addOrReplaceChild("cube_r68",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r69 = bone6.addOrReplaceChild("cube_r69",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r70 = bone6.addOrReplaceChild("cube_r70",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r71 = bone6.addOrReplaceChild("cube_r71",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition bone2 = Body2.addOrReplaceChild("bone2", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.5F, 1.7F, -2.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r72 = bone2.addOrReplaceChild("cube_r72",
				CubeListBuilder.create().texOffs(52, 43).addBox(-0.355F, -1.07F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(0.6F, 1.2F, -0.1F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r73 = bone2.addOrReplaceChild("cube_r73",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r74 = bone2.addOrReplaceChild("cube_r74",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r75 = bone2.addOrReplaceChild("cube_r75",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r76 = bone2.addOrReplaceChild("cube_r76",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition bone3 = Body2.addOrReplaceChild("bone3", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-0.8F, 1.35F, -2.08F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r77 = bone3.addOrReplaceChild("cube_r77",
				CubeListBuilder.create().texOffs(52, 43).addBox(0.43F, -1.19F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(-0.1F, 1.55F, -0.02F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r78 = bone3.addOrReplaceChild("cube_r78",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2375F, 0.15F, 0.105F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r79 = bone3.addOrReplaceChild("cube_r79",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2375F, 0.15F, 0.105F, 0.0F, 0.0F, -0.6109F));

		PartDefinition bone4 = Body2.addOrReplaceChild("bone4", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.8F, 1.35F, -2.08F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r80 = bone4.addOrReplaceChild("cube_r80",
				CubeListBuilder.create().texOffs(52, 43).addBox(0.02F, -0.9F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(0.3F, 0.55F, -0.02F, 0.0F, 0.0F, -2.5307F));

		PartDefinition cube_r81 = bone4.addOrReplaceChild("cube_r81",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(-0.2375F, 0.15F, 0.105F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r82 = bone4.addOrReplaceChild("cube_r82",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(-0.2375F, 0.15F, 0.105F, 0.0F, 0.0F, 0.6109F));

		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm",
				CubeListBuilder.create().texOffs(0, 32).mirror()
						.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)).mirror(false),
				PartPose.offset(-5.0F, 2.0F, 0.0F));

		PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(0, 32)
				.addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)),
				PartPose.offset(5.0F, 2.0F, 0.0F));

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