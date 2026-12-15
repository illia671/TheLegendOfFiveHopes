
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.thelegendoffivehopes.init;

import org.lwjgl.glfw.GLFW;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.mcreator.thelegendoffivehopes.network.WeaponModeMessage;
import net.mcreator.thelegendoffivehopes.network.KwamyHideMessage;
import net.mcreator.thelegendoffivehopes.network.Action2Message;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class ThelegendoffivehopesModKeyMappings {
	public static final KeyMapping ACTION_1 = new KeyMapping("key.thelegendoffivehopes.action_1", GLFW.GLFW_KEY_X, "key.categories.misc");
	public static final KeyMapping ACTION_2 = new KeyMapping("key.thelegendoffivehopes.action_2", GLFW.GLFW_KEY_H, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new Action2Message(0, 0));
				Action2Message.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping DETRANSFORMATION = new KeyMapping("key.thelegendoffivehopes.detransformation", GLFW.GLFW_KEY_U, "key.categories.misc");
	public static final KeyMapping KWAMY_HIDE = new KeyMapping("key.thelegendoffivehopes.kwamy_hide", GLFW.GLFW_KEY_P, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new KwamyHideMessage(0, 0));
				KwamyHideMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping WEAPON_MODE = new KeyMapping("key.thelegendoffivehopes.weapon_mode", GLFW.GLFW_KEY_M, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new WeaponModeMessage(0, 0));
				WeaponModeMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(ACTION_1);
		event.register(ACTION_2);
		event.register(DETRANSFORMATION);
		event.register(KWAMY_HIDE);
		event.register(WEAPON_MODE);
	}

	@Mod.EventBusSubscriber({Dist.CLIENT})
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(TickEvent.ClientTickEvent event) {
			if (Minecraft.getInstance().screen == null) {
				ACTION_2.consumeClick();
				KWAMY_HIDE.consumeClick();
				WEAPON_MODE.consumeClick();
			}
		}
	}
}
