package com.wzz.forever_love_sword.concerto.music.list;

import com.wzz.forever_love_sword.concerto.music.Music;
import com.wzz.forever_love_sword.concerto.music.meta.music.list.PlaylistMetaData;
import com.wzz.forever_love_sword.concerto.util.Pair;

import java.util.ArrayList;

public class FixedPlaylist extends Playlist {

    public FixedPlaylist(ArrayList<Music> list, PlaylistMetaData meta, boolean isAlbum) {
        super(list, meta, isAlbum);
    }

    @Override
    public boolean isLoaded() {
        this.loaded = true;
        return true;
    }

    @Override
    public void load() {
        this.loaded = true;
    }

    @Override
    Pair<ArrayList<Music>, PlaylistMetaData> loadData() {
        return null;
    }
}
