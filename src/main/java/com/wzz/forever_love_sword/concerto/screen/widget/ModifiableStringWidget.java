package com.wzz.forever_love_sword.concerto.screen.widget;

import net.minecraft.network.chat.Style;

import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.util.Mth;

public class ModifiableStringWidget extends AbstractWidget {
    private final Font textFont;
    private Component text;
    private Component hoverText;
    private Runnable onPress;

    public ModifiableStringWidget(int x, int y, int width, int height, Component text, Font font) {
        super(x, y, width, height, text);
        this.textFont = font;
        this.text = text;
        this.hoverText = text.copy().withStyle(Style.EMPTY.withUnderlined(true));
    }

    public ModifiableStringWidget(int x, int y, int width, int height, Component text, Runnable onPress, Font font) {
        this(x, y, width, height, text, font);
        this.onPress = onPress;
    }

    @Override
    public void renderWidget(GuiGraphics context, int mouseX, int mouseY, float delta) {
        Component displayText = this.isHovered() ? this.hoverText : this.text;
        context.drawString(this.textFont, displayText, this.getX(), this.getY(), 16777215 | Mth.ceil(this.alpha * 255.0F) << 24);
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        if (this.onPress != null) {
            this.onPress.run();
        }
    }

    public void setText(Component text) {
        this.text = text;
        this.hoverText = text.copy().withStyle(Style.EMPTY.withUnderlined(true));
        this.setWidth(this.textFont.width(text));
    }

    @Override
    public void updateWidgetNarration(NarrationElementOutput output) {
        this.defaultButtonNarrationText(output);
    }
}
