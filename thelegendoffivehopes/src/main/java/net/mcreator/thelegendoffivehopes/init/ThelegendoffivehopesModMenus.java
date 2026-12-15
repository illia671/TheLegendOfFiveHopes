
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thelegendoffivehopes.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.extensions.IForgeMenuType;

import net.minecraft.world.inventory.MenuType;

import net.mcreator.thelegendoffivehopes.world.inventory.PhoenixWeaponPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.world.inventory.PhoenixSuitsPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.world.inventory.PhoenixPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.world.inventory.PheonixCamoPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.world.inventory.EgyptGeneralMenuMenu;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

public class ThelegendoffivehopesModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, ThelegendoffivehopesMod.MODID);
	public static final RegistryObject<MenuType<EgyptGeneralMenuMenu>> EGYPT_GENERAL_MENU = REGISTRY.register("egypt_general_menu", () -> IForgeMenuType.create(EgyptGeneralMenuMenu::new));
	public static final RegistryObject<MenuType<PhoenixPreferencMenuMenu>> PHOENIX_PREFERENC_MENU = REGISTRY.register("phoenix_preferenc_menu", () -> IForgeMenuType.create(PhoenixPreferencMenuMenu::new));
	public static final RegistryObject<MenuType<PheonixCamoPreferencMenuMenu>> PHEONIX_CAMO_PREFERENC_MENU = REGISTRY.register("pheonix_camo_preferenc_menu", () -> IForgeMenuType.create(PheonixCamoPreferencMenuMenu::new));
	public static final RegistryObject<MenuType<PhoenixSuitsPreferencMenuMenu>> PHOENIX_SUITS_PREFERENC_MENU = REGISTRY.register("phoenix_suits_preferenc_menu", () -> IForgeMenuType.create(PhoenixSuitsPreferencMenuMenu::new));
	public static final RegistryObject<MenuType<PhoenixWeaponPreferencMenuMenu>> PHOENIX_WEAPON_PREFERENC_MENU = REGISTRY.register("phoenix_weapon_preferenc_menu", () -> IForgeMenuType.create(PhoenixWeaponPreferencMenuMenu::new));
}
