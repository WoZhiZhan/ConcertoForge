package com.wzz.forever_love_sword.concerto.music.meta.music;

import com.wzz.forever_love_sword.concerto.util.TextUtil;

public class UnknownMusicMeta extends TimelessMusicMetaData {

    public UnknownMusicMeta(String source) {
        super(TextUtil.getTranslatable("concerto.unknown"), TextUtil.getTranslatable("concerto.unknown"), source);
    }
}
