package net.mcreator.thelegendoffivehopes.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.thelegendoffivehopes.world.inventory.PhoenixSuitsPreferencMenuMenu;
import net.mcreator.thelegendoffivehopes.procedures.PhoenixArmorrGUIProcedure;
import net.mcreator.thelegendoffivehopes.network.PhoenixSuitsPreferencMenuButtonMessage;
import net.mcreator.thelegendoffivehopes.ThelegendoffivehopesMod;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class PhoenixSuitsPreferencMenuScreen extends AbstractContainerScreen<PhoenixSuitsPreferencMenuMenu> {
	private final static HashMap<String, Object> guistate = PhoenixSuitsPreferencMenuMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	EditBox name;
	Button button_back;
	ImageButton imagebutton_fox_button1;
	ImageButton imagebutton_fox_button11;
	ImageButton imagebutton_fox_button12;
	ImageButton imagebutton_fox_button13;
	ImageButton imagebutton_fox_button14;
	ImageButton imagebutton_fox_button15;
	ImageButton imagebutton_fox_button16;
	ImageButton imagebutton_fox_button17;
	ImageButton imagebutton_fox_button18;
	ImageButton imagebutton_fox_button19;
	ImageButton imagebutton_fox_button110;
	ImageButton imagebutton_fox_button111;
	ImageButton imagebutton_fox_button112;
	ImageButton imagebutton_fox_button113;
	ImageButton imagebutton_fox_button114;

	public PhoenixSuitsPreferencMenuScreen(PhoenixSuitsPreferencMenuMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 0;
		this.imageHeight = 166;
	}

	private static final ResourceLocation texture = new ResourceLocation("thelegendoffivehopes:textures/screens/phoenix_suits_preferenc_menu.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		name.render(guiGraphics, mouseX, mouseY, partialTicks);
		if (PhoenixArmorrGUIProcedure.execute(world, entity) instanceof LivingEntity livingEntity) {
			InventoryScreen.renderEntityInInventoryFollowsAngle(guiGraphics, this.leftPos + 159, this.topPos + 100, 54, 0f + (float) Math.atan((this.leftPos + 159 - mouseX) / 40.0), (float) Math.atan((this.topPos + 51 - mouseY) / 40.0),
					livingEntity);
		}
		this.renderTooltip(guiGraphics, mouseX, mouseY);
		if (mouseX > leftPos + -49 && mouseX < leftPos + -25 && mouseY > topPos + 0 && mouseY < topPos + 24)
			guiGraphics.renderTooltip(font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.tooltip_made_by_thehunter"), mouseX, mouseY);
		if (mouseX > leftPos + -14 && mouseX < leftPos + 10 && mouseY > topPos + 0 && mouseY < topPos + 24)
			guiGraphics.renderTooltip(font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.tooltip_made_by_thehunter1"), mouseX, mouseY);
		if (mouseX > leftPos + -32 && mouseX < leftPos + -8 && mouseY > topPos + 0 && mouseY < topPos + 24)
			guiGraphics.renderTooltip(font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.tooltip_made_by_thehunter2"), mouseX, mouseY);
		if (mouseX > leftPos + 22 && mouseX < leftPos + 46 && mouseY > topPos + 0 && mouseY < topPos + 24)
			guiGraphics.renderTooltip(font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.tooltip_made_by_thehunter3"), mouseX, mouseY);
		if (mouseX > leftPos + 56 && mouseX < leftPos + 80 && mouseY > topPos + 0 && mouseY < topPos + 24)
			guiGraphics.renderTooltip(font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.tooltip_made_by_thehunter4"), mouseX, mouseY);
		if (mouseX > leftPos + 38 && mouseX < leftPos + 62 && mouseY > topPos + 0 && mouseY < topPos + 24)
			guiGraphics.renderTooltip(font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.tooltip_made_by_thehunter5"), mouseX, mouseY);
		if (mouseX > leftPos + -48 && mouseX < leftPos + -24 && mouseY > topPos + 29 && mouseY < topPos + 53)
			guiGraphics.renderTooltip(font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.tooltip_made_by_koliksbro"), mouseX, mouseY);
		if (mouseX > leftPos + -14 && mouseX < leftPos + 10 && mouseY > topPos + 29 && mouseY < topPos + 53)
			guiGraphics.renderTooltip(font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.tooltip_made_by_koliksbro1"), mouseX, mouseY);
		if (mouseX > leftPos + -32 && mouseX < leftPos + -8 && mouseY > topPos + 29 && mouseY < topPos + 53)
			guiGraphics.renderTooltip(font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.tooltip_made_by_koliksbro2"), mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenix_menu.png"), this.leftPos + -214, this.topPos + -6, 0, 0, 155, 166, 155, 166);

		guiGraphics.blit(new ResourceLocation("thelegendoffivehopes:textures/screens/phoenix_menu.png"), this.leftPos + -59, this.topPos + -6, 0, 0, 155, 166, 155, 166);

		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		if (name.isFocused())
			return name.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
		name.tick();
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_phenykurat"), -199, 7, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_delaksdele"), -125, 7, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_delaks_s6"), -196, 35, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_phendicare"), -127, 35, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_phenyla"), -191, 64, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_remantua"), -121, 64, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_lecrade"), -201, 92, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_montua"), -176, 99, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_missphenura"), -202, 125, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_lemonsua"), -120, 95, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_kellamuler"), -126, 123, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_ta"), -82, 131, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_fenixlord"), -41, 7, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_ladypyrus"), 28, 7, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_pherolo"), -37, 35, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_guardians"), -44, 125, -4248576, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.label_enter"), 147, 145, -4248576, false);
	}

	@Override
	public void init() {
		super.init();
		name = new EditBox(this.font, this.leftPos + 96, this.topPos + 120, 118, 18, Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.name")) {
			@Override
			public void insertText(String text) {
				super.insertText(text);
				if (getValue().isEmpty())
					setSuggestion(Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.name").getString());
				else
					setSuggestion(null);
			}

			@Override
			public void moveCursorTo(int pos) {
				super.moveCursorTo(pos);
				if (getValue().isEmpty())
					setSuggestion(Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.name").getString());
				else
					setSuggestion(null);
			}
		};
		name.setSuggestion(Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.name").getString());
		name.setMaxLength(32767);
		guistate.put("text:name", name);
		this.addWidget(this.name);
		button_back = Button.builder(Component.translatable("gui.thelegendoffivehopes.phoenix_suits_preferenc_menu.button_back"), e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(0, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + -214, this.topPos + 159, 46, 20).build();
		guistate.put("button:button_back", button_back);
		this.addRenderableWidget(button_back);
		imagebutton_fox_button1 = new ImageButton(this.leftPos + -203, this.topPos + 3, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button1.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(1, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button1", imagebutton_fox_button1);
		this.addRenderableWidget(imagebutton_fox_button1);
		imagebutton_fox_button11 = new ImageButton(this.leftPos + -130, this.topPos + 3, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button11.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(2, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 2, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button11", imagebutton_fox_button11);
		this.addRenderableWidget(imagebutton_fox_button11);
		imagebutton_fox_button12 = new ImageButton(this.leftPos + -203, this.topPos + 31, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button12.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(3, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 3, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button12", imagebutton_fox_button12);
		this.addRenderableWidget(imagebutton_fox_button12);
		imagebutton_fox_button13 = new ImageButton(this.leftPos + -130, this.topPos + 31, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button13.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(4, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 4, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button13", imagebutton_fox_button13);
		this.addRenderableWidget(imagebutton_fox_button13);
		imagebutton_fox_button14 = new ImageButton(this.leftPos + -203, this.topPos + 60, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button14.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(5, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 5, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button14", imagebutton_fox_button14);
		this.addRenderableWidget(imagebutton_fox_button14);
		imagebutton_fox_button15 = new ImageButton(this.leftPos + -130, this.topPos + 60, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button15.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(6, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 6, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button15", imagebutton_fox_button15);
		this.addRenderableWidget(imagebutton_fox_button15);
		imagebutton_fox_button16 = new ImageButton(this.leftPos + -203, this.topPos + 91, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button16.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(7, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 7, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button16", imagebutton_fox_button16);
		this.addRenderableWidget(imagebutton_fox_button16);
		imagebutton_fox_button17 = new ImageButton(this.leftPos + -130, this.topPos + 91, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button17.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(8, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 8, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button17", imagebutton_fox_button17);
		this.addRenderableWidget(imagebutton_fox_button17);
		imagebutton_fox_button18 = new ImageButton(this.leftPos + -203, this.topPos + 121, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button18.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(9, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 9, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button18", imagebutton_fox_button18);
		this.addRenderableWidget(imagebutton_fox_button18);
		imagebutton_fox_button19 = new ImageButton(this.leftPos + -130, this.topPos + 121, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button19.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(10, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 10, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button19", imagebutton_fox_button19);
		this.addRenderableWidget(imagebutton_fox_button19);
		imagebutton_fox_button110 = new ImageButton(this.leftPos + -49, this.topPos + 3, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button110.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(11, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 11, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button110", imagebutton_fox_button110);
		this.addRenderableWidget(imagebutton_fox_button110);
		imagebutton_fox_button111 = new ImageButton(this.leftPos + 22, this.topPos + 3, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button111.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(12, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 12, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button111", imagebutton_fox_button111);
		this.addRenderableWidget(imagebutton_fox_button111);
		imagebutton_fox_button112 = new ImageButton(this.leftPos + -49, this.topPos + 31, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button112.png"), 60, 40, e -> {
			if (true) {
				ThelegendoffivehopesMod.PACKET_HANDLER.sendToServer(new PhoenixSuitsPreferencMenuButtonMessage(13, x, y, z));
				PhoenixSuitsPreferencMenuButtonMessage.handleButtonAction(entity, 13, x, y, z);
			}
		});
		guistate.put("button:imagebutton_fox_button112", imagebutton_fox_button112);
		this.addRenderableWidget(imagebutton_fox_button112);
		imagebutton_fox_button113 = new ImageButton(this.leftPos + -49, this.topPos + 121, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button113.png"), 60, 40, e -> {
		});
		guistate.put("button:imagebutton_fox_button113", imagebutton_fox_button113);
		this.addRenderableWidget(imagebutton_fox_button113);
		imagebutton_fox_button114 = new ImageButton(this.leftPos + 129, this.topPos + 141, 60, 20, 0, 0, 20, new ResourceLocation("thelegendoffivehopes:textures/screens/atlas/imagebutton_fox_button114.png"), 60, 40, e -> {
		});
		guistate.put("button:imagebutton_fox_button114", imagebutton_fox_button114);
		this.addRenderableWidget(imagebutton_fox_button114);
	}
}
