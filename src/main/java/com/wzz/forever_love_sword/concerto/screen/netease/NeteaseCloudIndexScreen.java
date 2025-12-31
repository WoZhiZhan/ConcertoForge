package com.wzz.forever_love_sword.concerto.screen.netease;

import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import com.wzz.forever_love_sword.concerto.http.netease.NeteaseCloudApiClient;
import com.wzz.forever_love_sword.concerto.screen.ConcertoScreen;
import com.wzz.forever_love_sword.concerto.screen.widget.URLImageWidget;
import com.wzz.forever_love_sword.concerto.util.ConcertoRunner;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public class NeteaseCloudIndexScreen extends ConcertoScreen {
    private URLImageWidget avatar;

    public NeteaseCloudIndexScreen(Screen parent) {
        super(Component.translatable("concerto.screen.index.163"), parent);
    }

    @Override
    public void init() {
        super.init();
        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.user"),
                button -> Minecraft.getInstance().setScreen(new NeteaseCloudUserScreen(this))
        ).bounds(this.width / 2 - 50, 40, 100, 20).build());
        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.search"),
                button -> Minecraft.getInstance().setScreen(new NeteaseCloudSearchScreen(this))
        ).bounds(this.width / 2 - 50, 65, 100, 20).build());

        URL avatarUrl;
        try {
            avatarUrl = (!this.loggedIn() || NeteaseCloudApiClient.LOCAL_USER.avatarUrl.isEmpty()) ? null :
                    URI.create(NeteaseCloudApiClient.LOCAL_USER.avatarUrl).toURL();
        } catch (MalformedURLException e) {
            avatarUrl = null;
        }
        this.avatar = new URLImageWidget(64, 64, this.width / 2 - 32, 110,
                avatarUrl == null ? null : avatarUrl.toString(), false);
        ConcertoRunner.run(() -> this.avatar.loadImage(true, true));
    }

    @Override
    public void onClose() {
        super.onClose();
        this.avatar.close();
    }

    private boolean loggedIn() {
        return NeteaseCloudApiClient.LOCAL_USER.loggedIn;
    }

    @Override
    public void render(GuiGraphics matrices, int mouseX, int mouseY, float delta) {
        super.render(matrices, mouseX, mouseY, delta);
        Component text = this.loggedIn() ? Component.translatable("concerto.screen.163.welcome", NeteaseCloudApiClient.LOCAL_USER.nickname) :
                Component.translatable("concerto.screen.163.not_login");
        matrices.drawCenteredString(this.font, text, this.width / 2, 90, 0xffffffff);
        this.avatar.render(matrices, mouseX, mouseY, delta);
    }
}
