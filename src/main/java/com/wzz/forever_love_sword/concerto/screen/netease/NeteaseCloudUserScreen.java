package com.wzz.forever_love_sword.concerto.screen.netease;

import net.minecraft.network.chat.Component;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import com.wzz.forever_love_sword.concerto.api.WithMetaData;
import com.wzz.forever_love_sword.concerto.http.netease.NeteaseCloudApiClient;
import com.wzz.forever_love_sword.concerto.music.list.NeteaseCloudPlaylist;
import com.wzz.forever_love_sword.concerto.music.list.Playlist;
import com.wzz.forever_love_sword.concerto.screen.PageScreen;
import com.wzz.forever_love_sword.concerto.screen.PlaylistPreviewScreen;
import com.wzz.forever_love_sword.concerto.screen.widget.ConcertoListWidget;
import com.wzz.forever_love_sword.concerto.screen.widget.MetadataListWidget;
import com.wzz.forever_love_sword.concerto.util.ConcertoRunner;

import java.util.concurrent.CompletableFuture;

public class NeteaseCloudUserScreen extends PageScreen {
    private MetadataListWidget<NeteaseCloudPlaylist> playlistList;

    private <T extends WithMetaData> MetadataListWidget<T> initWidget() {
        MetadataListWidget<T> widget =  new MetadataListWidget<>(this.width, 0, 15, this.height - 35, 18) {
            @Override
            public void onDoubleClicked(ConcertoListWidget<T>.Entry entry) {
                Minecraft.getInstance().setScreen(new PlaylistPreviewScreen((Playlist) entry.item, NeteaseCloudUserScreen.this));
            }
        };
        // widget.setRenderBackground(false);
        // widget.setRenderHorizontalShadows(false);
        return widget;
    }

    public NeteaseCloudUserScreen(Screen parent) {
        super(Component.translatable("concerto.screen.user"), parent);
    }

    @Override
    public void onPageTurned(int page) {
        ConcertoRunner.run(() -> {
            if (NeteaseCloudApiClient.LOCAL_USER.updateLoginStatus()) {
                this.playlistList.reset(NeteaseCloudApiClient.LOCAL_USER.getUserPlaylists(page), null);
            }
        });
    }

    private boolean loggedIn() {
        return NeteaseCloudApiClient.LOCAL_USER.loggedIn;
    }

    @Override
    public void init() {
        super.init();
        if (!this.loggedIn()) {
            Minecraft.getInstance().setScreen(new NeteaseCloudLoginScreens(null));
        }
        this.playlistList = this.initWidget();

        this.onPageTurned(0);
        this.addRenderableWidget(this.playlistList);
        this.addRenderableWidget(this.playlistList);

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.daily_recommendation"),
                button -> CompletableFuture.supplyAsync(
                        () -> NeteaseCloudApiClient.INSTANCE.getDailyRecommendation()
                ).thenAccept(playlist -> Minecraft.getInstance().execute(
                        () -> Minecraft.getInstance().setScreen(new PlaylistPreviewScreen(playlist, this)))
                )).bounds(this.width / 2 + 10, this.height - 30, 50, 20).build()
        );

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.play"), button -> {
            ConcertoListWidget<NeteaseCloudPlaylist>.Entry entry = this.playlistList.getSelected();
            if (entry != null) {
                Minecraft.getInstance().setScreen(new PlaylistPreviewScreen(entry.item, this));
            }
        }).bounds(this.width / 2 + 65, this.height - 30, 50, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.logout"), button -> {
            if (this.loggedIn()) {
                NeteaseCloudApiClient.LOCAL_USER.logout();
            }
            Minecraft.getInstance().setScreen(new NeteaseCloudLoginScreens(this));
        }).bounds(this.width / 2 + 120, this.height - 30, 50, 20).build());
    }

    @Override
    public void render(GuiGraphics matrices, int mouseX, int mouseY, float delta) {
        super.render(matrices, mouseX, mouseY, delta);
        if (!this.loggedIn()) {
            matrices.drawCenteredString(this.font, Component.translatable("concerto.screen.163.not_login"),
                    this.width / 2, this.height / 2, 0xffffffff);
        }
    }

}
