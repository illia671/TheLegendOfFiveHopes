// Made with Blockbench 5.0.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelphoanixguardian3<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "phoanixguardian3"), "main");
	private final ModelPart Head;
	private final ModelPart Body;
	private final ModelPart bone23;
	private final ModelPart bone24;
	private final ModelPart Body2;
	private final ModelPart bone28;
	private final ModelPart bone27;
	private final ModelPart bone26;
	private final ModelPart bone25;
	private final ModelPart Body3;
	private final ModelPart bone22;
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
	private final ModelPart bone11;
	private final ModelPart bone14;
	private final ModelPart bone15;
	private final ModelPart bone16;
	private final ModelPart bone17;
	private final ModelPart bone18;
	private final ModelPart bone19;
	private final ModelPart bone20;
	private final ModelPart bone21;
	private final ModelPart bone29;
	private final ModelPart bone30;
	private final ModelPart bone31;
	private final ModelPart bone32;
	private final ModelPart bone33;
	private final ModelPart bone34;
	private final ModelPart bone35;
	private final ModelPart bone36;
	private final ModelPart bone37;
	private final ModelPart bone38;
	private final ModelPart bone39;
	private final ModelPart bone40;
	private final ModelPart bone41;
	private final ModelPart bone42;
	private final ModelPart bone43;
	private final ModelPart bone44;
	private final ModelPart bone45;
	private final ModelPart bone46;
	private final ModelPart bone47;
	private final ModelPart bone48;
	private final ModelPart bone49;
	private final ModelPart RightArm;
	private final ModelPart bone12;
	private final ModelPart LeftArm;
	private final ModelPart RightLeg;
	private final ModelPart LeftLeg;

	public Modelphoanixguardian3(ModelPart root) {
		this.Head = root.getChild("Head");
		this.Body = root.getChild("Body");
		this.bone23 = this.Body.getChild("bone23");
		this.bone24 = this.Body.getChild("bone24");
		this.Body2 = this.Body.getChild("Body2");
		this.bone28 = this.Body2.getChild("bone28");
		this.bone27 = this.Body2.getChild("bone27");
		this.bone26 = this.Body2.getChild("bone26");
		this.bone25 = this.Body2.getChild("bone25");
		this.Body3 = this.Body.getChild("Body3");
		this.bone22 = this.Body.getChild("bone22");
		this.bone = this.bone22.getChild("bone");
		this.bone13 = this.bone.getChild("bone13");
		this.bone2 = this.bone.getChild("bone2");
		this.bone3 = this.bone.getChild("bone3");
		this.bone4 = this.bone.getChild("bone4");
		this.bone5 = this.bone4.getChild("bone5");
		this.bone6 = this.bone4.getChild("bone6");
		this.bone7 = this.bone.getChild("bone7");
		this.bone8 = this.bone7.getChild("bone8");
		this.bone9 = this.bone7.getChild("bone9");
		this.bone10 = this.bone22.getChild("bone10");
		this.bone11 = this.bone10.getChild("bone11");
		this.bone14 = this.bone10.getChild("bone14");
		this.bone15 = this.bone10.getChild("bone15");
		this.bone16 = this.bone10.getChild("bone16");
		this.bone17 = this.bone16.getChild("bone17");
		this.bone18 = this.bone16.getChild("bone18");
		this.bone19 = this.bone10.getChild("bone19");
		this.bone20 = this.bone19.getChild("bone20");
		this.bone21 = this.bone19.getChild("bone21");
		this.bone29 = this.bone22.getChild("bone29");
		this.bone30 = this.bone29.getChild("bone30");
		this.bone31 = this.bone30.getChild("bone31");
		this.bone32 = this.bone30.getChild("bone32");
		this.bone33 = this.bone30.getChild("bone33");
		this.bone34 = this.bone30.getChild("bone34");
		this.bone35 = this.bone34.getChild("bone35");
		this.bone36 = this.bone34.getChild("bone36");
		this.bone37 = this.bone30.getChild("bone37");
		this.bone38 = this.bone37.getChild("bone38");
		this.bone39 = this.bone37.getChild("bone39");
		this.bone40 = this.bone29.getChild("bone40");
		this.bone41 = this.bone40.getChild("bone41");
		this.bone42 = this.bone40.getChild("bone42");
		this.bone43 = this.bone40.getChild("bone43");
		this.bone44 = this.bone40.getChild("bone44");
		this.bone45 = this.bone44.getChild("bone45");
		this.bone46 = this.bone44.getChild("bone46");
		this.bone47 = this.bone40.getChild("bone47");
		this.bone48 = this.bone47.getChild("bone48");
		this.bone49 = this.bone47.getChild("bone49");
		this.RightArm = root.getChild("RightArm");
		this.bone12 = this.RightArm.getChild("bone12");
		this.LeftArm = root.getChild("LeftArm");
		this.RightLeg = root.getChild("RightLeg");
		this.LeftLeg = root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(
				-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 16).addBox(
				-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone23 = Body.addOrReplaceChild("bone23", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 7.0F, -3.0F, -0.3158F, -0.0092F, -2.4224F));

		PartDefinition cube_r1 = bone23.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(53, 109).addBox(-3.8623F, -5.6154F, -1.65F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1316F, 0.1744F, 0.0077F));

		PartDefinition bone24 = Body.addOrReplaceChild("bone24", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 8.0F, -3.0F, -0.3047F, 0.0847F, -2.1314F));

		PartDefinition Body2 = Body.addOrReplaceChild("Body2",
				CubeListBuilder.create().texOffs(46, 46)
						.addBox(-0.5F, 2.0F, -2.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F)).texOffs(46, 46)
						.addBox(-0.5F, 1.9F, -2.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.425F)).texOffs(52, 43)
						.addBox(-0.55F, 2.13F, -2.55F, 1.1F, 1.17F, 1.0F, new CubeDeformation(-0.425F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Body2.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(40, 40)
						.addBox(-1.4F, -1.9596F, -1.4309F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.7308F, -1.3758F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.1404F, -1.3941F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -2.3692F, -1.4492F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -2.7789F, -1.4676F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5125F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r3 = Body2.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.6125F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r4 = Body2.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.6125F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r5 = Body2.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2875F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r6 = Body2.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2875F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r7 = Body2.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.1125F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r8 = Body2.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.1125F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r9 = Body2.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(40, 40)
						.addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.5508F, -0.6308F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.5691F, -1.0404F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.6243F, -2.2692F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.6426F, -2.6789F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.6059F, -1.8596F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5125F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r10 = Body2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(40, 40)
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

		PartDefinition cube_r11 = Body2.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(40, 40)
						.addBox(-1.4F, -2.7789F, -1.4676F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -2.3692F, -1.4493F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.1404F, -1.3941F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.7308F, -1.3758F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.9596F, -1.4309F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.7875F, 0.05F, -0.65F, -1.5708F, 0.0F, -1.5708F));

		PartDefinition cube_r12 = Body2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(40, 40).mirror()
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

		PartDefinition cube_r13 = Body2.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.0625F, 0.85F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r14 = Body2.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.5625F, 0.2F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r15 = Body2.addOrReplaceChild("cube_r15",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5F, -1.4F, -1.45F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.8206F, -0.016F, -1.875F, -0.5672F, 0.0F, -0.6109F));

		PartDefinition cube_r16 = Body2.addOrReplaceChild("cube_r16",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.5F, -1.4F, -1.45F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.8206F, -0.016F, -1.875F, -0.5672F, 0.0F, 0.6109F));

		PartDefinition cube_r17 = Body2.addOrReplaceChild("cube_r17",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.5625F, 0.2F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r18 = Body2.addOrReplaceChild("cube_r18",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.3125F, 0.525F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r19 = Body2.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.3125F, 0.525F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r20 = Body2.addOrReplaceChild("cube_r20",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.5625F, 1.5F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r21 = Body2.addOrReplaceChild("cube_r21",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.5625F, 1.5F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r22 = Body2.addOrReplaceChild("cube_r22",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.8125F, 1.175F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r23 = Body2.addOrReplaceChild("cube_r23",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.8125F, 1.175F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r24 = Body2.addOrReplaceChild("cube_r24",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.3125F, 1.825F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r25 = Body2.addOrReplaceChild("cube_r25",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.3125F, 1.825F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r26 = Body2.addOrReplaceChild("cube_r26",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.0625F, 2.15F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r27 = Body2.addOrReplaceChild("cube_r27",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.0625F, 2.15F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r28 = Body2.addOrReplaceChild("cube_r28",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.0625F, 0.85F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r29 = Body2.addOrReplaceChild("cube_r29",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.0625F, 0.85F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r30 = Body2.addOrReplaceChild("cube_r30",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.0625F, 0.85F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r31 = Body2.addOrReplaceChild("cube_r31",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.5625F, 0.2F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r32 = Body2.addOrReplaceChild("cube_r32",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.5625F, 0.2F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r33 = Body2.addOrReplaceChild("cube_r33",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.3125F, 0.525F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r34 = Body2.addOrReplaceChild("cube_r34",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.3125F, 0.525F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r35 = Body2.addOrReplaceChild("cube_r35",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5625F, 1.5F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r36 = Body2.addOrReplaceChild("cube_r36",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5625F, 1.5F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r37 = Body2.addOrReplaceChild("cube_r37",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.8125F, 1.175F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r38 = Body2.addOrReplaceChild("cube_r38",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.8125F, 1.175F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r39 = Body2.addOrReplaceChild("cube_r39",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.3125F, 1.825F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r40 = Body2.addOrReplaceChild("cube_r40",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.3125F, 1.825F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r41 = Body2.addOrReplaceChild("cube_r41",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.0625F, 2.15F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r42 = Body2.addOrReplaceChild("cube_r42",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.0625F, 2.15F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition bone28 = Body2.addOrReplaceChild("bone28", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-0.5F, 1.7F, -2.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r43 = bone28.addOrReplaceChild("cube_r43",
				CubeListBuilder.create().texOffs(52, 43).addBox(-0.355F, -1.07F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(0.6F, 1.2F, -0.1F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r44 = bone28.addOrReplaceChild("cube_r44",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r45 = bone28.addOrReplaceChild("cube_r45",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r46 = bone28.addOrReplaceChild("cube_r46",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r47 = bone28.addOrReplaceChild("cube_r47",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition bone27 = Body2.addOrReplaceChild("bone27", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.5F, 1.7F, -2.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r48 = bone27.addOrReplaceChild("cube_r48",
				CubeListBuilder.create().texOffs(52, 43).addBox(-0.355F, -1.07F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(0.6F, 1.2F, -0.1F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r49 = bone27.addOrReplaceChild("cube_r49",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r50 = bone27.addOrReplaceChild("cube_r50",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r51 = bone27.addOrReplaceChild("cube_r51",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r52 = bone27.addOrReplaceChild("cube_r52",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition bone26 = Body2.addOrReplaceChild("bone26", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-0.8F, 1.35F, -2.08F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r53 = bone26.addOrReplaceChild("cube_r53",
				CubeListBuilder.create().texOffs(52, 43).addBox(0.43F, -1.19F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(-0.1F, 1.55F, -0.02F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r54 = bone26.addOrReplaceChild("cube_r54",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2375F, 0.15F, 0.105F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r55 = bone26.addOrReplaceChild("cube_r55",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2375F, 0.15F, 0.105F, 0.0F, 0.0F, -0.6109F));

		PartDefinition bone25 = Body2.addOrReplaceChild("bone25", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.8F, 1.35F, -2.08F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r56 = bone25.addOrReplaceChild("cube_r56",
				CubeListBuilder.create().texOffs(52, 43).addBox(0.02F, -0.9F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(0.3F, 0.55F, -0.02F, 0.0F, 0.0F, -2.5307F));

		PartDefinition cube_r57 = bone25.addOrReplaceChild("cube_r57",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(-0.2375F, 0.15F, 0.105F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r58 = bone25.addOrReplaceChild("cube_r58",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(-0.2375F, 0.15F, 0.105F, 0.0F, 0.0F, 0.6109F));

		PartDefinition Body3 = Body.addOrReplaceChild("Body3", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r59 = Body3.addOrReplaceChild("cube_r59",
				CubeListBuilder.create().texOffs(21, 116).mirror()
						.addBox(-0.475F, -0.525F, -4.223F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.51F)).mirror(false)
						.texOffs(36, 117).mirror()
						.addBox(-0.05F, -0.025F, -4.173F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)).mirror(false)
						.texOffs(36, 117).mirror()
						.addBox(-0.05F, -0.025F, 0.143F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)).mirror(false),
				PartPose.offsetAndRotation(-2.8451F, 4.4306F, 1.515F, 0.0F, 0.0F, 0.829F));

		PartDefinition cube_r60 = Body3.addOrReplaceChild("cube_r60",
				CubeListBuilder.create().texOffs(14, 103).mirror()
						.addBox(-1.475F, -1.1F, -3.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.3F)).mirror(false),
				PartPose.offsetAndRotation(-3.0548F, 5.2217F, 0.5F, 0.0F, 0.0F, 0.0436F));

		PartDefinition cube_r61 = Body3.addOrReplaceChild("cube_r61",
				CubeListBuilder.create().texOffs(21, 116).mirror()
						.addBox(-0.975F, -1.025F, -1.023F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.51F)).mirror(false),
				PartPose.offsetAndRotation(-2.876F, 5.137F, 1.685F, 3.1416F, 0.0F, -0.7418F));

		PartDefinition cube_r62 = Body3.addOrReplaceChild("cube_r62",
				CubeListBuilder.create().texOffs(36, 117).mirror()
						.addBox(-0.05F, -0.025F, 3.173F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)).mirror(false)
						.texOffs(36, 117).mirror()
						.addBox(-0.05F, -0.025F, -1.143F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)).mirror(false)
						.texOffs(21, 116).mirror()
						.addBox(-0.475F, -0.525F, -1.193F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.51F)).mirror(false),
				PartPose.offsetAndRotation(-2.8451F, 2.8806F, -1.515F, 0.0F, 0.0F, 0.829F));

		PartDefinition cube_r63 = Body3.addOrReplaceChild("cube_r63",
				CubeListBuilder.create().texOffs(21, 116).mirror()
						.addBox(-0.975F, -1.025F, -1.023F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.51F)).mirror(false),
				PartPose.offsetAndRotation(-2.876F, 3.5871F, 1.685F, 3.1416F, 0.0F, -0.7418F));

		PartDefinition cube_r64 = Body3.addOrReplaceChild("cube_r64",
				CubeListBuilder.create().texOffs(14, 103).mirror()
						.addBox(-1.475F, -1.1F, -3.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.3F)).mirror(false),
				PartPose.offsetAndRotation(-3.0548F, 3.6717F, 0.5F, 0.0F, 0.0F, 0.0436F));

		PartDefinition cube_r65 = Body3.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(36, 117)
				.addBox(-0.95F, -0.025F, 3.173F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)).texOffs(36, 117)
				.addBox(-0.95F, -0.025F, -1.143F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)).texOffs(21, 116)
				.addBox(-1.525F, -0.525F, -1.193F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.51F)),
				PartPose.offsetAndRotation(2.8451F, 4.4306F, -1.515F, 0.0F, 0.0F, -0.829F));

		PartDefinition cube_r66 = Body3.addOrReplaceChild("cube_r66",
				CubeListBuilder.create().texOffs(21, 116).addBox(-1.025F, -1.025F, -1.023F, 2.0F, 2.0F, 2.0F,
						new CubeDeformation(-0.51F)),
				PartPose.offsetAndRotation(2.876F, 5.137F, 1.685F, 3.1416F, 0.0F, 0.7418F));

		PartDefinition cube_r67 = Body3.addOrReplaceChild("cube_r67",
				CubeListBuilder.create().texOffs(24, 92).addBox(-2.525F, -1.0F, -2.0F, 5.0F, 2.0F, 4.0F,
						new CubeDeformation(-0.175F)),
				PartPose.offsetAndRotation(2.065F, 9.9353F, 0.5F, 3.1416F, 0.0F, -0.1745F));

		PartDefinition cube_r68 = Body3.addOrReplaceChild("cube_r68",
				CubeListBuilder.create().texOffs(24, 92).addBox(-1.0F, -1.0F, -2.0F, 5.0F, 2.0F, 4.0F,
						new CubeDeformation(-0.175F)),
				PartPose.offsetAndRotation(0.5878F, 10.1957F, -0.5F, 0.0F, 0.0F, -0.1745F));

		PartDefinition cube_r69 = Body3.addOrReplaceChild("cube_r69",
				CubeListBuilder.create().texOffs(15, 104).addBox(0.1238F, -0.8504F, -1.1085F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(-0.175F)),
				PartPose.offsetAndRotation(-2.1077F, 10.3504F, -1.3915F, 0.0F, 0.0F, -0.0873F));

		PartDefinition cube_r70 = Body3.addOrReplaceChild("cube_r70",
				CubeListBuilder.create().texOffs(15, 104).addBox(-1.3224F, -0.9381F, -1.1335F, 2.0F, 2.0F, 4.0F,
						new CubeDeformation(-0.175F)),
				PartPose.offsetAndRotation(-2.1077F, 10.3504F, -1.3915F, 0.0F, 0.0F, 0.1309F));

		PartDefinition cube_r71 = Body3.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(36, 117)
				.addBox(-1.1867F, -1.1634F, -1.3915F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)).texOffs(21, 116)
				.addBox(-1.8367F, -1.7634F, -1.3665F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.41F)),
				PartPose.offsetAndRotation(-2.1077F, 10.3504F, -1.3915F, 0.0F, 0.0F, -0.6545F));

		PartDefinition cube_r72 = Body3.addOrReplaceChild("cube_r72",
				CubeListBuilder.create().texOffs(14, 103).addBox(-0.525F, -1.1F, -3.0F, 2.0F, 2.0F, 5.0F,
						new CubeDeformation(-0.3F)),
				PartPose.offsetAndRotation(3.0548F, 5.2217F, 0.5F, 0.0F, 0.0F, -0.0436F));

		PartDefinition cube_r73 = Body3.addOrReplaceChild("cube_r73",
				CubeListBuilder.create().texOffs(21, 116).addBox(-1.025F, -1.025F, -1.023F, 2.0F, 2.0F, 2.0F,
						new CubeDeformation(-0.51F)),
				PartPose.offsetAndRotation(2.876F, 3.5871F, 1.685F, 3.1416F, 0.0F, 0.7418F));

		PartDefinition cube_r74 = Body3.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(36, 117)
				.addBox(-0.95F, -0.025F, 3.173F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)).texOffs(36, 117)
				.addBox(-0.95F, -0.025F, -1.143F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.36F)).texOffs(21, 116)
				.addBox(-1.525F, -0.525F, -1.193F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.51F)),
				PartPose.offsetAndRotation(2.8451F, 2.8806F, -1.515F, 0.0F, 0.0F, -0.829F));

		PartDefinition cube_r75 = Body3.addOrReplaceChild("cube_r75",
				CubeListBuilder.create().texOffs(14, 103).addBox(-0.525F, -1.1F, -3.0F, 2.0F, 2.0F, 5.0F,
						new CubeDeformation(-0.3F)),
				PartPose.offsetAndRotation(3.0548F, 3.6717F, 0.5F, 0.0F, 0.0F, -0.0436F));

		PartDefinition bone22 = Body.addOrReplaceChild("bone22", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -1.0F, 2.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition bone = bone22.addOrReplaceChild("bone", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 3.0F, 1.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition bone13 = bone.addOrReplaceChild("bone13", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.0F, 2.0F));

		PartDefinition cube_r76 = bone13
				.addOrReplaceChild("cube_r76",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r77 = bone2
				.addOrReplaceChild("cube_r77",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone3 = bone.addOrReplaceChild("bone3", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r78 = bone3
				.addOrReplaceChild("cube_r78",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone4 = bone.addOrReplaceChild("bone4", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r79 = bone4
				.addOrReplaceChild("cube_r79",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone5 = bone4.addOrReplaceChild("bone5", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r80 = bone5
				.addOrReplaceChild("cube_r80",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone6 = bone4.addOrReplaceChild("bone6", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r81 = bone6
				.addOrReplaceChild("cube_r81",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone7 = bone.addOrReplaceChild("bone7", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r82 = bone7
				.addOrReplaceChild("cube_r82",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone8 = bone7.addOrReplaceChild("bone8", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r83 = bone8
				.addOrReplaceChild("cube_r83",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone9 = bone7.addOrReplaceChild("bone9", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r84 = bone9
				.addOrReplaceChild("cube_r84",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone10 = bone22.addOrReplaceChild("bone10", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition bone11 = bone10.addOrReplaceChild("bone11", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.0F, 2.0F));

		PartDefinition cube_r85 = bone11
				.addOrReplaceChild("cube_r85",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone14 = bone10.addOrReplaceChild("bone14", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r86 = bone14
				.addOrReplaceChild("cube_r86",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone15 = bone10.addOrReplaceChild("bone15", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r87 = bone15
				.addOrReplaceChild("cube_r87",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone16 = bone10.addOrReplaceChild("bone16", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r88 = bone16
				.addOrReplaceChild("cube_r88",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone17 = bone16.addOrReplaceChild("bone17", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r89 = bone17
				.addOrReplaceChild("cube_r89",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone18 = bone16.addOrReplaceChild("bone18", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r90 = bone18
				.addOrReplaceChild("cube_r90",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone19 = bone10.addOrReplaceChild("bone19", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r91 = bone19
				.addOrReplaceChild("cube_r91",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone20 = bone19.addOrReplaceChild("bone20", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r92 = bone20
				.addOrReplaceChild("cube_r92",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone21 = bone19.addOrReplaceChild("bone21", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r93 = bone21
				.addOrReplaceChild("cube_r93",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone29 = bone22.addOrReplaceChild("bone29", CubeListBuilder.create(),
				PartPose.offset(0.0F, 4.5708F, 2.26F));

		PartDefinition bone30 = bone29.addOrReplaceChild("bone30", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 3.0F, 1.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition bone31 = bone30.addOrReplaceChild("bone31", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.0F, 2.0F));

		PartDefinition cube_r94 = bone31
				.addOrReplaceChild("cube_r94",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone32 = bone30.addOrReplaceChild("bone32", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r95 = bone32
				.addOrReplaceChild("cube_r95",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone33 = bone30.addOrReplaceChild("bone33", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r96 = bone33
				.addOrReplaceChild("cube_r96",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone34 = bone30.addOrReplaceChild("bone34", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r97 = bone34
				.addOrReplaceChild("cube_r97",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone35 = bone34.addOrReplaceChild("bone35", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r98 = bone35
				.addOrReplaceChild("cube_r98",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone36 = bone34.addOrReplaceChild("bone36", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r99 = bone36
				.addOrReplaceChild("cube_r99",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone37 = bone30.addOrReplaceChild("bone37", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r100 = bone37
				.addOrReplaceChild("cube_r100",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone38 = bone37.addOrReplaceChild("bone38", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r101 = bone38
				.addOrReplaceChild("cube_r101",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone39 = bone37.addOrReplaceChild("bone39", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r102 = bone39
				.addOrReplaceChild("cube_r102",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone40 = bone29.addOrReplaceChild("bone40", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition bone41 = bone40.addOrReplaceChild("bone41", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.0F, 2.0F));

		PartDefinition cube_r103 = bone41
				.addOrReplaceChild("cube_r103",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone42 = bone40.addOrReplaceChild("bone42", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r104 = bone42
				.addOrReplaceChild("cube_r104",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone43 = bone40.addOrReplaceChild("bone43", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r105 = bone43
				.addOrReplaceChild("cube_r105",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone44 = bone40.addOrReplaceChild("bone44", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r106 = bone44
				.addOrReplaceChild("cube_r106",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone45 = bone44.addOrReplaceChild("bone45", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r107 = bone45
				.addOrReplaceChild("cube_r107",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone46 = bone44.addOrReplaceChild("bone46", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r108 = bone46
				.addOrReplaceChild("cube_r108",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone47 = bone40.addOrReplaceChild("bone47", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r109 = bone47
				.addOrReplaceChild("cube_r109",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone48 = bone47.addOrReplaceChild("bone48", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r110 = bone48
				.addOrReplaceChild("cube_r110",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone49 = bone47.addOrReplaceChild("bone49", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r111 = bone49
				.addOrReplaceChild("cube_r111",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm",
				CubeListBuilder.create().texOffs(0, 32).mirror()
						.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.05F)).mirror(false),
				PartPose.offset(-5.0F, 2.0F, 0.0F));

		PartDefinition bone12 = RightArm.addOrReplaceChild("bone12", CubeListBuilder.create(),
				PartPose.offsetAndRotation(15.0F, -1.0F, 2.0F, -0.1309F, 0.0F, 0.0F));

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