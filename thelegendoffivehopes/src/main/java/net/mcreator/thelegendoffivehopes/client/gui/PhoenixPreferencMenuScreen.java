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

import net.mcreator.thelegendoffivehopes.world.inventory.PhoenixPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.network.PhoenixPreferencMenuButtonMessage;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class PhoenixPreferencMenuScreen extends AbstractContainerScreen<PhoenixPreferencMenuMenu> {
	private final static HashMap<String, Object> guistate = PhoenixPreferencMenuMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	Button button_back;
	ImageButton imagebutton_fox_button1;
	ImageButton imagebutton_fox_button11;
	ImageButton imagebutton_fox_button12;
	ImageButton imagebutton_fox_button13;
	ImageButton imagebutton_fox_button14;

	public PhoenixPreferencMenuScreen(PhoenixPreferencMenuMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 166;
	}

	private static final ResourceLocation texture = new ResourceLocation("thelegendoffivehopes:textures/screens/phoenix_preferenc_menu.png");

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
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_preferenc_menu.label_camo"), -12, 7, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_preferenc_menu.label_suits"), -14, 33, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_preferenc_menu.label_weapon"), -16, 59, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_preferenc_menu.label_particle"), -21, 87, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_preferenc_menu.label_sounds"), -17, 113, -4248576, false);
	}

	@Override
	public void init() {
		super.init();
		button_back = Button.builder(Component.translatable("gui.thelegendoffivehopes.phoenix_preferenc_menu.button_back"), e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixPreferencMenuButtonMessage(0, x, y, z));
				PhoenixPreferencMenuButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + -26, this.topPos + 141, 46, 20).build();
		guistate.put("button:button_back", button_back);
		this.addRenderableWidget(button_back);
		imagebutton_fox_button1 = new ImageButton(this.leftPos + -31, this.topPos + 2, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button1.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixPreferencMenuButtonMessage(1, x, y, z));
				PhoenixPreferencMenuButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button1", imagebutton_fox_button1);
		this.addRenderableWidget(imagebutton_fox_button1);
		imagebutton_fox_button11 = new ImageButton(this.leftPos + -31, this.topPos + 28, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button11.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixPreferencMenuButtonMessage(2, x, y, z));
				PhoenixPreferencMenuButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button11", imagebutton_fox_button11);
		this.addRenderableWidget(imagebutton_fox_button11);
		imagebutton_fox_button12 = new ImageButton(this.leftPos + -31, this.topPos + 54, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button12.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixPreferencMenuButtonMessage(3, x, y, z));
				PhoenixPreferencMenuButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button12", imagebutton_fox_button12);
		this.addRenderableWidget(imagebutton_fox_button12);
		imagebutton_fox_button13 = new ImageButton(this.leftPos + -31, this.topPos + 82, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button13.png"), 60, 40, e -> {
		});
		guistate.put("button:imagebutton_fox_button13", imagebutton_fox_button13);
		this.addRenderableWidget(imagebutton_fox_button13);
		imagebutton_fox_button14 = new ImageButton(this.leftPos + -32, this.topPos + 109, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button14.png"), 60, 40, e -> {
		});
		guistate.put("button:imagebutton_fox_button14", imagebutton_fox_button14);
		this.addRenderableWidget(imagebutton_fox_button14);
	}
}
