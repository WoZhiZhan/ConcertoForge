package com.wzz.forever_love_sword.concerto.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.Util;
import com.wzz.forever_love_sword.concerto.ConcertoClient;
import com.wzz.forever_love_sword.concerto.config.PresetPlaylistsConfig;
import com.wzz.forever_love_sword.concerto.screen.kugou.KuGouMusicIndexScreen;
import com.wzz.forever_love_sword.concerto.screen.netease.NeteaseCloudIndexScreen;
import com.wzz.forever_love_sword.concerto.screen.qq.QQMusicIndexScreen;

public class ConcertoIndexScreen extends ConcertoScreen {

    public ConcertoIndexScreen(Screen parent) {
        super(Component.translatable("concerto.screen.index"), parent);
    }

    @Override
    public void init() {
        super.init();
        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.general_list"),
                button -> Minecraft.getInstance().setScreen(new GeneralPlaylistScreen(this))
        ).bounds(this.width / 2 - 120, 20, 115, 20).build());

        // MusicAuditionScreen已删除 - 网络功能
        // MusicConfirmationScreen已删除 - 网络功能

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.index.163"),
                button -> Minecraft.getInstance().setScreen(new NeteaseCloudIndexScreen(this))
        ).bounds(this.width / 2 - 120, 50, 115, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.index.qq"),
                button -> Minecraft.getInstance().setScreen(new QQMusicIndexScreen(this))
        ).bounds(this.width / 2 - 120, 80, 115, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.index.kugou"),
                button -> Minecraft.getInstance().setScreen(new KuGouMusicIndexScreen(this))
        ).bounds(this.width / 2 - 120, 110, 115, 20).build());

        // PresetRadiosScreen已删除 - 服务器功能

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.add"),
                button -> Minecraft.getInstance().setScreen(new AddMusicScreen(this)))
            .bounds(this.width / 2 + 5, 20, 115, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.local_playlists"),
            button -> Minecraft.getInstance().setScreen(new PlaylistListScreen(
                Component.translatable("concerto.screen.local_playlists"), this, PresetPlaylistsConfig.LOCAL_PLAYLISTS.getRadios()))
        ).bounds(this.width / 2 + 5, 50, 115, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.report_bugs"),
                button -> Util.getPlatform().openUri("https://github.com/GregTaoo/Concerto/issues")
        ).bounds(this.width / 2 + 5, 80, 115, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.options"),
                button -> Minecraft.getInstance().setScreen(new ConcertoOptionsScreen(this))
        ).bounds(this.width / 2 + 5, 110, 115, 20).build());

        // 网络房间功能已删除
    }

    @Override
    public void render(net.minecraft.client.gui.GuiGraphics context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        InGameHudRenderer.render(context, mouseX, mouseY, delta);
    }
}
