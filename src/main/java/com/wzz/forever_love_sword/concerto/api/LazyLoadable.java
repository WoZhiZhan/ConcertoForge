package com.wzz.forever_love_sword.concerto.api;

public interface LazyLoadable {

    void load();

    boolean isLoaded();

    default void load(Runnable callback) {
        this.load();
        callback.run();
    }
}
