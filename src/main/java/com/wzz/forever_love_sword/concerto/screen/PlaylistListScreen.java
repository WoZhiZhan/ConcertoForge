package com.wzz.forever_love_sword.concerto.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import com.wzz.forever_love_sword.concerto.music.list.Playlist;
import com.wzz.forever_love_sword.concerto.screen.widget.ConcertoListWidget;
import com.wzz.forever_love_sword.concerto.screen.widget.MetadataListWidget;

import java.util.List;

public class PlaylistListScreen extends ConcertoScreen {
    private final List<Playlist> playlists;
    private MetadataListWidget<Playlist> playlistList;

    public PlaylistListScreen(Component title, Screen parent, List<Playlist> playlists) {
        super(title, parent);
        this.playlists = playlists;
    }

    @Override
    public void init() {
        super.init();
        this.playlistList = new MetadataListWidget<>(this.width, 0, 15, this.height - 35, 18) {
            @Override
            public void onDoubleClicked(ConcertoListWidget<Playlist>.Entry entry) {
                Minecraft.getInstance().setScreen(new PlaylistPreviewScreen(entry.item, PlaylistListScreen.this));
            }
        };
        // this.playlistList.setRenderBackground(false);
        // this.playlistList.setRenderHorizontalShadows(false);
        this.playlistList.reset(this.playlists, null, "");

        this.addRenderableWidget(this.playlistList);
        this.addRenderableWidget(this.playlistList);

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.play"), button -> {
            ConcertoListWidget<Playlist>.Entry entry = this.playlistList.getSelected();
            if (entry != null) {
                Minecraft.getInstance().setScreen(new PlaylistPreviewScreen(entry.item, this));
            }
        }).bounds(20, this.height - 30, 60, 20).build());
    }

}
