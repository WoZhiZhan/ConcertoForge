package com.wzz.forever_love_sword.concerto.api;

public interface JsonParsable<T extends JsonParsable<?>> {

    JsonParser<T> getJsonParser();
}
