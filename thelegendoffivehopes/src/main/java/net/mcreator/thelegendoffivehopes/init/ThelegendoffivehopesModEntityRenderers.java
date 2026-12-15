
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thelegendoffivehopes.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.mcreator.thelegendoffivehopes.client.renderer.PhoenyckRenderer;
import net.mcreator.thelegendoffivehopes.client.renderer.PhoenixGlowOrbRenderer;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ThelegendoffivehopesModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(ThelegendoffivehopesModEntities.PHOENYCK.get(), PhoenyckRenderer::new);
		event.registerEntityRenderer(ThelegendoffivehopesModEntities.PHOENIX_GLOW_ORB.get(), PhoenixGlowOrbRenderer::new);
	}
}
