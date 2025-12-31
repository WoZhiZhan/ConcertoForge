package com.wzz.forever_love_sword.concerto.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import com.wzz.forever_love_sword.concerto.api.MusicJsonParsers;
import com.wzz.forever_love_sword.concerto.music.LocalFileMusic;
import com.wzz.forever_love_sword.concerto.music.Music;
import com.wzz.forever_love_sword.concerto.api.UnsafeMusicException;
import com.wzz.forever_love_sword.concerto.music.list.Playlist;
import com.wzz.forever_love_sword.concerto.player.MusicPlayer;
import com.wzz.forever_love_sword.concerto.player.MusicPlayerHandler;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public abstract class ApplyDraggedFileScreen extends ConcertoScreen {

    public ApplyDraggedFileScreen(Component title, Screen parent) {
        super(title, parent);
    }
//
//    //     @Override
//    //     public void filesDragged(List<Path> paths) {
//        if (this.minecraft == null) return;
//        String message = paths.stream().map(Path::getFileName).map(Path::toString).collect(Collectors.joining(", "));
//        this.minecraft.setScreen(new ConfirmScreen(confirmed -> {
//            if (confirmed) {
//                AtomicInteger integer = new AtomicInteger(0);
//                MusicPlayer.INSTANCE.addMusic(() -> {
//                    ArrayList<Music> list = new ArrayList<>();
//                    paths.forEach(path -> {
//                        File file = path.toFile();
//                        try {
//                            if (file.isDirectory()) {
//                                list.addAll(LocalFileMusic.getMusicsInFolder(file));
//                            } else if (path.toString().toLowerCase().endsWith(".json")) {
//                                try (FileInputStream inputStream = new FileInputStream(file)) {
//                                    Playlist playlist = MusicJsonParsers.fromPlaylist(new String(inputStream.readAllBytes()));
//                                    if (playlist != null) list.addAll(playlist.getList());
//                                }
//                            } else {
//                                list.add(new LocalFileMusic(file.getAbsolutePath()));
//                            }
//                        } catch (IOException e) {
//                            this.displayAlert(Component.literal(e.getMessage()));
//                        } catch (UnsafeMusicException e) {
//                            this.displayAlert(Component.translatable("concerto.error.invalid_path"));
//                        }
//                    });
//                    integer.set(list.size());
//                    return list;
//                }, () -> {
//                    MusicPlayer.INSTANCE.skipTo(MusicPlayerHandler.INSTANCE.getMusicList().size() - integer.get());
//                    if (this instanceof GeneralPlaylistScreen screen) {
//                        screen.toggleSearch();
//                    }
//                });
//            }
//            this.minecraft.setScreen(this);
//        }, Component.translatable("concerto.drag_confirm"), Component.literal(message)));
//    }
//}
}
