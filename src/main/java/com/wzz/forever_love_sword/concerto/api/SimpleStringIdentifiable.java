package com.wzz.forever_love_sword.concerto.api;

public interface SimpleStringIdentifiable  {

    default String asString() {
        return this.toString().toLowerCase();
    }
}
