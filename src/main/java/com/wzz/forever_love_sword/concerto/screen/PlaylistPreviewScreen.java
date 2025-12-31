package com.wzz.forever_love_sword.concerto.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import com.wzz.forever_love_sword.concerto.config.PresetPlaylistsConfig;
import com.wzz.forever_love_sword.concerto.music.Music;
import com.wzz.forever_love_sword.concerto.music.list.Playlist;
import com.wzz.forever_love_sword.concerto.player.MusicPlayer;
import com.wzz.forever_love_sword.concerto.player.MusicPlayerHandler;
import com.wzz.forever_love_sword.concerto.screen.widget.ConcertoListWidget;
import com.wzz.forever_love_sword.concerto.screen.widget.MetadataListWidget;
import com.wzz.forever_love_sword.concerto.util.ConcertoRunner;

public class PlaylistPreviewScreen extends ConcertoScreen {
    private final Playlist playlist;
    private MetadataListWidget<Music> widget;

    public PlaylistPreviewScreen(Playlist playlist, Screen parent) {
        super(Component.literal(Component.translatable("concerto." + (playlist.isAlbum() ? "album" : "playlist")).getString() +
                ": " + playlist.getMeta().title() + " - " + playlist.getMeta().author()), parent);
        this.playlist = playlist;
    }

    @Override
    public void init() {
        super.init();
        this.widget = new MetadataListWidget<>(this.width, 0, 18, this.height - 35, 18) {
            @Override
            public void onDoubleClicked(ConcertoListWidget<Music>.Entry entry) {
                MusicPlayer.INSTANCE.addMusicHere(entry.item, true);
            }
        };
        // this.widget.setRenderBackground(false);
        // this.widget.setRenderHorizontalShadows(false);
        this.addRenderableWidget(this.widget);
        ConcertoRunner.run(() -> this.widget.reset(this.playlist.getList(), null));

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.playlist.add"), button ->
            MusicPlayer.INSTANCE.addMusic(this.playlist.getList(), () ->
                    MusicPlayer.INSTANCE.skipTo(MusicPlayerHandler.INSTANCE.getMusicList().size() - this.playlist.getList().size())
        )).bounds(20, this.height - 30, 60, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.play"), button -> {
            ConcertoListWidget<Music>.Entry entry = this.widget.getSelected();
            if (entry != null) {
                MusicPlayer.INSTANCE.addMusicHere(entry.item, true);
            }
        }).bounds(85, this.height - 30, 60, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.add"), button -> {
            ConcertoListWidget<Music>.Entry entry = this.widget.getSelected();
            if (entry != null) {
                MusicPlayer.INSTANCE.addMusic(entry.item);
            }
        }).bounds(150, this.height - 30, 60, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.info"), button -> {
            ConcertoListWidget<Music>.Entry entry = this.widget.getSelected();
            if (entry != null) {
                Minecraft.getInstance().setScreen(new MusicInfoScreen(entry.item, this));
            }
        }).bounds(215, this.height - 30, 60, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.playlist.export"), button -> {
            Component text = PresetPlaylistsConfig.saveToLocalPlaylists(this.playlist) ? Component.translatable("concerto.playlist.export.success") :
                    Component.translatable("concerto.playlist.export.fail");
            this.displayAlert(text);
        }).bounds(280, this.height - 30, 60, 20).build());
    }

    @Override
    public void render(GuiGraphics matrices, int mouseX, int mouseY, float delta) {
        super.render(matrices, mouseX, mouseY, delta);
        matrices.drawCenteredString(this.font, this.title, this.width / 2, 5, 0xffffffff);
        this.widget.render(matrices, mouseX, mouseY, delta);
    }
}
