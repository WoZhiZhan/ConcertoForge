package com.wzz.forever_love_sword.concerto.enums;

import net.minecraft.network.chat.Component;
import com.wzz.forever_love_sword.concerto.api.SimpleStringIdentifiable;

public enum OrderType implements SimpleStringIdentifiable {
    NORMAL,
    RANDOM,
    REVERSED,
    LOOP;

    public Component getName() {
        return Component.translatable("concerto.order." + this.asString());
    }
}