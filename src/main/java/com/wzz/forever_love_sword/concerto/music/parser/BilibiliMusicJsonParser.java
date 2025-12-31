package com.wzz.forever_love_sword.concerto.music.parser;

import com.google.gson.JsonObject;
import com.wzz.forever_love_sword.concerto.api.JsonParser;
import com.wzz.forever_love_sword.concerto.enums.Sources;
import com.wzz.forever_love_sword.concerto.music.BilibiliMusic;

public class BilibiliMusicJsonParser implements JsonParser<BilibiliMusic> {
    @Override
    public BilibiliMusic fromJson(JsonObject object) {
        return new BilibiliMusic(object.get("bvid").getAsString());
    }

    @Override
    public JsonObject toJson(JsonObject object, BilibiliMusic music) {
        object.addProperty("bvid", music.getBvid());
        return object;
    }

    @Override
    public String name() {
        return Sources.BILIBILI.asString();
    }
}
