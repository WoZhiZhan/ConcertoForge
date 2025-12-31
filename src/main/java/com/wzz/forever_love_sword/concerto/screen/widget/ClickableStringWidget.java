package com.wzz.forever_love_sword.concerto.screen.widget;

import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.StringWidget;

/**
 * 可点击的文本Widget
 * Forge的StringWidget不支持onClick，这个类添加了点击支持
 */
public class ClickableStringWidget extends StringWidget {
    private Runnable clickAction;

    public ClickableStringWidget(int x, int y, int width, int height, Component message, Font font) {
        super(x, y, width, height, message, font);
    }

    /**
     * 设置点击回调
     */
    public ClickableStringWidget onClick(Runnable action) {
        this.clickAction = action;
        return this;
    }

    @Override
    public void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        super.updateWidgetNarration(narrationElementOutput);
    }

    @Override
    public void onClick(double mouseX, double mouseY) {
        if (this.clickAction != null) {
            this.clickAction.run();
        }
    }

    @Override
    public ClickableStringWidget setColor(int color) {
        super.setColor(color);
        return this;
    }
}
