/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import ch.pinstudio.terramod.client.renderer.TerrawolftestRenderer;
import ch.pinstudio.terramod.client.renderer.PatrickRenderer;
import ch.pinstudio.terramod.client.renderer.CanardRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class TerramodModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(TerramodModEntities.PATRICK.get(), PatrickRenderer::new);
		event.registerEntityRenderer(TerramodModEntities.CANARD.get(), CanardRenderer::new);
		event.registerEntityRenderer(TerramodModEntities.TERRAWOLFTEST.get(), TerrawolftestRenderer::new);
	}
}