package com.wzz.forever_love_sword.concerto.api;

import com.wzz.forever_love_sword.concerto.music.meta.MetaData;

public interface WithMetaData {

    MetaData getMeta();

    boolean isMetaLoaded();
}
