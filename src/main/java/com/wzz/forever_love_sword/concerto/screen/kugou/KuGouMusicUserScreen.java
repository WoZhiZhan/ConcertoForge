package com.wzz.forever_love_sword.concerto.screen.kugou;

import net.minecraft.network.chat.Component;

import com.google.gson.JsonElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import com.wzz.forever_love_sword.concerto.api.WithMetaData;
import com.wzz.forever_love_sword.concerto.config.ClientConfig;
import com.wzz.forever_love_sword.concerto.http.kugou.KuGouMusicApiClient;
import com.wzz.forever_love_sword.concerto.music.list.KuGouMusicPlaylist;
import com.wzz.forever_love_sword.concerto.music.list.Playlist;
import com.wzz.forever_love_sword.concerto.screen.PageScreen;
import com.wzz.forever_love_sword.concerto.screen.PlaylistPreviewScreen;
import com.wzz.forever_love_sword.concerto.screen.widget.ConcertoListWidget;
import com.wzz.forever_love_sword.concerto.screen.widget.MetadataListWidget;
import com.wzz.forever_love_sword.concerto.util.ConcertoRunner;

import java.util.concurrent.CompletableFuture;

public class KuGouMusicUserScreen extends PageScreen {

    private MetadataListWidget<KuGouMusicPlaylist> playlistList;

    private <T extends WithMetaData> MetadataListWidget<T> initWidget() {
        MetadataListWidget<T> widget = new MetadataListWidget<>(this.width,0, 15, this.height - 35, 18) {
            @Override
            public void onDoubleClicked(ConcertoListWidget<T>.Entry entry) {
                Minecraft.getInstance().setScreen(new PlaylistPreviewScreen((Playlist) entry.item, KuGouMusicUserScreen.this));
            }
        };
        // widget.setRenderBackground(false);
        // widget.setRenderHorizontalShadows(false);
        return widget;
    }

    public KuGouMusicUserScreen(Screen parent) {
        super(Component.translatable("concerto.screen.user"), parent);
    }

    @Override
    public void onPageTurned(int page) {
        ConcertoRunner.run(() -> {
            if (KuGouMusicApiClient.LOCAL_USER.updateLoginStatus()) {
                this.playlistList.reset(KuGouMusicApiClient.LOCAL_USER.getUserPlaylists(page + 1), null);
            }
        });
    }

    private boolean loggedIn() {
        return KuGouMusicApiClient.LOCAL_USER.isLoggedIn();
    }

    @Override
    public void init() {
        super.init();
        if (!this.loggedIn()) {
            Minecraft.getInstance().setScreen(new KuGouMusicLoginScreen(null));
        }
        this.playlistList = this.initWidget();

        this.onPageTurned(0);
        this.addRenderableWidget(this.playlistList);
        this.addRenderableWidget(this.playlistList);

        if (ClientConfig.INSTANCE.options.kuGouMusicLite) {
            this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.daily_vip"),
                    button -> CompletableFuture.supplyAsync(
                            () -> KuGouMusicApiClient.INSTANCE.receiveVip()
                    ).thenAccept(jsonObject -> {
                        String text = jsonObject.map(object -> object.get("error_code"))
                                .map(JsonElement::getAsInt)
                                .map(code -> {
                                    switch (code) {
                                        case 0 -> {
                                            return "success";
                                        }
                                        case 131001 -> {
                                            return "duplicate";
                                        }
                                        default -> {
                                            return "failed";
                                        }
                                    }
                                })
                                .orElse("failed");

                        displayAlert(Component.translatable("concerto.screen.daily_vip." + text));
                    })).bounds(this.width / 2 - 10, this.height - 30, 70, 20).build()
            );
        }

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.play"), button -> {
            ConcertoListWidget<KuGouMusicPlaylist>.Entry entry = this.playlistList.getSelected();
            if (entry != null) {
                Minecraft.getInstance().setScreen(new PlaylistPreviewScreen(entry.item, this));
            }
        }).bounds(this.width / 2 + 65, this.height - 30, 50, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.logout"), button -> {
            if (this.loggedIn()) {
                KuGouMusicApiClient.LOCAL_USER.logout();
            }
            Minecraft.getInstance().setScreen(new KuGouMusicLoginScreen(this));
        }).bounds(this.width / 2 + 120, this.height - 30, 50, 20).build());
    }

    @Override
    public void render(GuiGraphics matrices, int mouseX, int mouseY, float delta) {
        super.render(matrices, mouseX, mouseY, delta);
        if (!this.loggedIn()) {
            matrices.drawCenteredString(this.font, Component.translatable("concerto.screen.kugou.not_login"),
                    this.width / 2, this.height / 2, 0xffffffff);
        }
    }
}
