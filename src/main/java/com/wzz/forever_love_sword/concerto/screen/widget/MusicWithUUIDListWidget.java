package com.wzz.forever_love_sword.concerto.screen.widget;

import net.minecraft.network.chat.Component;
import com.wzz.forever_love_sword.concerto.music.Music;
import com.wzz.forever_love_sword.concerto.music.meta.music.MusicMetaData;
import com.wzz.forever_love_sword.concerto.util.Pair;

import java.util.UUID;

public class MusicWithUUIDListWidget extends ConcertoListWidget<Pair<Music, UUID>> {

    public MusicWithUUIDListWidget(int width, int height, int top, int bottom, int itemHeight) {
        this(width, height, top, bottom, itemHeight, 0xffffffff);
    }

    @Override
    public Component getNarration(int index, Pair<Music, UUID> t) {
        if (t.getFirst().isMetaLoaded()) {
            MusicMetaData meta = t.getFirst().getMeta();
            return Component.literal(meta.title() + " - " + meta.getSource());
        } else {
            return Component.translatable("concerto.loading");
        }
    }

    public MusicWithUUIDListWidget(int width, int height, int top, int bottom, int itemHeight, int color) {
        super(width, height, top, bottom, itemHeight, color);
    }
}
