package com.wzz.forever_love_sword.api.jaudiotagger.audio.iff;

public class BadChunkSummary extends ChunkSummary
{
    public BadChunkSummary(long fileStartLocation, long chunkSize)
    {
        super("BAD-DATA", fileStartLocation, chunkSize);
    }
}
