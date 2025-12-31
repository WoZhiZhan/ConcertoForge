package com.wzz.forever_love_sword.concerto.music.list;

import com.wzz.forever_love_sword.concerto.api.LazyLoadable;
import com.wzz.forever_love_sword.concerto.api.WithMetaData;
import com.wzz.forever_love_sword.concerto.music.Music;
import com.wzz.forever_love_sword.concerto.music.meta.music.list.PlaylistMetaData;
import com.wzz.forever_love_sword.concerto.util.Pair;

import java.util.ArrayList;

public abstract class Playlist implements LazyLoadable, WithMetaData {

    protected ArrayList<Music> list = new ArrayList<>();

    protected PlaylistMetaData meta;

    protected boolean loaded = false, isAlbum;

    public Playlist(boolean isAlbum) {
        this.isAlbum = isAlbum;
    }

    public Playlist(ArrayList<Music> list, PlaylistMetaData meta, boolean isAlbum) {
        this(isAlbum);
        this.list = list;
        this.meta = meta;
        this.loaded = true;
    }

    public Playlist(Pair<ArrayList<Music>, PlaylistMetaData> pair, boolean isAlbum) {
        this(pair.getFirst(), pair.getSecond(), isAlbum);
    }

    public boolean isLoaded() {
        return this.loaded;
    }

    public boolean isMetaLoaded() {
        return this.loaded;
    }

    public boolean isAlbum() {
        return this.isAlbum;
    }

    abstract Pair<ArrayList<Music>, PlaylistMetaData> loadData();

    public void load() {
        if (this.loaded) return;
        Pair<ArrayList<Music>, PlaylistMetaData> data = this.loadData();
        this.list = data.getFirst();
        this.meta = data.getSecond();
        this.loaded = true;
    }

    public ArrayList<Music> getList() {
        if (!this.isLoaded()) this.load();
        return this.list;
    }

    public PlaylistMetaData getMeta() {
        if (!this.isLoaded()) this.load();
        return this.meta;
    }
}
