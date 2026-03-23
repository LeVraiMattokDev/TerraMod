package ch.pinstudio.terramod.client.model;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelMatt0k extends EntityModel<LivingEntityRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("terramod", "model_matt_0k"), "main");
	public final ModelPart ailes2;
	public final ModelPart ailes;
	public final ModelPart pattes;
	public final ModelPart corps;
	public final ModelPart tete;

	public ModelMatt0k(ModelPart root) {
		super(root);
		this.ailes2 = root.getChild("ailes2");
		this.ailes = this.ailes2.getChild("ailes");
		this.pattes = this.ailes2.getChild("pattes");
		this.corps = this.ailes2.getChild("corps");
		this.tete = this.ailes2.getChild("tete");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition ailes2 = partdefinition.addOrReplaceChild("ailes2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 14.4575F, 1.5F, -3.1416F, 0.0F, -3.1416F));
		PartDefinition ailes = ailes2.addOrReplaceChild("ailes", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition cube_r1 = ailes.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(18, 33).addBox(0.0F, 0.0F, -3.0F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -2.4575F, -1.5F, 0.0F, 0.0F, -0.6109F));
		PartDefinition cube_r2 = ailes.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 33).addBox(0.0F, 0.0F, -3.0F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -2.4575F, -1.5F, 0.0F, 0.0F, 0.6109F));
		PartDefinition pattes = ailes2
				.addOrReplaceChild(
						"pattes", CubeListBuilder.create().texOffs(36, 33).addBox(-5.0F, 1.25F, -1.5F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(36, 37).addBox(3.0F, 1.25F, -1.5F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.0F))
								.texOffs(36, 41).addBox(4.0F, -3.75F, -1.5F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(40, 41).addBox(-4.0F, -3.75F, -1.5F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)),
						PartPose.offset(0.0F, 8.2925F, -1.0F));
		PartDefinition corps = ailes2.addOrReplaceChild("corps", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -4.0F, -5.5F, 12.0F, 8.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5425F, 0.0F));
		PartDefinition tete = ailes2.addOrReplaceChild("tete",
				CubeListBuilder.create().texOffs(0, 19).addBox(-3.5F, -0.5F, -3.0F, 7.0F, 3.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(36, 19).addBox(-2.5F, -6.5F, -4.0F, 5.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-0.5F, -5.9575F, 7.5F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}
}