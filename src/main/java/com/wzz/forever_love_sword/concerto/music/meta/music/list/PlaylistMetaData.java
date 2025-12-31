package com.wzz.forever_love_sword.concerto.music.meta.music.list;

import com.wzz.forever_love_sword.concerto.music.meta.MetaData;

public record PlaylistMetaData(String author, String title, String createTime, String description) implements MetaData {
    public static PlaylistMetaData EMPTY = new PlaylistMetaData("", "", "", "");
}
