package com.wzz.forever_love_sword.api.jaudiotagger.audio.iff;

public class PaddingChunkSummary extends ChunkSummary
{
    public PaddingChunkSummary(long fileStartLocation, long chunkSize)
    {
        super("    ", fileStartLocation, chunkSize);
    }
}
