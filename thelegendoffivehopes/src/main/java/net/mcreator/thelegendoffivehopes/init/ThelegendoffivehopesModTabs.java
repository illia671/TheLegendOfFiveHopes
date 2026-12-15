
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thelegendoffivehopes.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

public class ThelegendoffivehopesModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ThelegendoffivehopesMod.MODID);
	public static final RegistryObject<CreativeModeTab> EGYPT_MIRACULOUS_ADDON = REGISTRY.register("egypt_miraculous_addon", () -> CreativeModeTab.builder().title(Component.translatable("item_group.thelegendoffivehopes.egypt_miraculous_addon"))
			.icon(() -> new ItemStack(ThelegendoffivehopesModItems.ACTIVE_PHOENIX_MIRACULOUS.get())).displayItems((parameters, tabData) -> {
				tabData.accept(ThelegendoffivehopesModItems.ACTIVE_PHOENIX_MIRACULOUS.get());
			})

			.build());
}
