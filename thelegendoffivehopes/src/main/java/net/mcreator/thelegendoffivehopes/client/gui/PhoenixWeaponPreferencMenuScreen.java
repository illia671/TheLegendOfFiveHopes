package net.mcreator.thelegendoffivehopes.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.thelegendoffivehopes.world.inventory.PhoenixWeaponPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.network.PhoenixWeaponPreferencMenuButtonMessage;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class PhoenixWeaponPreferencMenuScreen extends AbstractContainerScreen<PhoenixWeaponPreferencMenuMenu> {
	private final static HashMap<String, Object> guistate = PhoenixWeaponPreferencMenuMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	Button button_back;
	ImageButton imagebutton_phoenix_weapon_empty_button;
	ImageButton imagebutton_phoenix_weapon_empty_button1;
	ImageButton imagebutton_phoenix_weapon_empty_button2;
	ImageButton imagebutton_phoenix_weapon_empty_button3;

	public PhoenixWeaponPreferencMenuScreen(PhoenixWeaponPreferencMenuMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 166;
	}

	private static final ResourceLocation texture = new ResourceLocation("thelegendoffivehopes:textures/screens/phoenix_weapon_preferenc_menu.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenix_menu.png"), this.leftPos + -78, this.topPos + -5, 0, 0, 155, 166, 155, 166);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixweapon1preferenc.png"), this.leftPos + -59, this.topPos + -1, 0, 0, 56, 43, 56, 43);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixweapon2preferenc.png"), this.leftPos + 1, this.topPos + -1, 0, 0, 56, 43, 56, 43);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixweapon3preferenc.png"), this.leftPos + -59, this.topPos + 47, 0, 0, 56, 43, 56, 43);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixweapon4preferenc.png"), this.leftPos + 1, this.topPos + 47, 0, 0, 56, 43, 56, 43);

		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.thelegendoffivehopes.phoenix_weapon_preferenc_menu.button_back"), e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixWeaponPreferencMenuButtonMessage(0, x, y, z));
				PhoenixWeaponPreferencMenuButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + -25, this.topPos + 139, 46, 20).build();
		guistate.put("button:button_back", button_back);
		this.addRenderableWidget(button_back);
		imagebutton_phoenix_weapon_empty_button = new ImageButton(this.leftPos + -59, this.topPos + -2, 56, 43, 0, 0, 43, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_weapon_empty_button.png"), 56, 86, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixWeaponPreferencMenuButtonMessage(1, x, y, z));
				PhoenixWeaponPreferencMenuButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_weapon_empty_button", imagebutton_phoenix_weapon_empty_button);
		this.addRenderableWidget(imagebutton_phoenix_weapon_empty_button);
		imagebutton_phoenix_weapon_empty_button1 = new ImageButton(this.leftPos + 1, this.topPos + -2, 56, 43, 0, 0, 43, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_weapon_empty_button1.png"), 56, 86, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixWeaponPreferencMenuButtonMessage(2, x, y, z));
				PhoenixWeaponPreferencMenuButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_weapon_empty_button1", imagebutton_phoenix_weapon_empty_button1);
		this.addRenderableWidget(imagebutton_phoenix_weapon_empty_button1);
		imagebutton_phoenix_weapon_empty_button2 = new ImageButton(this.leftPos + -59, this.topPos + 47, 56, 43, 0, 0, 43, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_weapon_empty_button2.png"), 56, 86,
				e -> {
					if (true) {
						ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixWeaponPreferencMenuButtonMessage(3, x, y, z));
						PhoenixWeaponPreferencMenuButtonMessage.handleButtonAction(entity, 3, x, y, z);
					}
				});
		guistate.put("button:imagebutton_phoenix_weapon_empty_button2", imagebutton_phoenix_weapon_empty_button2);
		this.addRenderableWidget(imagebutton_phoenix_weapon_empty_button2);
		imagebutton_phoenix_weapon_empty_button3 = new ImageButton(this.leftPos + 1, this.topPos + 47, 56, 43, 0, 0, 43, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_weapon_empty_button3.png"), 56, 86, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixWeaponPreferencMenuButtonMessage(4, x, y, z));
				PhoenixWeaponPreferencMenuButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_weapon_empty_button3", imagebutton_phoenix_weapon_empty_button3);
		this.addRenderableWidget(imagebutton_phoenix_weapon_empty_button3);
	}
}
