package com.wzz.forever_love_sword.concerto.screen.qq;

import net.minecraft.network.chat.Component;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import com.wzz.forever_love_sword.concerto.api.WithMetaData;
import com.wzz.forever_love_sword.concerto.http.qq.QQMusicApiClient;
import com.wzz.forever_love_sword.concerto.music.list.Playlist;
import com.wzz.forever_love_sword.concerto.music.list.QQMusicPlaylist;
import com.wzz.forever_love_sword.concerto.screen.PageScreen;
import com.wzz.forever_love_sword.concerto.screen.PlaylistPreviewScreen;
import com.wzz.forever_love_sword.concerto.screen.widget.ConcertoListWidget;
import com.wzz.forever_love_sword.concerto.screen.widget.MetadataListWidget;
import com.wzz.forever_love_sword.concerto.util.ConcertoRunner;

public class QQMusicUserScreen extends PageScreen {
    private MetadataListWidget<QQMusicPlaylist> playlistList;

    private <T extends WithMetaData> MetadataListWidget<T> initWidget() {
        MetadataListWidget<T> widget =  new MetadataListWidget<>(this.width, 0, 15, this.height - 35, 18) {
            @Override
            public void onDoubleClicked(ConcertoListWidget<T>.Entry entry) {
                Minecraft.getInstance().setScreen(new PlaylistPreviewScreen((Playlist) entry.item, QQMusicUserScreen.this));
            }
        };
        // widget.setRenderBackground(false);
        // widget.setRenderHorizontalShadows(false);
        return widget;
    }

    public QQMusicUserScreen(Screen parent) {
        super(Component.translatable("concerto.screen.user"), parent);
    }

    @Override
    public void onPageTurned(int page) {
        ConcertoRunner.run(() -> {
            QQMusicApiClient.LOCAL_USER.updateLoginStatus();
            this.playlistList.reset(QQMusicApiClient.LOCAL_USER.getUserPlaylists(), null);
        });
    }

    private boolean loggedIn() {
        return QQMusicApiClient.LOCAL_USER.loggedIn;
    }

    @Override
    public void init() {
        super.init();
        if (!this.loggedIn()) {
            Minecraft.getInstance().setScreen(new QQMusicLoginScreens(null));
        }
        this.playlistList = this.initWidget();

        this.onPageTurned(0);
        this.addRenderableWidget(this.playlistList);
        this.addRenderableWidget(this.playlistList);

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.play"), button -> {
            ConcertoListWidget<QQMusicPlaylist>.Entry entry = this.playlistList.getSelected();
            if (entry != null) {
                Minecraft.getInstance().setScreen(new PlaylistPreviewScreen(entry.item, this));
            }
        }).bounds(this.width / 2 + 65, this.height - 30, 50, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.logout"), button -> {
            QQMusicApiClient.LOCAL_USER.logout();
            Minecraft.getInstance().setScreen(new QQMusicLoginScreens(this));
        }).bounds(this.width / 2 + 120, this.height - 30, 50, 20).build());
    }

    @Override
    public void render(GuiGraphics matrices, int mouseX, int mouseY, float delta) {
        super.render(matrices, mouseX, mouseY, delta);
        if (!this.loggedIn()) {
            matrices.drawCenteredString(this.font, Component.translatable("concerto.screen.qq.not_login"),
                    this.width / 2, this.height / 2, 0xffffffff);
        }
    }

}
