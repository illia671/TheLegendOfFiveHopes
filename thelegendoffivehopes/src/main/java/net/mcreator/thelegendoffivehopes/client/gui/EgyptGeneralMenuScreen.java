package net.mcreator.thelegendoffivehopes.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.thelegendoffivehopes.world.inventory.EgyptGeneralMenuMenu;
import net.mcreator.thelegendoffivehopes.network.EgyptGeneralMenuButtonMessage;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class EgyptGeneralMenuScreen extends AbstractContainerScreen<EgyptGeneralMenuMenu> {
	private final static HashMap<String, Object> guistate = EgyptGeneralMenuMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	ImageButton imagebutton_phoenix_big_logo_paint;

	public EgyptGeneralMenuScreen(EgyptGeneralMenuMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 166;
	}

	private static final ResourceLocation texture = new ResourceLocation("thelegendoffivehopes:textures/screens/egypt_general_menu.png");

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

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/egyptmodmenu.png"), this.leftPos + -104, this.topPos + -29, 0, 0, 205, 217, 205, 217);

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
		imagebutton_phoenix_big_logo_paint = new ImageButton(this.leftPos + -16, this.topPos + 62, 32, 32, 0, 0, 32, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_phoenix_big_logo_paint.png"), 32, 64, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new EgyptGeneralMenuButtonMessage(0, x, y, z));
				EgyptGeneralMenuButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		});
		guistate.put("button:imagebutton_phoenix_big_logo_paint", imagebutton_phoenix_big_logo_paint);
		this.addRenderableWidget(imagebutton_phoenix_big_logo_paint);
	}
}
