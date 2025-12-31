package com.wzz.forever_love_sword.concerto.screen.widget;

import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import com.wzz.forever_love_sword.concerto.api.WithMetaData;
import com.wzz.forever_love_sword.concerto.music.meta.MetaData;
import com.wzz.forever_love_sword.concerto.util.ConcertoRunner;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class MetadataListWidget<T extends WithMetaData> extends ConcertoListWidget<T> {

    private final Set<T> loadingSet = ConcurrentHashMap.newKeySet();

    public MetadataListWidget(int width, int height, int top, int bottom, int itemHeight) {
        this(width, height, top, bottom, itemHeight, 0xffffffff);
    }

    public MetadataListWidget(int width, int height, int top, int bottom, int itemHeight, int color) {
        super(width, height, top, bottom, itemHeight, color);
    }

    @Override
    public Component getNarration(int index, T t) {
        if (t.isMetaLoaded()) {
            MetaData meta = t.getMeta();
            return Component.literal(meta.title()).append("  ").append(Component.literal(meta.author()).withStyle(ChatFormatting.BOLD, ChatFormatting.GRAY));
        } else {
              if (!this.loadingSet.contains(t)) {
                  this.loadingSet.add(t);
                  ConcertoRunner.run(t::getMeta, () -> this.loadingSet.remove(t));
              }
            return Component.translatable("concerto.loading");
        }
    }
}
