/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import ch.pinstudio.terramod.client.model.Modelterrawolf;
import ch.pinstudio.terramod.client.model.Modelarmortest1;

@EventBusSubscriber(Dist.CLIENT)
public class TerramodModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelarmortest1.LAYER_LOCATION, Modelarmortest1::createBodyLayer);
		event.registerLayerDefinition(Modelterrawolf.LAYER_LOCATION, Modelterrawolf::createBodyLayer);
	}
}