package com.wzz.forever_love_sword.concerto.music.lyrics;

import net.minecraft.network.chat.Component;
import com.wzz.forever_love_sword.concerto.ConcertoClient;
import com.wzz.forever_love_sword.concerto.music.MusicTimestamp;
import com.wzz.forever_love_sword.concerto.util.MathUtil;
import com.wzz.forever_love_sword.concerto.util.Pair;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public abstract class Lyrics {

    private final ArrayList<Pair<MusicTimestamp, String>> lyricBody = new ArrayList<>();

    private int index = 0;

    public Component getCurrent(int delta) {
        if (this.index + delta < 0 || this.index + delta >= this.lyricBody.size()) {
            throw new UnsupportedOperationException("Out of bound");
        }
        return Component.literal(this.lyricBody.get(this.index + delta).getSecond());
    }

    public Component getCurrent() {
        return this.getCurrent(0);
    }

    public Component nextLine() {
        ++this.index;
        return this.getCurrent();
    }

    public Component stayOrNext(long timestamp) {
        if (this.index < this.lyricBody.size() - 1 &&
                timestamp >= this.lyricBody.get(this.index + 1).getFirst().asMilliseconds()) {
            return this.nextLine();
        } else {
            return this.getCurrent();
        }
    }

    public void addLine(MusicTimestamp timestamp, String line) {
        Collections.addAll(this.lyricBody, new Pair<>(timestamp, line));
    }

    // Override this function with this.addLine()
    public abstract void parse(String raw);

    public abstract String toString();

    public Lyrics load(String raw) {
        try {
            this.parse(raw);
        } catch (Exception e) {
            ConcertoClient.LOGGER.error("Error parsing lyric", e);
        }
        this.sortLines();
        return this;
    }

    public void sortLines() {
        this.lyricBody.sort((Comparator.comparing(Pair::getFirst)));
    }

    public Component startFrom(long timestamp) {
        this.index = MathUtil.lowerBound(this.lyricBody, Pair.of(MusicTimestamp.ofMilliseconds(timestamp), ""),
                (o1, o2) -> o2.getFirst().compareTo(o1.getFirst()));
        return this.getCurrent();
    }

    public ArrayList<Pair<MusicTimestamp, String>> getLyricBody() {
        return this.lyricBody;
    }

    public boolean isEmpty() {
        return this.getLyricBody().isEmpty();
    }
}
