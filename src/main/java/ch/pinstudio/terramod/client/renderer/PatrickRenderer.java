package ch.pinstudio.terramod.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import ch.pinstudio.terramod.entity.PatrickEntity;
import ch.pinstudio.terramod.client.model.Modeltest;

public class PatrickRenderer extends MobRenderer<PatrickEntity, LivingEntityRenderState, Modeltest> {
	private PatrickEntity entity = null;

	public PatrickRenderer(EntityRendererProvider.Context context) {
		super(context, new Modeltest(context.bakeLayer(Modeltest.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(PatrickEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return ResourceLocation.parse("terramod:textures/entities/capture_decran_2026-01-14_221814.png");
	}
}