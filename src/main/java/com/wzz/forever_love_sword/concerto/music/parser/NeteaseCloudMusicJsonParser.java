package com.wzz.forever_love_sword.concerto.music.parser;

import com.google.gson.JsonObject;
import com.wzz.forever_love_sword.concerto.api.JsonParser;
import com.wzz.forever_love_sword.concerto.enums.Sources;
import com.wzz.forever_love_sword.concerto.music.NeteaseCloudMusic;

public class NeteaseCloudMusicJsonParser implements JsonParser<NeteaseCloudMusic> {
    @Override
    public NeteaseCloudMusic fromJson(JsonObject object) {
        return new NeteaseCloudMusic(object.get("id").getAsString(),
                NeteaseCloudMusic.Level.valueOf(object.get("level").getAsString()));
    }

    @Override
    public JsonObject toJson(JsonObject object, NeteaseCloudMusic music) {
        object.addProperty("id", music.getId());
        object.addProperty("level", music.getLevel().toString());
        return object;
    }

    @Override
    public String name() {
        return Sources.NETEASE_CLOUD.asString();
    }
}
