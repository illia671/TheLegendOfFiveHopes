
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thelegendoffivehopes.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.mcreator.thelegendoffivehopes.client.particle.FireFlameParticle;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ThelegendoffivehopesModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(ThelegendoffivehopesModParticleTypes.FIRE_FLAME.get(), FireFlameParticle::provider);
	}
}
