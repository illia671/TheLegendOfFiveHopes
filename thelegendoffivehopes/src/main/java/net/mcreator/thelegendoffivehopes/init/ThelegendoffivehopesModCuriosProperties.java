package net.mcreator.thelegendoffivehopes.init;

import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.item.ItemProperties;

import net.mcreator.thelegendoffivehopes.procedures.PhoenixCamoZnachieniieSvoistvaProcedure;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ThelegendoffivehopesModCuriosProperties {
	@SubscribeEvent
	public static void clientLoad(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			ItemProperties.register(ThelegendoffivehopesModItems.PHOENIX_CAMO.get(), new ResourceLocation("thelegendoffivehopes:phoenix_camo_phoenix_camo"),
					(itemStackToRender, clientWorld, entity, itemEntityId) -> (float) PhoenixCamoZnachieniieSvoistvaProcedure.execute(entity));
		});
	}
}
