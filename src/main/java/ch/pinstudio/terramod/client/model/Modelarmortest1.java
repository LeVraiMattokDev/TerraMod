package ch.pinstudio.terramod.client.model;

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
public class Modelarmortest1<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("terramod", "modelarmortest_1"), "main");
	public final ModelPart head;
	public final ModelPart cornes;
	public final ModelPart pointe_corne;
	public final ModelPart corne_tourne3;
	public final ModelPart corne_tourne;
	public final ModelPart corne_tourne2;
	public final ModelPart cornes2;
	public final ModelPart pointe_corne2;
	public final ModelPart corne_tourne4;
	public final ModelPart corne_tourne5;
	public final ModelPart corne_tourne6;
	public final ModelPart cornes3;
	public final ModelPart pointe_corne3;
	public final ModelPart corne_tourne7;
	public final ModelPart corne_tourne8;
	public final ModelPart body;
	public final ModelPart left_shoe;
	public final ModelPart right_shoe;
	public final ModelPart left_arm;
	public final ModelPart right_arm;

	public Modelarmortest1(ModelPart root) {
		this.head = root.getChild("head");
		this.cornes = this.head.getChild("cornes");
		this.pointe_corne = this.cornes.getChild("pointe_corne");
		this.corne_tourne3 = this.cornes.getChild("corne_tourne3");
		this.corne_tourne = this.cornes.getChild("corne_tourne");
		this.corne_tourne2 = this.cornes.getChild("corne_tourne2");
		this.cornes2 = this.head.getChild("cornes2");
		this.pointe_corne2 = this.cornes2.getChild("pointe_corne2");
		this.corne_tourne4 = this.cornes2.getChild("corne_tourne4");
		this.corne_tourne5 = this.cornes2.getChild("corne_tourne5");
		this.corne_tourne6 = this.cornes2.getChild("corne_tourne6");
		this.cornes3 = this.head.getChild("cornes3");
		this.pointe_corne3 = this.cornes3.getChild("pointe_corne3");
		this.corne_tourne7 = this.cornes3.getChild("corne_tourne7");
		this.corne_tourne8 = this.cornes3.getChild("corne_tourne8");
		this.body = root.getChild("body");
		this.left_shoe = root.getChild("left_shoe");
		this.right_shoe = root.getChild("right_shoe");
		this.left_arm = root.getChild("left_arm");
		this.right_arm = root.getChild("right_arm");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition head = partdefinition.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 9.0F, 8.0F, new CubeDeformation(0.75F)).texOffs(32, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(1.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition cornes = head.addOrReplaceChild("cornes", CubeListBuilder.create().texOffs(42, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.181F, -5.819F, -0.1328F, 2.1466F, 1.4239F, 1.3585F));
		PartDefinition pointe_corne = cornes.addOrReplaceChild("pointe_corne", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.319F, -3.7439F, 1.4F, -1.1345F, 0.0F, 0.0F));
		PartDefinition corne_tourne3 = cornes.addOrReplaceChild("corne_tourne3", CubeListBuilder.create(), PartPose.offsetAndRotation(1.1243F, -1.8286F, -0.0482F, 3.0956F, -1.2136F, 1.0572F));
		PartDefinition corne_tourne = cornes.addOrReplaceChild("corne_tourne", CubeListBuilder.create().texOffs(42, 0).addBox(-1.0F, -1.2001F, -2.2097F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -0.7525F, 1.1508F, -0.2618F, 0.0F, 0.0F));
		PartDefinition corne_tourne2 = cornes.addOrReplaceChild("corne_tourne2", CubeListBuilder.create().texOffs(42, 0).addBox(-1.0F, -1.139F, -2.2543F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.7184F, 1.4096F, -0.5236F, 0.0F, 0.0F));
		PartDefinition cornes2 = head.addOrReplaceChild("cornes2", CubeListBuilder.create().texOffs(42, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.181F, -5.819F, -0.1328F, 2.1466F, 1.4239F, 1.3585F));
		PartDefinition pointe_corne2 = cornes2.addOrReplaceChild("pointe_corne2", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.319F, -3.7439F, 1.4F, -1.1345F, 0.0F, 0.0F));
		PartDefinition corne_tourne4 = cornes2.addOrReplaceChild("corne_tourne4", CubeListBuilder.create(), PartPose.offsetAndRotation(1.1243F, -1.8286F, -0.0482F, 3.0956F, -1.2136F, 1.0572F));
		PartDefinition corne_tourne5 = cornes2.addOrReplaceChild("corne_tourne5", CubeListBuilder.create().texOffs(42, 0).addBox(-1.0F, -1.2001F, -2.2097F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -0.7525F, 1.1508F, -0.2618F, 0.0F, 0.0F));
		PartDefinition corne_tourne6 = cornes2.addOrReplaceChild("corne_tourne6", CubeListBuilder.create().texOffs(42, 0).addBox(-1.0F, -1.139F, -2.2543F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.7184F, 1.4096F, -0.5236F, 0.0F, 0.0F));
		PartDefinition cornes3 = head.addOrReplaceChild("cornes3", CubeListBuilder.create().texOffs(42, 0).mirror().addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(5.181F, -5.819F, -0.1328F, 2.1466F, -1.4239F, -1.3585F));
		PartDefinition pointe_corne3 = cornes3.addOrReplaceChild("pointe_corne3", CubeListBuilder.create().texOffs(1, 1).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.319F, -3.7439F, 1.4F, -1.1345F, 0.0F, 0.0F));
		PartDefinition corne_tourne7 = cornes3.addOrReplaceChild("corne_tourne7", CubeListBuilder.create().texOffs(42, 0).mirror().addBox(-1.0F, -1.2001F, -2.2097F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.0F, -0.7525F, 1.1508F, -0.2618F, 0.0F, 0.0F));
		PartDefinition corne_tourne8 = cornes3.addOrReplaceChild("corne_tourne8", CubeListBuilder.create().texOffs(42, 0).mirror().addBox(-1.0F, -1.139F, -2.2543F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.0F, -1.7184F, 1.4096F, -0.5236F, 0.0F, 0.0F));
		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.75F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition left_shoe = partdefinition.addOrReplaceChild("left_shoe", CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.75F)).mirror(false),
				PartPose.offset(1.9F, 12.0F, 0.0F));
		PartDefinition right_shoe = partdefinition.addOrReplaceChild("right_shoe", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.75F)), PartPose.offset(-1.9F, 12.0F, 0.0F));
		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.75F)).mirror(false),
				PartPose.offset(5.0F, 2.0F, 0.0F));
		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.75F)), PartPose.offset(-5.0F, 2.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 32);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		left_shoe.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		right_shoe.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
}