package com.wzz.forever_love_sword.concerto.enums;

import net.minecraft.network.chat.Component;
import com.wzz.forever_love_sword.concerto.api.SimpleStringIdentifiable;

public enum Sources implements SimpleStringIdentifiable {
    LOCAL_FILE,
    INTERNET,
    NETEASE_CLOUD,
    QQ_MUSIC,
    KUGOU_MUSIC,
    BILIBILI,
    SHARED
    ;

    public Component getName() {
        return Component.translatable(this.getKey("source"));
    }

    public String getKey(String main) {
        return "concerto." + main + "." + this.asString();
    }

    public static String getI18nString(String source) {
        return Component.translatable("concerto.source." + source).getString();
    }
}