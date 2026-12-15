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

import net.mcreator.thelegendoffivehopes.world.inventory.PheonixCamoPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.network.PheonixCamoPreferencMenuButtonMessage;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class PheonixCamoPreferencMenuScreen extends AbstractContainerScreen<PheonixCamoPreferencMenuMenu> {
	private final static HashMap<String, Object> guistate = PheonixCamoPreferencMenuMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	Button button_back;
	ImageButton imagebutton_phoenix_empty_button_camo;
	ImageButton imagebutton_phoenix_empty_button_camo1;
	ImageButton imagebutton_phoenix_empty_button_camo2;
	ImageButton imagebutton_phoenix_empty_button_camo3;
	ImageButton imagebutton_phoenix_empty_button_camo4;
	ImageButton imagebutton_phoenix_empty_button_camo5;
	ImageButton imagebutton_phoenix_empty_button_camo6;
	ImageButton imagebutton_phoenix_empty_button_camo7;
	ImageButton imagebutton_phoenix_empty_button_camo8;
	ImageButton imagebutton_phoenix_empty_button_camo9;

	public PheonixCamoPreferencMenuScreen(PheonixCamoPreferencMenuMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 166;
	}

	private static final ResourceLocation texture = new ResourceLocation("thelegendoffivehopes:textures/screens/pheonix_camo_preferenc_menu.png");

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

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixcamopreferenc0.png"), this.leftPos + -60, this.topPos + 4, 0, 0, 30, 20, 30, 20);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixcamopreferenc1.png"), this.leftPos + -17, this.topPos + 3, 0, 0, 32, 23, 32, 23);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixcamopreferenc2.png"), this.leftPos + 36, this.topPos + 2, 0, 0, 10, 20, 10, 20);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixcamopreferenc3.png"), this.leftPos + -55, this.topPos + 36, 0, 0, 20, 20, 20, 20);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixcamopreferenc4.png"), this.leftPos + -15, this.topPos + 35, 0, 0, 28, 20, 28, 20);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixcamopreferenc5.png"), this.leftPos + 27, this.topPos + 35, 0, 0, 25, 20, 25, 20);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixcamopreferenc6.png"), this.leftPos + -59, this.topPos + 68, 0, 0, 28, 20, 28, 20);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixcamopreferenc7.png"), this.leftPos + -20, this.topPos + 68, 0, 0, 37, 20, 37, 20);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixcamopreferenc8.png"), this.leftPos + 35, this.topPos + 68, 0, 0, 12, 27, 12, 27);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenixcamopreferenc9.png"), this.leftPos + -14, this.topPos + 97, 0, 0, 26, 24, 26, 24);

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
		button_back = Button.builder(Component.translatable("gui.thelegendoffivehopes.pheonix_camo_preferenc_menu.button_back"), e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(0, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + -25, this.topPos + 139, 46, 20).build();
		guistate.put("button:button_back", button_back);
		this.addRenderableWidget(button_back);
		imagebutton_phoenix_empty_button_camo = new ImageButton(this.leftPos + -60, this.topPos + 3, 30, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_empty_button_camo.png"), 30, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(1, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_empty_button_camo", imagebutton_phoenix_empty_button_camo);
		this.addRenderableWidget(imagebutton_phoenix_empty_button_camo);
		imagebutton_phoenix_empty_button_camo1 = new ImageButton(this.leftPos + -16, this.topPos + 4, 30, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_empty_button_camo1.png"), 30, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(2, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_empty_button_camo1", imagebutton_phoenix_empty_button_camo1);
		this.addRenderableWidget(imagebutton_phoenix_empty_button_camo1);
		imagebutton_phoenix_empty_button_camo2 = new ImageButton(this.leftPos + 26, this.topPos + 2, 30, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_empty_button_camo2.png"), 30, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(3, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_empty_button_camo2", imagebutton_phoenix_empty_button_camo2);
		this.addRenderableWidget(imagebutton_phoenix_empty_button_camo2);
		imagebutton_phoenix_empty_button_camo3 = new ImageButton(this.leftPos + -60, this.topPos + 36, 30, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_empty_button_camo3.png"), 30, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(4, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_empty_button_camo3", imagebutton_phoenix_empty_button_camo3);
		this.addRenderableWidget(imagebutton_phoenix_empty_button_camo3);
		imagebutton_phoenix_empty_button_camo4 = new ImageButton(this.leftPos + -16, this.topPos + 35, 30, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_empty_button_camo4.png"), 30, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(5, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_empty_button_camo4", imagebutton_phoenix_empty_button_camo4);
		this.addRenderableWidget(imagebutton_phoenix_empty_button_camo4);
		imagebutton_phoenix_empty_button_camo5 = new ImageButton(this.leftPos + 24, this.topPos + 35, 30, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_empty_button_camo5.png"), 30, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(6, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_empty_button_camo5", imagebutton_phoenix_empty_button_camo5);
		this.addRenderableWidget(imagebutton_phoenix_empty_button_camo5);
		imagebutton_phoenix_empty_button_camo6 = new ImageButton(this.leftPos + -60, this.topPos + 68, 30, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_empty_button_camo6.png"), 30, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(7, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_empty_button_camo6", imagebutton_phoenix_empty_button_camo6);
		this.addRenderableWidget(imagebutton_phoenix_empty_button_camo6);
		imagebutton_phoenix_empty_button_camo7 = new ImageButton(this.leftPos + -16, this.topPos + 68, 30, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_empty_button_camo7.png"), 30, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(8, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 8, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_empty_button_camo7", imagebutton_phoenix_empty_button_camo7);
		this.addRenderableWidget(imagebutton_phoenix_empty_button_camo7);
		imagebutton_phoenix_empty_button_camo8 = new ImageButton(this.leftPos + 26, this.topPos + 68, 30, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_empty_button_camo8.png"), 30, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(9, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 9, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_empty_button_camo8", imagebutton_phoenix_empty_button_camo8);
		this.addRenderableWidget(imagebutton_phoenix_empty_button_camo8);
		imagebutton_phoenix_empty_button_camo9 = new ImageButton(this.leftPos + -16, this.topPos + 97, 30, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_empty_button_camo9.png"), 30, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PheonixCamoPreferencMenuButtonMessage(10, x, y, z));
				PheonixCamoPreferencMenuButtonMessage.handleButtonAction(entity, 10, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_empty_button_camo9", imagebutton_phoenix_empty_button_camo9);
		this.addRenderableWidget(imagebutton_phoenix_empty_button_camo9);
	}
}
