package net.mcreator.thelegendoffivehopes.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.awt.Color;
import org.apache.commons.codec.language.bm.PhoneticEngine;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = "thelegendoffivehopes", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CustomTooltipHandler {
    
    // ============================================================
    // ========== НАСТРОЙКИ - МЕНЯЙ ЗДЕСЬ ПОД СЕБЯ ================
    // ============================================================
    
    /**
     * РАЗМЕР ПАТТЕРНА (тайла)
     * Укажи размер своей текстуры паттерна в пикселях.
     * Например: 16, 32, 64
     * Твоя текстура паттерна должна быть квадратной (например 16x16)
     */
    private static final int PATTERN_TILE_SIZE = 32;
    
    /**
     * РАЗМЕР УГЛА РАМКИ (для 9-секционной рамки)
     * Сколько пикселей от угла не растягивается.
     * Обычно 4, 8 или 16. Зависит от твоей текстуры рамки.
     */
    private static final int FRAME_CORNER_SIZE = 8;
    
    /**
     * РАЗМЕР ТЕКСТУРЫ РАМКИ
     * Размер твоего файла рамки в пикселях (должен быть степенью двойки).
     * Например: 64, 128, 256
     */
    private static final int FRAME_TEXTURE_SIZE = 64;
    
    /**
     * ОТСТУП ТЕКСТА ОТ РАМКИ
     * Расстояние от текста до рамки в пикселях.
     * Чем больше - тем шире рамка вокруг текста.
     */
    private static final int TEXT_PADDING = 6;
    
    /**
     * ТОЛЩИНА РАМКИ (для сдвига паттерна)
     * На сколько пикселей отступить паттерн от края, чтобы не наезжать на рамку.
     * Если рамка толщиной 1 пиксель - ставь 1.
     */
    private static final int BORDER_WIDTH = 1;
    
    /**
     * СДВИГ ВСЕГО ТУЛТИПА ПО X
     * Положительное число - сдвиг вправо.
     * Отрицательное - влево.
     */
    private static final int TOOLTIP_OFFSET_X = 15;
    
    /**
     * СДВИГ ВСЕГО ТУЛТИПА ПО Y
     * Положительное число - сдвиг вниз.
     * Отрицательное - вверх.
     */
    private static final int TOOLTIP_OFFSET_Y = -8;
    
    /**
     * СДВИГ ТЕКСТА ОТНОСИТЕЛЬНО ТУЛТИПА ПО X
     * Положительное - текст правее.
     * Отрицательное - левее.
     */
    private static final int TEXT_OFFSET_X = 0;
    
    /**
     * СДВИГ ТЕКСТА ОТНОСИТЕЛЬНО ТУЛТИПА ПО Y
     * Положительное - текст ниже.
     * Отрицательное - текст выше.
     * Например, -3 приподнимет текст на 3 пикселя.
     */
    private static final int TEXT_OFFSET_Y = -2;
    
    // ============================================================
    // ========== НАСТРОЙКИ ЦВЕТА НАЗВАНИЯ ПРЕДМЕТА ===============
    // ============================================================
    
    /**
     * ВКЛЮЧИТЬ/ВЫКЛЮЧИТЬ ЦВЕТНУЮ ПЕРВУЮ СТРОКУ
     * true - название предмета будет цветным
     * false - название останется как в ванилле (белое или цвет редкости)
     */
    private static final boolean ENABLE_CUSTOM_NAME_COLOR = true;
    
    /**
     * ЦВЕТ НАЗВАНИЯ ДЛЯ ТЕГА: cobra_tooltip
     * new Color(КРАСНЫЙ, ЗЕЛЕНЫЙ, СИНИЙ) от 0 до 255
     * Примеры:
     * new Color(255, 80, 80)   - красный
     * new Color(255, 215, 0)  - золотой
     * new Color(255, 165, 0)  - оранжевый
     * new Color(100, 200, 255) - голубой
     * new Color(255, 192, 203) - розовый
     */
    private static final Color COBRA_NAME_COLOR = new Color(232, 211, 142);
    private static final Color EGYPT_GUARDIAN_NAME_COLOR = new Color(168, 116, 80);  
    private static final Color PHOENIX_NAME_COLOR = new Color(249, 107, 55);
    
    
    // ========== ТЕКСТУРЫ ДЛЯ ТЕГА: cobra_tooltip ==========
    private static final ResourceLocation COBRA_PATTERN = 
        new ResourceLocation("thelegendoffivehopes", "textures/gui/cobra_tooltip.png");
    private static final ResourceLocation COBRA_FRAME = 
        new ResourceLocation("thelegendoffivehopes", "textures/gui/cobra_frame.png");
    // ========== ТЕКСТУРЫ ДЛЯ ТЕГА: egypt_guardian_tooltip ==========
    private static final ResourceLocation EGYPT_GUARDIAN_PATTERN = 
        new ResourceLocation("thelegendoffivehopes", "textures/gui/egypt_guardian_tooltip.png");
    private static final ResourceLocation EGYPT_GUARDIAN_FRAME = 
        new ResourceLocation("thelegendoffivehopes", "textures/gui/egypt_guardian_frame.png");
    // ========== ТЕКСТУРЫ ДЛЯ ТЕГА: phoenix_tooltip ==========
    private static final ResourceLocation PHOENIX_PATTERN = 
        new ResourceLocation("thelegendoffivehopes", "textures/gui/phoenix_tooltip.png");
    private static final ResourceLocation PHOENIX_FRAME = 
        new ResourceLocation("thelegendoffivehopes", "textures/gui/phoenix_frame.png");
        
    
    // ============================================================
    // ========== КОД ДАЛЬШЕ НЕ ТРОГАТЬ (если не уверен) ==========
    // ============================================================
    
    private static ItemStack currentTooltipStack = ItemStack.EMPTY;
    
    @SubscribeEvent
    public static void onGatherComponents(RenderTooltipEvent.GatherComponents event) {
        currentTooltipStack = event.getItemStack();
    }
    
    @SubscribeEvent
    public static void onTooltipRender(RenderTooltipEvent.Pre event) {
        TooltipTextures textures = getTexturesForItem(currentTooltipStack);
        
        if (textures != null) {
            event.setCanceled(true);
            renderTooltipWithPatternAndFrame(event.getGraphics(), event.getX(), event.getY(),
                                              event.getComponents(), textures, currentTooltipStack);
        }
        
        currentTooltipStack = ItemStack.EMPTY;
    }
    
    private static class TooltipTextures {
        final ResourceLocation pattern;
        final ResourceLocation frame;
        
        TooltipTextures(ResourceLocation pattern, ResourceLocation frame) {
            this.pattern = pattern;
            this.frame = frame;
        }
    }
    
    // Получаем цвет названия для предмета по его тегу
    private static Color getNameColorForItem(ItemStack stack) {
        if (stack.isEmpty()) return null;
        if (!ENABLE_CUSTOM_NAME_COLOR) return null;
        
        var tags = stack.getTags().toList();
        
        for (var tag : tags) {
            String path = tag.location().toString();
            
            if (path.equals("forge:cobra_tooltip")) {
                return COBRA_NAME_COLOR;
            }
            if (path.equals("forge:egypt_guardian_tooltip")) {
                return EGYPT_GUARDIAN_NAME_COLOR;
            }
            if (path.equals("forge:phoenix_tooltip")) {
                return PHOENIX_NAME_COLOR;
            }
        }
        
        return null;
    }
    
    private static TooltipTextures getTexturesForItem(ItemStack stack) {
        if (stack.isEmpty()) return null;
        
        var tags = stack.getTags().toList();
        
        for (var tag : tags) {
            String path = tag.location().toString();
            
            if (path.equals("forge:cobra_tooltip")) {
                return new TooltipTextures(COBRA_PATTERN, COBRA_FRAME);
            }
            if (path.equals("forge:egypt_guardian_tooltip")) {
                return new TooltipTextures(EGYPT_GUARDIAN_PATTERN, EGYPT_GUARDIAN_FRAME); 
            }
            if (path.equals("forge:phoenix_tooltip")) {
                return new TooltipTextures(PHOENIX_PATTERN, PHOENIX_FRAME);
            }
        }
        
        return null;
    }
    
    private static void renderTooltipWithPatternAndFrame(GuiGraphics graphics, int x, int y,
                                                          java.util.List<net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent> components,
                                                          TooltipTextures textures, ItemStack stack) {
        if (components.isEmpty()) return;
        
        // Применяем сдвиг тултипа
        int tooltipX = x + TOOLTIP_OFFSET_X;
        int tooltipY = y + TOOLTIP_OFFSET_Y;
        
        var poseStack = graphics.pose();
        Font font = Minecraft.getInstance().font;
        
        // Получаем цвет названия для этого предмета
        Color nameColor = getNameColorForItem(stack);
        
        // Вычисляем размеры текста
        int textWidth = 0;
        for (var component : components) {
            int w = component.getWidth(font);
            if (w > textWidth) textWidth = w;
        }
        
        int textHeight = components.size() * 12;
        
        // Размеры всего тултипа с отступами
        int totalWidth = textWidth + TEXT_PADDING * 2;
        int totalHeight = textHeight + TEXT_PADDING * 2;
        
        // Позиция фона (рамки и паттерна)
        int bgX = tooltipX - TEXT_PADDING;
        int bgY = tooltipY - TEXT_PADDING;
        
        // Поднимаем тултип выше предметов в инвентаре
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        poseStack.pushPose();
        poseStack.translate(0, 0, 400);
        
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        
        // ========== СЛОЙ 1: ПАТТЕРН (тайлинг) ==========
        int innerX = bgX + BORDER_WIDTH;
        int innerY = bgY + BORDER_WIDTH;
        int innerWidth = totalWidth - BORDER_WIDTH * 2;
        int innerHeight = totalHeight - BORDER_WIDTH * 2;
        
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, textures.pattern);
        
        for (int tileX = innerX; tileX < innerX + innerWidth; tileX += PATTERN_TILE_SIZE) {
            for (int tileY = innerY; tileY < innerY + innerHeight; tileY += PATTERN_TILE_SIZE) {
                int w = Math.min(PATTERN_TILE_SIZE, innerX + innerWidth - tileX);
                int h = Math.min(PATTERN_TILE_SIZE, innerY + innerHeight - tileY);
                graphics.blit(textures.pattern, tileX, tileY,
                              0, 0, w, h, PATTERN_TILE_SIZE, PATTERN_TILE_SIZE);
            }
        }
        
        // ========== СЛОЙ 2: РАМКА (9-секционная) ==========
        RenderSystem.setShaderTexture(0, textures.frame);
        
        int edgeSize = FRAME_TEXTURE_SIZE - FRAME_CORNER_SIZE;
        
        // Углы
        graphics.blit(textures.frame, bgX, bgY,
                      0, 0, FRAME_CORNER_SIZE, FRAME_CORNER_SIZE,
                      FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE);
        graphics.blit(textures.frame, bgX + totalWidth - FRAME_CORNER_SIZE, bgY,
                      edgeSize, 0, FRAME_CORNER_SIZE, FRAME_CORNER_SIZE,
                      FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE);
        graphics.blit(textures.frame, bgX, bgY + totalHeight - FRAME_CORNER_SIZE,
                      0, edgeSize, FRAME_CORNER_SIZE, FRAME_CORNER_SIZE,
                      FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE);
        graphics.blit(textures.frame, bgX + totalWidth - FRAME_CORNER_SIZE, bgY + totalHeight - FRAME_CORNER_SIZE,
                      edgeSize, edgeSize, FRAME_CORNER_SIZE, FRAME_CORNER_SIZE,
                      FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE);
        
        // Границы
        graphics.blit(textures.frame, bgX + FRAME_CORNER_SIZE, bgY,
                      totalWidth - FRAME_CORNER_SIZE * 2, FRAME_CORNER_SIZE,
                      FRAME_CORNER_SIZE, 0, FRAME_TEXTURE_SIZE - FRAME_CORNER_SIZE * 2, FRAME_CORNER_SIZE,
                      FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE);
        graphics.blit(textures.frame, bgX + FRAME_CORNER_SIZE, bgY + totalHeight - FRAME_CORNER_SIZE,
                      totalWidth - FRAME_CORNER_SIZE * 2, FRAME_CORNER_SIZE,
                      FRAME_CORNER_SIZE, edgeSize, FRAME_TEXTURE_SIZE - FRAME_CORNER_SIZE * 2, FRAME_CORNER_SIZE,
                      FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE);
        graphics.blit(textures.frame, bgX, bgY + FRAME_CORNER_SIZE,
                      FRAME_CORNER_SIZE, totalHeight - FRAME_CORNER_SIZE * 2,
                      0, FRAME_CORNER_SIZE, FRAME_CORNER_SIZE, FRAME_TEXTURE_SIZE - FRAME_CORNER_SIZE * 2,
                      FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE);
        graphics.blit(textures.frame, bgX + totalWidth - FRAME_CORNER_SIZE, bgY + FRAME_CORNER_SIZE,
                      FRAME_CORNER_SIZE, totalHeight - FRAME_CORNER_SIZE * 2,
                      edgeSize, FRAME_CORNER_SIZE, FRAME_CORNER_SIZE, FRAME_TEXTURE_SIZE - FRAME_CORNER_SIZE * 2,
                      FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE);
        
        // Центр рамки (прозрачный)
        graphics.blit(textures.frame, bgX + FRAME_CORNER_SIZE, bgY + FRAME_CORNER_SIZE,
                      totalWidth - FRAME_CORNER_SIZE * 2, totalHeight - FRAME_CORNER_SIZE * 2,
                      FRAME_CORNER_SIZE, FRAME_CORNER_SIZE, 
                      FRAME_TEXTURE_SIZE - FRAME_CORNER_SIZE * 2, 
                      FRAME_TEXTURE_SIZE - FRAME_CORNER_SIZE * 2,
                      FRAME_TEXTURE_SIZE, FRAME_TEXTURE_SIZE);
        
        RenderSystem.disableBlend();
        
        // ========== СЛОЙ 3: ТЕКСТ (с цветным названием) ==========
        int textX = tooltipX + TEXT_OFFSET_X;
        int textY = tooltipY + TEXT_OFFSET_Y;
        
        for (int i = 0; i < components.size(); i++) {
            var component = components.get(i);
            
            if (i == 0 && nameColor != null) {
                // Первая строка - название предмета
                // Удаляем символы форматирования § (цвета, жирный, курсив и т.д.)
                String rawName = stack.getDisplayName().getString();
                String cleanName = rawName.replaceAll("§[0-9a-fk-or]          ", "");
                graphics.drawString(font, cleanName, textX, textY, nameColor.getRGB(), true);
            } else {
                // Остальные строки - рисуем стандартно
                component.renderText(font, textX, textY,
                                     poseStack.last().pose(), graphics.bufferSource());
            }
            
            textY += component.getHeight();
        }
        
        poseStack.popPose();
        RenderSystem.depthMask(false);
    }
}