package com.wzz.forever_love_sword.concerto.music.meta.music;

import com.wzz.forever_love_sword.concerto.api.JsonParsable;
import com.wzz.forever_love_sword.concerto.music.MusicTimestamp;
import com.wzz.forever_love_sword.concerto.music.meta.MetaData;

public interface MusicMetaData extends JsonParsable<MusicMetaData>, MetaData {

    String getSource();

    MusicTimestamp getDuration();

    String headPictureUrl();

    @Override
    default String createTime() {
        return "Unknown";
    }

    @Override
    default String description() {
        return "Unknown";
    }

    default String asString() {
        MusicTimestamp timestamp = this.getDuration();
        return this.title() + " | " + this.author() + " | " + this.getSource()
                + "\n%s" + (timestamp == null ? "" : " ".repeat(30) + this.getDuration().toShortString());
    }

}
