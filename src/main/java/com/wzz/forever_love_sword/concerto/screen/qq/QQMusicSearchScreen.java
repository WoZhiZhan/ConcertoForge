package com.wzz.forever_love_sword.concerto.screen.qq;

import net.minecraft.network.chat.Component;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import org.lwjgl.glfw.GLFW;
import com.wzz.forever_love_sword.concerto.ConcertoClient;
import com.wzz.forever_love_sword.concerto.api.WithMetaData;
import com.wzz.forever_love_sword.concerto.enums.SearchType;
import com.wzz.forever_love_sword.concerto.http.qq.QQMusicApiClient;
import com.wzz.forever_love_sword.concerto.music.Music;
import com.wzz.forever_love_sword.concerto.music.list.QQMusicPlaylist;
import com.wzz.forever_love_sword.concerto.music.list.Playlist;
import com.wzz.forever_love_sword.concerto.player.MusicPlayer;
import com.wzz.forever_love_sword.concerto.screen.MusicInfoScreen;
import com.wzz.forever_love_sword.concerto.screen.PageScreen;
import com.wzz.forever_love_sword.concerto.screen.PlaylistPreviewScreen;
import com.wzz.forever_love_sword.concerto.screen.widget.ConcertoListWidget;
import com.wzz.forever_love_sword.concerto.screen.widget.MetadataListWidget;
import com.wzz.forever_love_sword.concerto.util.ConcertoRunner;

import java.util.HashMap;
import java.util.Map;

public class QQMusicSearchScreen extends PageScreen {
    public static String DEFAULT_KEYWORD = "";
    private MetadataListWidget<Music> musicList;
    private MetadataListWidget<QQMusicPlaylist> playlistList;
    private MetadataListWidget<QQMusicPlaylist> albumList;
    private Map<SearchType, ConcertoListWidget<?>> listWidgetsMap = new HashMap<>();
    protected EditBox searchBox;
    private Button infoButton;
    private SearchType searchType = SearchType.MUSIC;

    private <T extends WithMetaData> MetadataListWidget<T> initListsWidget() {
        MetadataListWidget<T> widget =  new MetadataListWidget<>(this.width, this.height, 38, this.height - 35, 18) {
            @Override
            public void onDoubleClicked(ConcertoListWidget<T>.Entry entry) {
                try {
                    switch (QQMusicSearchScreen.this.searchType) {
                        case MUSIC: {
                            MusicPlayer.INSTANCE.addMusicHere((Music) entry.item, true);
                            break;
                        }
                        case PLAYLIST, ALBUM: {
                            Minecraft.getInstance().setScreen(new PlaylistPreviewScreen((Playlist) entry.item, QQMusicSearchScreen.this));
                            break;
                        }
                    }
                } catch (ClassCastException e) {
                    ConcertoClient.LOGGER.error(e.getMessage());
                }
            }
        };
        // widget.setRenderBackground(false);
        // widget.setRenderHorizontalShadows(false);
        return widget;
    }

    public QQMusicSearchScreen(Screen parent) {
        super(Component.translatable("concerto.screen.search.qq"), parent);
    }

    private void search(String keyword, int page) {
        DEFAULT_KEYWORD = keyword;
        if (keyword.isEmpty()) return;
        ConcertoRunner.run(() -> {
            switch (this.searchType) {
                case MUSIC -> this.musicList.reset(QQMusicApiClient.INSTANCE.searchMusic(keyword, page), null);
                case PLAYLIST -> this.playlistList.reset(QQMusicApiClient.INSTANCE.searchPlaylist(keyword, page), null);
                case ALBUM -> this.albumList.reset(QQMusicApiClient.INSTANCE.searchAlbum(keyword, page), null);
            }
            this.listWidgetsMap.get(this.searchType).setScrollAmount(0);
        });
    }

    private void toggleSearch() {
        this.page = 0;
        this.search(this.searchBox.getValue(), 0);
    }

    private void updateSearchType(SearchType type) {
        try {
            this.removeWidget(this.listWidgetsMap.get(this.searchType));
        } catch (NullPointerException ignored) {}
        this.addRenderableWidget(this.listWidgetsMap.get(type));
        this.searchType = type;
        this.infoButton.active = type == SearchType.MUSIC;
        this.toggleSearch();
    }

    @Override
    public void onPageTurned(int page) {
        this.search(this.searchBox.getValue(), page);
    }

    @Override
    public void init() {
        super.init();
        this.musicList = this.initListsWidget();
        this.playlistList = this.initListsWidget();
        this.albumList = this.initListsWidget();

        this.listWidgetsMap = Map.of(
                SearchType.MUSIC, this.musicList,
                SearchType.PLAYLIST, this.playlistList,
                SearchType.ALBUM, this.albumList
        );

        this.searchBox = new EditBox(this.font, this.width / 2 - 155, 17, 200, 20,
                this.searchBox, Component.translatable("concerto.screen.search"));
        this.addRenderableWidget(this.searchBox);
        this.addRenderableWidget(this.searchBox);
        this.searchBox.setValue(DEFAULT_KEYWORD);

        this.infoButton = Button.builder(Component.translatable("concerto.screen.info"), button -> {
            ConcertoListWidget<Music>.Entry entry = this.musicList.getSelected();
            if (entry != null) {
                Minecraft.getInstance().setScreen(new MusicInfoScreen(entry.item, this));
            }
        }).bounds(this.width / 2 + 120, this.height - 30, 50, 20).build();
        this.addRenderableWidget(this.infoButton);

        this.updateSearchType(this.searchType);

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.search"),
                button -> this.toggleSearch()).bounds(this.width / 2 + 50, 17, 52, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.translatable("concerto.search_type").append(": ").append(this.searchType.getName()),
                button -> {
                    SearchType[] types = SearchType.values();
                    int nextIndex = (this.searchType.ordinal() + 1) % types.length;
                    this.updateSearchType(types[nextIndex]);
                    button.setMessage(Component.translatable("concerto.search_type").append(": ").append(types[nextIndex].getName()));
                }
        ).bounds(this.width / 2 + 105, 17, 65, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.play"), button -> {
            switch (this.searchType) {
                case MUSIC: {
                    ConcertoListWidget<Music>.Entry entry = this.musicList.getSelected();
                    if (entry != null) {
                        MusicPlayer.INSTANCE.addMusicHere(entry.item, true);
                    }
                }
                case PLAYLIST: {
                    ConcertoListWidget<QQMusicPlaylist>.Entry entry = this.playlistList.getSelected();
                    if (entry != null) {
                        Minecraft.getInstance().setScreen(new PlaylistPreviewScreen(entry.item, this));
                    }
                }
                case ALBUM: {
                    ConcertoListWidget<QQMusicPlaylist>.Entry entry = this.albumList.getSelected();
                    if (entry != null) {
                        Minecraft.getInstance().setScreen(new PlaylistPreviewScreen(entry.item, this));
                    }
                }
            }
        }).bounds(this.width / 2 + 65, this.height - 30, 50, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.add"), button -> {
            switch (this.searchType) {
                case MUSIC: {
                    ConcertoListWidget<Music>.Entry entry = this.musicList.getSelected();
                    if (entry != null) {
                        MusicPlayer.INSTANCE.addMusic(entry.item);
                    }
                }
                case PLAYLIST: {
                    ConcertoListWidget<QQMusicPlaylist>.Entry entry = this.playlistList.getSelected();
                    if (entry != null) {
                        MusicPlayer.INSTANCE.addMusic(() -> entry.item.getList(), () -> {});
                    }
                }
                case ALBUM: {
                    ConcertoListWidget<QQMusicPlaylist>.Entry entry = this.albumList.getSelected();
                    if (entry != null) {
                        MusicPlayer.INSTANCE.addMusic(() -> entry.item.getList(), () -> {});
                    }
                }
            }
        }).bounds(this.width / 2 + 10, this.height - 30, 50, 20).build());
    }

    @Override
    public void render(GuiGraphics matrices, int mouseX, int mouseY, float delta) {
        super.render(matrices, mouseX, mouseY, delta);
        try {
            switch (this.searchType) {
                case PLAYLIST -> this.playlistList.render(matrices, mouseX, mouseY, delta);
                case MUSIC -> this.musicList.render(matrices, mouseX, mouseY, delta);
                case ALBUM -> this.albumList.render(matrices, mouseX, mouseY, delta);
            }
        } catch (IndexOutOfBoundsException e) {
            ConcertoClient.LOGGER.error(e.getMessage());
        }
        this.searchBox.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (super.keyPressed(keyCode, scanCode, modifiers)) {
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_ENTER && this.searchBox.isFocused()) {
            this.toggleSearch();
            return true;
        }
        return this.searchBox.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        return this.searchBox.charTyped(chr, modifiers);
    }
}
