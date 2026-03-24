/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package ch.pinstudio.terramod.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import ch.pinstudio.terramod.client.model.Modeltest;
import ch.pinstudio.terramod.client.model.Modelarmortest1;
import ch.pinstudio.terramod.client.model.ModelMatt0k;

@EventBusSubscriber(Dist.CLIENT)
public class TerramodModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelarmortest1.LAYER_LOCATION, Modelarmortest1::createBodyLayer);
		event.registerLayerDefinition(ModelMatt0k.LAYER_LOCATION, ModelMatt0k::createBodyLayer);
		event.registerLayerDefinition(Modeltest.LAYER_LOCATION, Modeltest::createBodyLayer);
	}
}