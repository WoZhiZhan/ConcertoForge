package com.wzz.forever_love_sword.concerto.screen;

import net.minecraft.network.chat.Style;

import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.MultiLineTextWidget;
import net.minecraft.ChatFormatting;
import com.wzz.forever_love_sword.concerto.screen.widget.ClickableStringWidget;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class ConcertoScreen extends Screen {
    private final Screen parent;
    private MultiLineTextWidget message;

    public ConcertoScreen(Component title, Screen parent) {
        super(Component.literal(title.getString()).withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_AQUA)));
        this.parent = parent;
    }

    public void displayAlert(Component text) {
        if (this.message != null) {
            this.message.setMessage(text);
            this.message.visible = true;
            CompletableFuture.delayedExecutor(5, TimeUnit.SECONDS).execute(() -> {
                if (this.message != null) {
                    this.message.setMessage(Component.empty());
                    this.message.visible = false;
                }
            });
        }
    }

    @Override
    public void init() {
        super.init();

        if (!(this instanceof AcknowledgmentScreen)) {
            Component text = Component.translatable("concerto.donate");
            int width = this.font.width(text);
            this.addRenderableWidget(
                    new ClickableStringWidget(this.width - 5 - width, this.height - 5 - this.font.lineHeight, width,
                            this.font.lineHeight,
                            text, this.font)
                            .setColor(0xFFFFFF)
                            .onClick(() -> this.minecraft.setScreen(new AcknowledgmentScreen(this)))
            );
        }

        this.message = this.addRenderableWidget(new MultiLineTextWidget(
                Component.empty(), this.font));
        this.message.setMaxWidth(this.width);
        this.message.visible = false;
        this.repositionElements();
    }

    @Override
    public void repositionElements() {
        if (this.message != null) {
            this.message.setMaxWidth(this.width);
            this.message.setPosition(this.width / 2 - this.message.getWidth() / 2,
                    this.height / 2 - this.font.lineHeight / 2);
        }
    }

    protected Screen getParent() {
        return this.parent;
    }

    @Override
    public void onClose() {
        super.onClose();
        if (this.minecraft != null) {
            this.minecraft.setScreen(this.parent);
        }
    }

    @Override
    public void render(GuiGraphics matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);
        super.render(matrices, mouseX, mouseY, delta);
        matrices.drawCenteredString(this.font, this.title, this.width / 2, 5, 0xffffffff);
        if (this.message != null) {
            this.message.render(matrices, mouseX, mouseY, delta);
        }
    }
}
