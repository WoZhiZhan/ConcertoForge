package com.wzz.forever_love_sword.concerto.screen;

import net.minecraft.network.chat.Component;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.*;
import net.minecraft.network.chat.CommonComponents;
import com.wzz.forever_love_sword.concerto.util.ConcertoOptions;

public class ConcertoOptionsScreen extends ConcertoScreen {
    // OptionListWidget在Forge中不存在，暂时移除
    // TODO: 实现自定义选项列表

    public ConcertoOptionsScreen(Screen parent) {
        super(Component.translatable("concerto.screen.options"), parent);
    }

    @Override
    public void init() {
        super.init();
        
        // TODO: 添加选项列表
        // this.buttonList = new ContainerObjectSelectionList(...);
        // this.buttonList.addAll(ConcertoOptions.INSTANCE.getOptions());
        // this.addRenderableWidget(this.buttonList);
        
        Button resetButton = Button.builder(Component.translatable("concerto.reset"), button -> {
            if (this.minecraft != null) {
                this.minecraft.setScreen(new ConfirmScreen(confirmed -> {
                    if (confirmed) {
                        ConcertoOptions.INSTANCE.resetOptions();
                    }
                    this.minecraft.setScreen(new ConcertoOptionsScreen(this.getParent()));
                }, this.title, Component.translatable("concerto.reset_confirm")));
            }
        }).bounds(this.width / 2 - 155, this.height - 26, 150, 20).build();
        this.addRenderableWidget(resetButton);
        
        Button doneButton = Button.builder(
                CommonComponents.GUI_DONE, button -> this.onClose()
        ).bounds(this.width / 2 + 5, this.height - 26, 150, 20).build();
        this.addRenderableWidget(doneButton);
    }

    @Override
    public void removed() {
        ConcertoOptions.INSTANCE.saveOptions();
    }

    @Override
    public void render(GuiGraphics matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);
        super.render(matrices, mouseX, mouseY, delta);
        InGameHudRenderer.render(matrices, mouseX, mouseY, delta);
    }
}
