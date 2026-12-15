
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thelegendoffivehopes.init;

import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.gui.screens.MenuScreens;

import net.mcreator.thelegendoffivehopes.client.gui.PhoenixWeaponPreferencMenuScreen;
import net.mcreator.thelegendoffivehopes.client.gui.PhoenixSuitsPreferencMenuScreen;
import net.mcreator.thelegendoffivehopes.client.gui.PhoenixPreferencMenuScreen;
import net.mcreator.thelegendoffivehopes.client.gui.PheonixCamoPreferencMenuScreen;
import net.mcreator.thelegendoffivehopes.client.gui.EgyptGeneralMenuScreen;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ThelegendoffivehopesModScreens {
	@SubscribeEvent
	public static void clientLoad(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			MenuScreens.register(ThelegendoffivehopesModMenus.EGYPT_GENERAL_MENU.get(), EgyptGeneralMenuScreen::new);
			MenuScreens.register(ThelegendoffivehopesModMenus.PHOENIX_PREFERENC_MENU.get(), PhoenixPreferencMenuScreen::new);
			MenuScreens.register(ThelegendoffivehopesModMenus.PHEONIX_CAMO_PREFERENC_MENU.get(), PheonixCamoPreferencMenuScreen::new);
			MenuScreens.register(ThelegendoffivehopesModMenus.PHOENIX_SUITS_PREFERENC_MENU.get(), PhoenixSuitsPreferencMenuScreen::new);
			MenuScreens.register(ThelegendoffivehopesModMenus.PHOENIX_WEAPON_PREFERENC_MENU.get(), PhoenixWeaponPreferencMenuScreen::new);
		});
	}
}
