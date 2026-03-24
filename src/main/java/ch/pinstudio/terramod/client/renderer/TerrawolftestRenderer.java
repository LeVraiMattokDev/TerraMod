package ch.pinstudio.terramod.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import ch.pinstudio.terramod.entity.TerrawolftestEntity;
import ch.pinstudio.terramod.client.model.Modelterrawolf;

public class TerrawolftestRenderer extends MobRenderer<TerrawolftestEntity, Modelterrawolf<TerrawolftestEntity>> {
	public TerrawolftestRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelterrawolf<TerrawolftestEntity>(context.bakeLayer(Modelterrawolf.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(TerrawolftestEntity entity) {
		return ResourceLocation.parse("terramod:textures/entities/wolf.png");
	}
}