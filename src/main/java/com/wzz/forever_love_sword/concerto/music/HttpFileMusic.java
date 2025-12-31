package com.wzz.forever_love_sword.concerto.music;

import com.wzz.forever_love_sword.concerto.api.CacheableMusic;
import com.wzz.forever_love_sword.concerto.api.JsonParser;
import com.wzz.forever_love_sword.concerto.api.MusicJsonParsers;
import com.wzz.forever_love_sword.concerto.api.MusicSourceNotFoundException;
import com.wzz.forever_love_sword.concerto.enums.Sources;
import com.wzz.forever_love_sword.concerto.http.HttpURLInputStream;
import com.wzz.forever_love_sword.concerto.music.meta.music.TimelessMusicMetaData;
import com.wzz.forever_love_sword.concerto.util.FileUtil;
import com.wzz.forever_love_sword.concerto.util.HttpUtil;
import com.wzz.forever_love_sword.concerto.util.TextUtil;

import java.io.InputStream;
import java.net.URI;

public class HttpFileMusic extends PathFileMusic implements CacheableMusic {

    public HttpFileMusic(String rawPath) {
        super(rawPath);
    }

    @Override
    public InputStream getMusicSource() throws MusicSourceNotFoundException {
        try {
            return FileUtil.createBuffered(new HttpURLInputStream(URI.create(this.getRawPath()).toURL()));
        } catch (Exception e) {
            throw new MusicSourceNotFoundException(e);
        }
    }

    @Override
    public void load() {
        this.setMusicMeta(new TimelessMusicMetaData(
                TextUtil.getTranslatable("concerto.unknown"), this.getRawPath(),
                Sources.INTERNET.getName().getString()
        ));
        super.load();
    }

    @Override
    public JsonParser<Music> getJsonParser() {
        return MusicJsonParsers.HTTP_FILE;
    }

    @Override
    public String getSuffix() {
        String suffix = HttpUtil.getSuffix(URI.create(this.getRawPath()).getPath());
        return suffix.contains("/") ? "mp3" : suffix;
    }

    @Override
    public Music getMusic() {
        return this;
    }
}
