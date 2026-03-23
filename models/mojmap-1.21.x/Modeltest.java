// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modeltest<T extends test> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "test"), "main");
	private final ModelPart head;
	private final ModelPart museau;
	private final ModelPart head_accessoires;
	private final ModelPart pq_feuille;
	private final ModelPart pq_add;
	private final ModelPart pq_add2;
	private final ModelPart pq_add3;
	private final ModelPart pq_add4;
	private final ModelPart pq_add5;
	private final ModelPart pq_center;
	private final ModelPart pq_center2;
	private final ModelPart head2;
	private final ModelPart museau2;
	private final ModelPart head_accessoires2;
	private final ModelPart pq_feuille2;
	private final ModelPart pq_add6;
	private final ModelPart pq_add7;
	private final ModelPart pq_add8;
	private final ModelPart pq_add9;
	private final ModelPart pq_add10;
	private final ModelPart pq_center3;
	private final ModelPart pq_center4;
	private final ModelPart nose2;
	private final ModelPart nose_add2;
	private final ModelPart left_ear2;
	private final ModelPart right_ear2;
	private final ModelPart body2;
	private final ModelPart left_arm2;
	private final ModelPart right_arm2;
	private final ModelPart left_thigh2;
	private final ModelPart right_thigh2;
	private final ModelPart left_foot2;
	private final ModelPart right_foot2;
	private final ModelPart tail2;
	private final ModelPart nose;
	private final ModelPart nose_add;
	private final ModelPart left_ear;
	private final ModelPart right_ear;
	private final ModelPart body;
	private final ModelPart left_arm;
	private final ModelPart right_arm;
	private final ModelPart left_thigh;
	private final ModelPart right_thigh;
	private final ModelPart left_foot;
	private final ModelPart right_foot;
	private final ModelPart tail;

	public Modeltest(ModelPart root) {
		this.head = root.getChild("head");
		this.museau = this.head.getChild("museau");
		this.head_accessoires = this.head.getChild("head_accessoires");
		this.pq_feuille = this.head_accessoires.getChild("pq_feuille");
		this.pq_add = this.head_accessoires.getChild("pq_add");
		this.pq_add2 = this.pq_add.getChild("pq_add2");
		this.pq_add3 = this.pq_add.getChild("pq_add3");
		this.pq_add4 = this.pq_add3.getChild("pq_add4");
		this.pq_add5 = this.pq_add.getChild("pq_add5");
		this.pq_center = this.head_accessoires.getChild("pq_center");
		this.pq_center2 = this.pq_center.getChild("pq_center2");
		this.head2 = this.head.getChild("head2");
		this.museau2 = this.head2.getChild("museau2");
		this.head_accessoires2 = this.head2.getChild("head_accessoires2");
		this.pq_feuille2 = this.head_accessoires2.getChild("pq_feuille2");
		this.pq_add6 = this.head_accessoires2.getChild("pq_add6");
		this.pq_add7 = this.pq_add6.getChild("pq_add7");
		this.pq_add8 = this.pq_add6.getChild("pq_add8");
		this.pq_add9 = this.pq_add8.getChild("pq_add9");
		this.pq_add10 = this.pq_add6.getChild("pq_add10");
		this.pq_center3 = this.head_accessoires2.getChild("pq_center3");
		this.pq_center4 = this.pq_center3.getChild("pq_center4");
		this.nose2 = this.head.getChild("nose2");
		this.nose_add2 = this.nose2.getChild("nose_add2");
		this.left_ear2 = this.head.getChild("left_ear2");
		this.right_ear2 = this.head.getChild("right_ear2");
		this.body2 = this.head.getChild("body2");
		this.left_arm2 = this.head.getChild("left_arm2");
		this.right_arm2 = this.head.getChild("right_arm2");
		this.left_thigh2 = this.head.getChild("left_thigh2");
		this.right_thigh2 = this.head.getChild("right_thigh2");
		this.left_foot2 = this.head.getChild("left_foot2");
		this.right_foot2 = this.head.getChild("right_foot2");
		this.tail2 = this.head.getChild("tail2");
		this.nose = root.getChild("nose");
		this.nose_add = this.nose.getChild("nose_add");
		this.left_ear = root.getChild("left_ear");
		this.right_ear = root.getChild("right_ear");
		this.body = root.getChild("body");
		this.left_arm = root.getChild("left_arm");
		this.right_arm = root.getChild("right_arm");
		this.left_thigh = root.getChild("left_thigh");
		this.right_thigh = root.getChild("right_thigh");
		this.left_foot = root.getChild("left_foot");
		this.right_foot = root.getChild("right_foot");
		this.tail = root.getChild("tail");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 16)
				.addBox(-2.4834F, 0.0F, -5.0219F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 7.5F, -3.0F));

		PartDefinition museau = head.addOrReplaceChild("museau", CubeListBuilder.create(),
				PartPose.offset(0.0166F, -7.5F, 2.9781F));

		PartDefinition head_accessoires = head.addOrReplaceChild("head_accessoires", CubeListBuilder.create()
				.texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.1571F, 5.0F, -2.4427F));

		PartDefinition pq_feuille = head_accessoires.addOrReplaceChild("pq_feuille",
				CubeListBuilder.create().texOffs(15, 26)
						.addBox(-2.8429F, 11.0F, 0.5573F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(15, 32)
						.addBox(-0.8429F, 11.0F, 0.5573F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1571F, -11.5F, 3.4427F, 0.0F, -1.5272F, 0.0F));

		PartDefinition pq_add = head_accessoires
				.addOrReplaceChild("pq_add",
						CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.9599F, 0.0F));

		PartDefinition pq_add2 = pq_add
				.addOrReplaceChild("pq_add2",
						CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.9599F, 0.0F));

		PartDefinition pq_add3 = pq_add
				.addOrReplaceChild("pq_add3",
						CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1781F, 0.0F));

		PartDefinition pq_add4 = pq_add3
				.addOrReplaceChild("pq_add4",
						CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6545F, 0.0F));

		PartDefinition pq_add5 = pq_add
				.addOrReplaceChild("pq_add5",
						CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.4399F, 0.0F));

		PartDefinition pq_center = head_accessoires.addOrReplaceChild("pq_center", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -3.0973F, 0.1744F, -3.1339F));

		PartDefinition pq_center2 = pq_center.addOrReplaceChild("pq_center2",
				CubeListBuilder.create().texOffs(15, 29).addBox(-0.4178F, -30.0067F, -0.466F, 1.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 30.9695F, 1.3958F, -3.0973F, -0.1744F, 3.1339F));

		PartDefinition head2 = head.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(0, 16).addBox(-2.4834F,
				0.0F, -5.0219F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition museau2 = head2.addOrReplaceChild("museau2", CubeListBuilder.create(),
				PartPose.offset(0.0166F, -7.5F, 2.9781F));

		PartDefinition head_accessoires2 = head2.addOrReplaceChild("head_accessoires2", CubeListBuilder.create()
				.texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.1571F, 5.0F, -2.4427F));

		PartDefinition pq_feuille2 = head_accessoires2.addOrReplaceChild("pq_feuille2",
				CubeListBuilder.create().texOffs(15, 26)
						.addBox(-2.8429F, 11.0F, 0.5573F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(15, 32)
						.addBox(-0.8429F, 11.0F, 0.5573F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1571F, -11.5F, 3.4427F, 0.0F, -1.5272F, 0.0F));

		PartDefinition pq_add6 = head_accessoires2
				.addOrReplaceChild("pq_add6",
						CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.9599F, 0.0F));

		PartDefinition pq_add7 = pq_add6
				.addOrReplaceChild("pq_add7",
						CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.9599F, 0.0F));

		PartDefinition pq_add8 = pq_add6
				.addOrReplaceChild("pq_add8",
						CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1781F, 0.0F));

		PartDefinition pq_add9 = pq_add8
				.addOrReplaceChild("pq_add9",
						CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6545F, 0.0F));

		PartDefinition pq_add10 = pq_add6
				.addOrReplaceChild("pq_add10",
						CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.4399F, 0.0F));

		PartDefinition pq_center3 = head_accessoires2.addOrReplaceChild("pq_center3", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -3.0973F, 0.1744F, -3.1339F));

		PartDefinition pq_center4 = pq_center3.addOrReplaceChild("pq_center4",
				CubeListBuilder.create().texOffs(15, 29).addBox(-0.4178F, -30.0067F, -0.466F, 1.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 30.9695F, 1.3958F, -3.0973F, -0.1744F, 3.1339F));

		PartDefinition nose2 = head.addOrReplaceChild("nose2", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition nose_add2 = nose2.addOrReplaceChild("nose_add2", CubeListBuilder.create().texOffs(9, 36).addBox(
				-0.5F, 9.0F, -8.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.5F, 3.0F));

		PartDefinition left_ear2 = head.addOrReplaceChild("left_ear2",
				CubeListBuilder.create().texOffs(40, 22)
						.addBox(-2.0F, -3.5F, -1.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(33, 34)
						.addBox(-2.0F, -2.5F, -0.5F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.5F, 1.5F, -1.5F, 3.1415F, -1.5271F, -0.0871F));

		PartDefinition right_ear2 = head.addOrReplaceChild("right_ear2",
				CubeListBuilder.create().texOffs(0, 36)
						.addBox(-7.5F, -1.0F, -2.0F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(40, 25)
						.addBox(-7.5F, 4.0F, -3.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, 0.0F, 4.0F, -1.4835F, -1.5272F, 1.5708F));

		PartDefinition body2 = head.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F,
				-3.0F, -10.0F, 6.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 10.0F));

		PartDefinition left_arm2 = head.addOrReplaceChild("left_arm2", CubeListBuilder.create().texOffs(15, 34).addBox(
				-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -0.5F, 0.0F));

		PartDefinition right_arm2 = head.addOrReplaceChild("right_arm2", CubeListBuilder.create().texOffs(24, 34)
				.addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-3.0F, -0.5F, 0.0F));

		PartDefinition left_thigh2 = head.addOrReplaceChild("left_thigh2", CubeListBuilder.create().texOffs(0, 26)
				.addBox(-1.0F, -4.0F, 0.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(3.0F, 0.5F, 5.5F));

		PartDefinition right_thigh2 = head.addOrReplaceChild("right_thigh2", CubeListBuilder.create().texOffs(33, 0)
				.addBox(-1.0F, -4.0F, 0.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-3.0F, 0.5F, 5.5F));

		PartDefinition left_foot2 = head.addOrReplaceChild("left_foot2", CubeListBuilder.create().texOffs(21, 16)
				.addBox(-1.0F, -6.5F, -3.7F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offset(3.0F, 2.0F, 7.2F));

		PartDefinition right_foot2 = head.addOrReplaceChild("right_foot2", CubeListBuilder.create().texOffs(21, 25)
				.addBox(-1.0F, -6.5F, -3.7F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-3.0F, 2.0F, 7.2F));

		PartDefinition tail2 = head.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(33, 10).addBox(-1.5F,
				-0.5F, 0.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.75F, 9.5F));

		PartDefinition nose = partdefinition.addOrReplaceChild("nose", CubeListBuilder.create(),
				PartPose.offset(0.0F, 7.5F, -3.0F));

		PartDefinition nose_add = nose.addOrReplaceChild("nose_add", CubeListBuilder.create().texOffs(9, 36).addBox(
				-0.5F, 9.0F, -8.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.5F, 3.0F));

		PartDefinition left_ear = partdefinition.addOrReplaceChild("left_ear",
				CubeListBuilder.create().texOffs(40, 22)
						.addBox(-2.0F, -3.5F, -1.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(33, 34)
						.addBox(-2.0F, -2.5F, -0.5F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.5F, 9.0F, -4.5F, 3.1415F, -1.5271F, -0.0871F));

		PartDefinition right_ear = partdefinition.addOrReplaceChild("right_ear",
				CubeListBuilder.create().texOffs(0, 36)
						.addBox(-7.5F, -1.0F, -2.0F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(40, 25)
						.addBox(-7.5F, 4.0F, -3.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, 7.5F, 1.0F, -1.4835F, -1.5272F, 1.5708F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(
				-3.0F, -3.0F, -10.0F, 6.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 8.0F, 7.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(15, 34)
				.addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(3.0F, 7.0F, -3.0F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create()
				.texOffs(24, 34).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-3.0F, 7.0F, -3.0F));

		PartDefinition left_thigh = partdefinition.addOrReplaceChild("left_thigh", CubeListBuilder.create()
				.texOffs(0, 26).addBox(-1.0F, -4.0F, 0.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(3.0F, 8.0F, 2.5F));

		PartDefinition right_thigh = partdefinition.addOrReplaceChild("right_thigh", CubeListBuilder.create()
				.texOffs(33, 0).addBox(-1.0F, -4.0F, 0.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-3.0F, 8.0F, 2.5F));

		PartDefinition left_foot = partdefinition.addOrReplaceChild("left_foot", CubeListBuilder.create()
				.texOffs(21, 16).addBox(-1.0F, -6.5F, -3.7F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offset(3.0F, 9.5F, 4.2F));

		PartDefinition right_foot = partdefinition.addOrReplaceChild("right_foot", CubeListBuilder.create()
				.texOffs(21, 25).addBox(-1.0F, -6.5F, -3.7F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-3.0F, 9.5F, 4.2F));

		PartDefinition tail = partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(33, 10).addBox(
				-1.5F, -0.5F, 0.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.75F, 6.5F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		nose.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_ear.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_ear.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_thigh.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_thigh.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_foot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_foot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		tail.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
	}
}