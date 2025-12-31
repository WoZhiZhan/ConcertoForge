package com.wzz.forever_love_sword.concerto.music.parser;

import com.google.gson.JsonObject;
import com.wzz.forever_love_sword.concerto.api.JsonParser;
import com.wzz.forever_love_sword.concerto.enums.Sources;
import com.wzz.forever_love_sword.concerto.music.QQMusic;

public class QQMusicJsonParser implements JsonParser<QQMusic> {
    @Override
    public QQMusic fromJson(JsonObject object) {
        return object.has("media") ?
                new QQMusic(object.get("mid").getAsString(), object.get("media").getAsString()) :
                new QQMusic(object.get("mid").getAsString());
    }

    @Override
    public JsonObject toJson(JsonObject object, QQMusic music) {
        object.addProperty("mid", music.mid);
        object.addProperty("media", music.mediaMid);
        return object;
    }

    @Override
    public String name() {
        return Sources.QQ_MUSIC.asString();
    }
}
