// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelfiresuit1<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "firesuit1"), "main");
	private final ModelPart Head;
	private final ModelPart Body;
	private final ModelPart Body2;
	private final ModelPart bone23;
	private final ModelPart bone22;
	private final ModelPart bone21;
	private final ModelPart bone20;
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
	private final ModelPart bone24;
	private final ModelPart bone25;
	private final ModelPart bone26;
	private final ModelPart bone27;
	private final ModelPart bone28;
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
	private final ModelPart bone50;
	private final ModelPart bone51;
	private final ModelPart bone52;
	private final ModelPart bone53;
	private final ModelPart bone54;
	private final ModelPart bone55;
	private final ModelPart bone56;
	private final ModelPart bone57;
	private final ModelPart bone58;
	private final ModelPart bone59;
	private final ModelPart bone60;
	private final ModelPart bone61;
	private final ModelPart bone62;
	private final ModelPart bone63;
	private final ModelPart bone64;
	private final ModelPart bone65;
	private final ModelPart bone66;
	private final ModelPart bone67;
	private final ModelPart bone68;
	private final ModelPart bone69;
	private final ModelPart bone70;
	private final ModelPart bone71;
	private final ModelPart bone72;
	private final ModelPart bone73;
	private final ModelPart bone74;
	private final ModelPart bone75;
	private final ModelPart bone76;
	private final ModelPart bone77;
	private final ModelPart RightArm;
	private final ModelPart bone12;
	private final ModelPart LeftArm;
	private final ModelPart RightLeg;
	private final ModelPart LeftLeg;

	public Modelfiresuit1(ModelPart root) {
		this.Head = root.getChild("Head");
		this.Body = root.getChild("Body");
		this.Body2 = this.Body.getChild("Body2");
		this.bone23 = this.Body2.getChild("bone23");
		this.bone22 = this.Body2.getChild("bone22");
		this.bone21 = this.Body2.getChild("bone21");
		this.bone20 = this.Body2.getChild("bone20");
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
		this.bone24 = this.Body.getChild("bone24");
		this.bone25 = this.bone24.getChild("bone25");
		this.bone26 = this.bone24.getChild("bone26");
		this.bone27 = this.bone24.getChild("bone27");
		this.bone28 = this.bone24.getChild("bone28");
		this.bone29 = this.bone28.getChild("bone29");
		this.bone30 = this.bone28.getChild("bone30");
		this.bone31 = this.bone24.getChild("bone31");
		this.bone32 = this.bone31.getChild("bone32");
		this.bone33 = this.bone31.getChild("bone33");
		this.bone34 = this.bone24.getChild("bone34");
		this.bone35 = this.bone34.getChild("bone35");
		this.bone36 = this.bone34.getChild("bone36");
		this.bone37 = this.bone34.getChild("bone37");
		this.bone38 = this.bone34.getChild("bone38");
		this.bone39 = this.bone34.getChild("bone39");
		this.bone40 = this.bone34.getChild("bone40");
		this.bone41 = this.bone34.getChild("bone41");
		this.bone42 = this.Body.getChild("bone42");
		this.bone43 = this.bone42.getChild("bone43");
		this.bone44 = this.bone42.getChild("bone44");
		this.bone45 = this.bone42.getChild("bone45");
		this.bone46 = this.bone42.getChild("bone46");
		this.bone47 = this.bone46.getChild("bone47");
		this.bone48 = this.bone46.getChild("bone48");
		this.bone49 = this.bone42.getChild("bone49");
		this.bone50 = this.bone49.getChild("bone50");
		this.bone51 = this.bone49.getChild("bone51");
		this.bone52 = this.bone42.getChild("bone52");
		this.bone53 = this.bone52.getChild("bone53");
		this.bone54 = this.bone52.getChild("bone54");
		this.bone55 = this.bone52.getChild("bone55");
		this.bone56 = this.bone52.getChild("bone56");
		this.bone57 = this.bone52.getChild("bone57");
		this.bone58 = this.bone52.getChild("bone58");
		this.bone59 = this.bone52.getChild("bone59");
		this.bone60 = this.Body.getChild("bone60");
		this.bone61 = this.bone60.getChild("bone61");
		this.bone62 = this.bone60.getChild("bone62");
		this.bone63 = this.bone60.getChild("bone63");
		this.bone64 = this.bone60.getChild("bone64");
		this.bone65 = this.bone64.getChild("bone65");
		this.bone66 = this.bone64.getChild("bone66");
		this.bone67 = this.bone60.getChild("bone67");
		this.bone68 = this.bone67.getChild("bone68");
		this.bone69 = this.bone67.getChild("bone69");
		this.bone70 = this.bone60.getChild("bone70");
		this.bone71 = this.bone70.getChild("bone71");
		this.bone72 = this.bone70.getChild("bone72");
		this.bone73 = this.bone70.getChild("bone73");
		this.bone74 = this.bone70.getChild("bone74");
		this.bone75 = this.bone70.getChild("bone75");
		this.bone76 = this.bone70.getChild("bone76");
		this.bone77 = this.bone70.getChild("bone77");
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

		PartDefinition Body2 = Body.addOrReplaceChild("Body2",
				CubeListBuilder.create().texOffs(46, 46)
						.addBox(-0.5F, 2.0F, -2.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F)).texOffs(46, 46)
						.addBox(-0.5F, 1.9F, -2.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.425F)).texOffs(52, 43)
						.addBox(-0.55F, 2.13F, -2.55F, 1.1F, 1.17F, 1.0F, new CubeDeformation(-0.425F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Body2.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(40, 40)
						.addBox(-1.4F, -1.9596F, -1.4309F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.7308F, -1.3758F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.1404F, -1.3941F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -2.3692F, -1.4492F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -2.7789F, -1.4676F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5125F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r2 = Body2.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.6125F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r3 = Body2.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.6125F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r4 = Body2.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2875F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r5 = Body2.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2875F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r6 = Body2.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.1125F, 0.05F, 0.95F, 0.0F, 0.0F, -1.5708F));

		PartDefinition cube_r7 = Body2.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.1125F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r8 = Body2.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(40, 40)
						.addBox(-1.5324F, -0.2211F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.5508F, -0.6308F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.5691F, -1.0404F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.6243F, -2.2692F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.6426F, -2.6789F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.6059F, -1.8596F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5125F, 0.05F, 0.95F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition cube_r9 = Body2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(40, 40)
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

		PartDefinition cube_r10 = Body2.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(40, 40)
						.addBox(-1.4F, -2.7789F, -1.4676F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -2.3692F, -1.4493F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.1404F, -1.3941F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.7308F, -1.3758F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -0.3211F, -1.3574F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).texOffs(40, 40)
						.addBox(-1.4F, -1.9596F, -1.4309F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.7875F, 0.05F, -0.65F, -1.5708F, 0.0F, -1.5708F));

		PartDefinition cube_r11 = Body2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(40, 40).mirror()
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

		PartDefinition cube_r12 = Body2.addOrReplaceChild("cube_r12",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.0625F, 0.85F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r13 = Body2.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.5625F, 0.2F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r14 = Body2.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5F, -1.4F, -1.45F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.8206F, -0.016F, -1.875F, -0.5672F, 0.0F, -0.6109F));

		PartDefinition cube_r15 = Body2.addOrReplaceChild("cube_r15",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.5F, -1.4F, -1.45F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.8206F, -0.016F, -1.875F, -0.5672F, 0.0F, 0.6109F));

		PartDefinition cube_r16 = Body2.addOrReplaceChild("cube_r16",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.5625F, 0.2F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r17 = Body2.addOrReplaceChild("cube_r17",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.3125F, 0.525F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r18 = Body2.addOrReplaceChild("cube_r18",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.3125F, 0.525F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r19 = Body2.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.5625F, 1.5F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r20 = Body2.addOrReplaceChild("cube_r20",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.5625F, 1.5F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r21 = Body2.addOrReplaceChild("cube_r21",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.8125F, 1.175F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r22 = Body2.addOrReplaceChild("cube_r22",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.8125F, 1.175F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r23 = Body2.addOrReplaceChild("cube_r23",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.3125F, 1.825F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r24 = Body2.addOrReplaceChild("cube_r24",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.3125F, 1.825F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r25 = Body2.addOrReplaceChild("cube_r25",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.0625F, 2.15F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r26 = Body2.addOrReplaceChild("cube_r26",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(0.0625F, 2.15F, -1.975F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r27 = Body2.addOrReplaceChild("cube_r27",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(1.0625F, 0.85F, -1.975F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r28 = Body2.addOrReplaceChild("cube_r28",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.0625F, 0.85F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r29 = Body2.addOrReplaceChild("cube_r29",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.0625F, 0.85F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r30 = Body2.addOrReplaceChild("cube_r30",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.5625F, 0.2F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r31 = Body2.addOrReplaceChild("cube_r31",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.5625F, 0.2F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r32 = Body2.addOrReplaceChild("cube_r32",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.3125F, 0.525F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r33 = Body2.addOrReplaceChild("cube_r33",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-1.3125F, 0.525F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r34 = Body2.addOrReplaceChild("cube_r34",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5625F, 1.5F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r35 = Body2.addOrReplaceChild("cube_r35",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.5625F, 1.5F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r36 = Body2.addOrReplaceChild("cube_r36",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.8125F, 1.175F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r37 = Body2.addOrReplaceChild("cube_r37",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.8125F, 1.175F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r38 = Body2.addOrReplaceChild("cube_r38",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.3125F, 1.825F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r39 = Body2.addOrReplaceChild("cube_r39",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.3125F, 1.825F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r40 = Body2.addOrReplaceChild("cube_r40",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.0625F, 2.15F, -1.975F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r41 = Body2.addOrReplaceChild("cube_r41",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(-0.0625F, 2.15F, -1.975F, 0.0F, 0.0F, -0.6109F));

		PartDefinition bone23 = Body2.addOrReplaceChild("bone23", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-0.5F, 1.7F, -2.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r42 = bone23.addOrReplaceChild("cube_r42",
				CubeListBuilder.create().texOffs(52, 43).addBox(-0.355F, -1.07F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(0.6F, 1.2F, -0.1F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r43 = bone23.addOrReplaceChild("cube_r43",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r44 = bone23.addOrReplaceChild("cube_r44",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r45 = bone23.addOrReplaceChild("cube_r45",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r46 = bone23.addOrReplaceChild("cube_r46",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition bone22 = Body2.addOrReplaceChild("bone22", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.5F, 1.7F, -2.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r47 = bone22.addOrReplaceChild("cube_r47",
				CubeListBuilder.create().texOffs(52, 43).addBox(-0.355F, -1.07F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(0.6F, 1.2F, -0.1F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r48 = bone22.addOrReplaceChild("cube_r48",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r49 = bone22.addOrReplaceChild("cube_r49",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r50 = bone22.addOrReplaceChild("cube_r50",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.1875F, 0.125F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r51 = bone22.addOrReplaceChild("cube_r51",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.4375F, 0.45F, 0.025F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition bone21 = Body2.addOrReplaceChild("bone21", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-0.8F, 1.35F, -2.08F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r52 = bone21.addOrReplaceChild("cube_r52",
				CubeListBuilder.create().texOffs(52, 43).addBox(0.43F, -1.19F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(-0.1F, 1.55F, -0.02F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r53 = bone21.addOrReplaceChild("cube_r53",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.4F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2375F, 0.15F, 0.105F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition cube_r54 = bone21.addOrReplaceChild("cube_r54",
				CubeListBuilder.create().texOffs(40, 40).addBox(-1.5875F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F,
						new CubeDeformation(-1.3F)),
				PartPose.offsetAndRotation(0.2375F, 0.15F, 0.105F, 0.0F, 0.0F, -0.6109F));

		PartDefinition bone20 = Body2.addOrReplaceChild("bone20", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.8F, 1.35F, -2.08F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r55 = bone20.addOrReplaceChild("cube_r55",
				CubeListBuilder.create().texOffs(52, 43).addBox(0.02F, -0.9F, -0.45F, 1.1F, 1.17F, 1.0F,
						new CubeDeformation(-0.425F)),
				PartPose.offsetAndRotation(0.3F, 0.55F, -0.02F, 0.0F, 0.0F, -2.5307F));

		PartDefinition cube_r56 = bone20.addOrReplaceChild("cube_r56",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.6F, -1.55F, -1.4125F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(-0.2375F, 0.15F, 0.105F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition cube_r57 = bone20.addOrReplaceChild("cube_r57",
				CubeListBuilder.create().texOffs(40, 40).mirror()
						.addBox(-1.4125F, -1.45F, -1.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-1.3F)).mirror(false),
				PartPose.offsetAndRotation(-0.2375F, 0.15F, 0.105F, 0.0F, 0.0F, 0.6109F));

		PartDefinition bone = Body.addOrReplaceChild("bone", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, 0.9599F, 0.0F, 0.0F));

		PartDefinition bone13 = bone.addOrReplaceChild("bone13", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.0F, 2.0F));

		PartDefinition cube_r58 = bone13
				.addOrReplaceChild("cube_r58",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r59 = bone13
				.addOrReplaceChild("cube_r59",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r60 = bone2
				.addOrReplaceChild("cube_r60",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r61 = bone2
				.addOrReplaceChild("cube_r61",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone3 = bone.addOrReplaceChild("bone3", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r62 = bone3
				.addOrReplaceChild("cube_r62",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r63 = bone3
				.addOrReplaceChild("cube_r63",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone4 = bone.addOrReplaceChild("bone4", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r64 = bone4
				.addOrReplaceChild("cube_r64",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r65 = bone4
				.addOrReplaceChild("cube_r65",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone5 = bone4.addOrReplaceChild("bone5", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r66 = bone5
				.addOrReplaceChild("cube_r66",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r67 = bone5
				.addOrReplaceChild("cube_r67",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone6 = bone4.addOrReplaceChild("bone6", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r68 = bone6
				.addOrReplaceChild("cube_r68",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r69 = bone6
				.addOrReplaceChild("cube_r69",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone7 = bone.addOrReplaceChild("bone7", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r70 = bone7
				.addOrReplaceChild("cube_r70",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r71 = bone7
				.addOrReplaceChild("cube_r71",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone8 = bone7.addOrReplaceChild("bone8", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r72 = bone8
				.addOrReplaceChild("cube_r72",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r73 = bone8
				.addOrReplaceChild("cube_r73",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone9 = bone7.addOrReplaceChild("bone9", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r74 = bone9
				.addOrReplaceChild("cube_r74",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r75 = bone9
				.addOrReplaceChild("cube_r75",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone10 = bone.addOrReplaceChild("bone10", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 1.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition bone18 = bone10.addOrReplaceChild("bone18", CubeListBuilder.create(),
				PartPose.offset(-6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r76 = bone18.addOrReplaceChild("cube_r76",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r77 = bone18.addOrReplaceChild("cube_r77",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1705F, -0.0376F, 0.215F));

		PartDefinition bone16 = bone10.addOrReplaceChild("bone16", CubeListBuilder.create(),
				PartPose.offset(6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r78 = bone16.addOrReplaceChild("cube_r78",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition cube_r79 = bone16.addOrReplaceChild("cube_r79",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1705F, 0.0376F, -0.215F));

		PartDefinition bone17 = bone10.addOrReplaceChild("bone17", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.924F, 1.8682F));

		PartDefinition cube_r80 = bone17
				.addOrReplaceChild("cube_r80",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r81 = bone17
				.addOrReplaceChild("cube_r81",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone15 = bone10.addOrReplaceChild("bone15", CubeListBuilder.create(),
				PartPose.offset(3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r82 = bone15
				.addOrReplaceChild("cube_r82",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r83 = bone15.addOrReplaceChild("cube_r83",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition bone14 = bone10.addOrReplaceChild("bone14", CubeListBuilder.create(),
				PartPose.offset(-3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r84 = bone14
				.addOrReplaceChild("cube_r84",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r85 = bone14.addOrReplaceChild("cube_r85",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition bone11 = bone10.addOrReplaceChild("bone11", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r86 = bone11.addOrReplaceChild("cube_r86",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r87 = bone11
				.addOrReplaceChild("cube_r87",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone19 = bone10.addOrReplaceChild("bone19", CubeListBuilder.create(),
				PartPose.offsetAndRotation(6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r88 = bone19.addOrReplaceChild("cube_r88",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition cube_r89 = bone19
				.addOrReplaceChild("cube_r89",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone24 = Body.addOrReplaceChild("bone24", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition bone25 = bone24.addOrReplaceChild("bone25", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.0F, 2.0F));

		PartDefinition cube_r90 = bone25
				.addOrReplaceChild("cube_r90",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r91 = bone25
				.addOrReplaceChild("cube_r91",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone26 = bone24.addOrReplaceChild("bone26", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r92 = bone26
				.addOrReplaceChild("cube_r92",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r93 = bone26
				.addOrReplaceChild("cube_r93",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone27 = bone24.addOrReplaceChild("bone27", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r94 = bone27
				.addOrReplaceChild("cube_r94",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r95 = bone27
				.addOrReplaceChild("cube_r95",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone28 = bone24.addOrReplaceChild("bone28", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r96 = bone28
				.addOrReplaceChild("cube_r96",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r97 = bone28
				.addOrReplaceChild("cube_r97",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone29 = bone28.addOrReplaceChild("bone29", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r98 = bone29
				.addOrReplaceChild("cube_r98",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r99 = bone29
				.addOrReplaceChild("cube_r99",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone30 = bone28.addOrReplaceChild("bone30", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r100 = bone30
				.addOrReplaceChild("cube_r100",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r101 = bone30
				.addOrReplaceChild("cube_r101",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone31 = bone24.addOrReplaceChild("bone31", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r102 = bone31
				.addOrReplaceChild("cube_r102",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r103 = bone31
				.addOrReplaceChild("cube_r103",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone32 = bone31.addOrReplaceChild("bone32", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r104 = bone32
				.addOrReplaceChild("cube_r104",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r105 = bone32
				.addOrReplaceChild("cube_r105",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone33 = bone31.addOrReplaceChild("bone33", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r106 = bone33
				.addOrReplaceChild("cube_r106",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r107 = bone33
				.addOrReplaceChild("cube_r107",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone34 = bone24.addOrReplaceChild("bone34", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 1.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition bone35 = bone34.addOrReplaceChild("bone35", CubeListBuilder.create(),
				PartPose.offset(-6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r108 = bone35.addOrReplaceChild("cube_r108",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r109 = bone35.addOrReplaceChild("cube_r109",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1705F, -0.0376F, 0.215F));

		PartDefinition bone36 = bone34.addOrReplaceChild("bone36", CubeListBuilder.create(),
				PartPose.offset(6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r110 = bone36.addOrReplaceChild("cube_r110",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition cube_r111 = bone36.addOrReplaceChild("cube_r111",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1705F, 0.0376F, -0.215F));

		PartDefinition bone37 = bone34.addOrReplaceChild("bone37", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.924F, 1.8682F));

		PartDefinition cube_r112 = bone37
				.addOrReplaceChild("cube_r112",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r113 = bone37
				.addOrReplaceChild("cube_r113",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone38 = bone34.addOrReplaceChild("bone38", CubeListBuilder.create(),
				PartPose.offset(3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r114 = bone38
				.addOrReplaceChild("cube_r114",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r115 = bone38.addOrReplaceChild("cube_r115",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition bone39 = bone34.addOrReplaceChild("bone39", CubeListBuilder.create(),
				PartPose.offset(-3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r116 = bone39
				.addOrReplaceChild("cube_r116",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r117 = bone39.addOrReplaceChild("cube_r117",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition bone40 = bone34.addOrReplaceChild("bone40", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r118 = bone40.addOrReplaceChild("cube_r118",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r119 = bone40
				.addOrReplaceChild("cube_r119",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone41 = bone34.addOrReplaceChild("bone41", CubeListBuilder.create(),
				PartPose.offsetAndRotation(6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r120 = bone41.addOrReplaceChild("cube_r120",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition cube_r121 = bone41
				.addOrReplaceChild("cube_r121",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone42 = Body.addOrReplaceChild("bone42", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, 0.6545F, -0.7627F, 0.733F));

		PartDefinition bone43 = bone42.addOrReplaceChild("bone43", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.0F, 2.0F));

		PartDefinition cube_r122 = bone43
				.addOrReplaceChild("cube_r122",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r123 = bone43
				.addOrReplaceChild("cube_r123",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone44 = bone42.addOrReplaceChild("bone44", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r124 = bone44
				.addOrReplaceChild("cube_r124",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r125 = bone44
				.addOrReplaceChild("cube_r125",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone45 = bone42.addOrReplaceChild("bone45", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r126 = bone45
				.addOrReplaceChild("cube_r126",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r127 = bone45
				.addOrReplaceChild("cube_r127",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone46 = bone42.addOrReplaceChild("bone46", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r128 = bone46
				.addOrReplaceChild("cube_r128",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r129 = bone46
				.addOrReplaceChild("cube_r129",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone47 = bone46.addOrReplaceChild("bone47", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r130 = bone47
				.addOrReplaceChild("cube_r130",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r131 = bone47
				.addOrReplaceChild("cube_r131",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone48 = bone46.addOrReplaceChild("bone48", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r132 = bone48
				.addOrReplaceChild("cube_r132",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r133 = bone48
				.addOrReplaceChild("cube_r133",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone49 = bone42.addOrReplaceChild("bone49", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r134 = bone49
				.addOrReplaceChild("cube_r134",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r135 = bone49
				.addOrReplaceChild("cube_r135",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone50 = bone49.addOrReplaceChild("bone50", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r136 = bone50
				.addOrReplaceChild("cube_r136",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r137 = bone50
				.addOrReplaceChild("cube_r137",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone51 = bone49.addOrReplaceChild("bone51", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r138 = bone51
				.addOrReplaceChild("cube_r138",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r139 = bone51
				.addOrReplaceChild("cube_r139",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone52 = bone42.addOrReplaceChild("bone52", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 1.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition bone53 = bone52.addOrReplaceChild("bone53", CubeListBuilder.create(),
				PartPose.offset(-6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r140 = bone53.addOrReplaceChild("cube_r140",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r141 = bone53.addOrReplaceChild("cube_r141",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1705F, -0.0376F, 0.215F));

		PartDefinition bone54 = bone52.addOrReplaceChild("bone54", CubeListBuilder.create(),
				PartPose.offset(6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r142 = bone54.addOrReplaceChild("cube_r142",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition cube_r143 = bone54.addOrReplaceChild("cube_r143",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1705F, 0.0376F, -0.215F));

		PartDefinition bone55 = bone52.addOrReplaceChild("bone55", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.924F, 1.8682F));

		PartDefinition cube_r144 = bone55
				.addOrReplaceChild("cube_r144",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r145 = bone55
				.addOrReplaceChild("cube_r145",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone56 = bone52.addOrReplaceChild("bone56", CubeListBuilder.create(),
				PartPose.offset(3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r146 = bone56
				.addOrReplaceChild("cube_r146",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r147 = bone56.addOrReplaceChild("cube_r147",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition bone57 = bone52.addOrReplaceChild("bone57", CubeListBuilder.create(),
				PartPose.offset(-3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r148 = bone57
				.addOrReplaceChild("cube_r148",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r149 = bone57.addOrReplaceChild("cube_r149",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition bone58 = bone52.addOrReplaceChild("bone58", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r150 = bone58.addOrReplaceChild("cube_r150",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r151 = bone58
				.addOrReplaceChild("cube_r151",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone59 = bone52.addOrReplaceChild("bone59", CubeListBuilder.create(),
				PartPose.offsetAndRotation(6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r152 = bone59.addOrReplaceChild("cube_r152",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition cube_r153 = bone59
				.addOrReplaceChild("cube_r153",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone60 = Body.addOrReplaceChild("bone60", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, 0.6545F, 0.7627F, -0.733F));

		PartDefinition bone61 = bone60.addOrReplaceChild("bone61", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.0F, 2.0F));

		PartDefinition cube_r154 = bone61
				.addOrReplaceChild("cube_r154",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r155 = bone61
				.addOrReplaceChild("cube_r155",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone62 = bone60.addOrReplaceChild("bone62", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r156 = bone62
				.addOrReplaceChild("cube_r156",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r157 = bone62
				.addOrReplaceChild("cube_r157",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone63 = bone60.addOrReplaceChild("bone63", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r158 = bone63
				.addOrReplaceChild("cube_r158",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r159 = bone63
				.addOrReplaceChild("cube_r159",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone64 = bone60.addOrReplaceChild("bone64", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition cube_r160 = bone64
				.addOrReplaceChild("cube_r160",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r161 = bone64
				.addOrReplaceChild("cube_r161",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone65 = bone64.addOrReplaceChild("bone65", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r162 = bone65
				.addOrReplaceChild("cube_r162",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r163 = bone65
				.addOrReplaceChild("cube_r163",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone66 = bone64.addOrReplaceChild("bone66", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r164 = bone66
				.addOrReplaceChild("cube_r164",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r165 = bone66
				.addOrReplaceChild("cube_r165",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone67 = bone60.addOrReplaceChild("bone67", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r166 = bone67
				.addOrReplaceChild("cube_r166",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r167 = bone67
				.addOrReplaceChild("cube_r167",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone68 = bone67.addOrReplaceChild("bone68", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r168 = bone68
				.addOrReplaceChild("cube_r168",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r169 = bone68
				.addOrReplaceChild("cube_r169",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone69 = bone67.addOrReplaceChild("bone69", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r170 = bone69
				.addOrReplaceChild("cube_r170",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r171 = bone69
				.addOrReplaceChild("cube_r171",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone70 = bone60.addOrReplaceChild("bone70", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 1.0F, 1.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition bone71 = bone70.addOrReplaceChild("bone71", CubeListBuilder.create(),
				PartPose.offset(-6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r172 = bone71.addOrReplaceChild("cube_r172",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r173 = bone71.addOrReplaceChild("cube_r173",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1705F, -0.0376F, 0.215F));

		PartDefinition bone72 = bone70.addOrReplaceChild("bone72", CubeListBuilder.create(),
				PartPose.offset(6.0F, 1.924F, 1.8682F));

		PartDefinition cube_r174 = bone72.addOrReplaceChild("cube_r174",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition cube_r175 = bone72.addOrReplaceChild("cube_r175",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1705F, 0.0376F, -0.215F));

		PartDefinition bone73 = bone70.addOrReplaceChild("bone73", CubeListBuilder.create(),
				PartPose.offset(0.0F, 2.924F, 1.8682F));

		PartDefinition cube_r176 = bone73
				.addOrReplaceChild("cube_r176",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r177 = bone73
				.addOrReplaceChild("cube_r177",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone74 = bone70.addOrReplaceChild("bone74", CubeListBuilder.create(),
				PartPose.offset(3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r178 = bone74
				.addOrReplaceChild("cube_r178",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r179 = bone74.addOrReplaceChild("cube_r179",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition bone75 = bone70.addOrReplaceChild("bone75", CubeListBuilder.create(),
				PartPose.offset(-3.0F, 1.924F, 1.8682F));

		PartDefinition cube_r180 = bone75
				.addOrReplaceChild("cube_r180",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r181 = bone75.addOrReplaceChild("cube_r181",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -6.924F, -0.7318F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition bone76 = bone70.addOrReplaceChild("bone76", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r182 = bone76.addOrReplaceChild("cube_r182",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r183 = bone76
				.addOrReplaceChild("cube_r183",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition bone77 = bone70.addOrReplaceChild("bone77", CubeListBuilder.create(),
				PartPose.offsetAndRotation(6.0F, 1.924F, 1.8682F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r184 = bone77.addOrReplaceChild("cube_r184",
				CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.1719F, 0.0302F, -0.1719F));

		PartDefinition cube_r185 = bone77
				.addOrReplaceChild("cube_r185",
						CubeListBuilder.create().texOffs(53, 109).addBox(-2.0F, -2.0F, -1.6F, 4.0F, 13.0F, 0.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1745F, 0.0F, 0.0F));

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