package com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.io;

import com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataContainer;
import com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.util.Utils;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;

/**
 * Reads an interprets &quot;Metadata Object&quot;, &quot;Metadata Library
 * Object&quot; and &quot;Extended Content Description&quot; of ASF files.<br>
 *
 * @author Christian Laireiter
 */
public class MetadataReader implements ChunkReader
{

    /**
     * The GUID this reader {@linkplain #getApplyingIds() applies to}
     */
    private final static com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.GUID[] APPLYING = {com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.EXTENDED_CONTENT.getContainerGUID(), com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.METADATA_OBJECT.getContainerGUID(), com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.METADATA_LIBRARY_OBJECT.getContainerGUID()};

    /**
     * {@inheritDoc}
     */
    public boolean canFail()
    {
        return false;
    }

    /**
     * {@inheritDoc}
     */
    public com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.GUID[] getApplyingIds()
    {
        return APPLYING.clone();
    }

    /**
     * {@inheritDoc}
     */
    public com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.Chunk read(final com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.GUID guid, final InputStream stream, final long streamPosition) throws IOException
    {
        final BigInteger chunkLen = Utils.readBig64(stream);

        final com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataContainer result = new MetadataContainer(guid, streamPosition, chunkLen);
        // isExtDesc will be set to true, if a extended content description
        // chunk is read
        // otherwise it is a metadata object, there are only slight differences
        final boolean isExtDesc = result.getContainerType() == com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.EXTENDED_CONTENT;
        final int recordCount = Utils.readUINT16(stream);
        for (int i = 0; i < recordCount; i++)
        {
            int languageIndex = 0;
            int streamNumber = 0;
            if (!isExtDesc)
            {
                /*
                 * Metadata objects have a language index and a stream number
                 */
                languageIndex = Utils.readUINT16(stream);
                assert languageIndex >= 0 && languageIndex < com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.MAX_LANG_INDEX;
                assert result.getContainerType() == com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.METADATA_LIBRARY_OBJECT || languageIndex == 0;
                streamNumber = Utils.readUINT16(stream);
                assert streamNumber >= 0 && streamNumber <= com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.MAX_STREAM_NUMBER;
            }
            final int nameLen = Utils.readUINT16(stream);
            String recordName = null;
            if (isExtDesc)
            {
                recordName = Utils.readFixedSizeUTF16Str(stream, nameLen);
            }
            final int dataType = Utils.readUINT16(stream);
            assert dataType >= 0 && dataType <= 6;
            final long dataLen = isExtDesc ? Utils.readUINT16(stream) : Utils.readUINT32(stream);
            assert dataLen >= 0;
            assert result.getContainerType() == com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.METADATA_LIBRARY_OBJECT || dataLen <= com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.DWORD_MAXVALUE;
            if (!isExtDesc)
            {
                recordName = Utils.readFixedSizeUTF16Str(stream, nameLen);
            }
            final com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor descriptor = new com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor(result.getContainerType(), recordName, dataType, streamNumber, languageIndex
            );
            switch (dataType)
            {
                case com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_STRING:
                    descriptor.setStringValue(Utils.readFixedSizeUTF16Str(stream, (int) dataLen));
                    break;
                case com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_BINARY:
                    descriptor.setBinaryValue(Utils.readBinary(stream, dataLen));
                    break;
                case com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_BOOLEAN:
                    assert isExtDesc && dataLen == 4 || !isExtDesc && dataLen == 2;
                    descriptor.setBooleanValue(readBoolean(stream, (int) dataLen));
                    break;
                case com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_DWORD:
                    assert dataLen == 4;
                    descriptor.setDWordValue(Utils.readUINT32(stream));
                    break;
                case com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_WORD:
                    assert dataLen == 2;
                    descriptor.setWordValue(Utils.readUINT16(stream));
                    break;
                case com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_QWORD:
                    assert dataLen == 8;
                    descriptor.setQWordValue(Utils.readUINT64(stream));
                    break;
                case com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_GUID:
                    assert dataLen == com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.GUID.GUID_LENGTH;
                    descriptor.setGUIDValue(Utils.readGUID(stream));
                    break;
                default:
                    // Unknown, hopefully the convention for the size of the
                    // value
                    // is given, so we could read it binary
                    descriptor.setStringValue("Invalid datatype: " + new String(Utils.readBinary(stream, dataLen)));
            }
            result.addDescriptor(descriptor);
        }
        return result;
    }

    /**
     * Reads the given number of bytes and checks the last byte, if it's equal to
     * one or zero (true / false).<br>
     *
     * @param stream stream to read from
     * @param length number of bytes to read
     * @return <code>true</code> or <code>false</code>.
     * @throws IOException on I/O Errors
     */
    private boolean readBoolean(final InputStream stream, final int length) throws IOException
    {
        final byte[] tmp = new byte[length];
        stream.read(tmp);
        return tmp[length - 1] == 1;
    }

}
