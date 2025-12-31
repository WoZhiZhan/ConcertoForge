/*
 * Entagged Audio Tag library
 * Copyright (c) 2003-2005 Rapha�l Slinckx <raphael@slinckx.net>
 * 
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 *  
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 * 
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin St, Fifth Floor, Boston, MA  02110-1301  USA
 */
package com.wzz.forever_love_sword.api.jaudiotagger.tag.wav;

import com.wzz.forever_love_sword.api.jaudiotagger.audio.generic.GenericTag;
import com.wzz.forever_love_sword.api.jaudiotagger.audio.iff.ChunkHeader;
import com.wzz.forever_love_sword.api.jaudiotagger.logging.Hex;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.TagTextField;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

/**
 * Represent wav metadata found in the LISTINFO Chunk
 *
 * An LIST INFO chunk was the original way to store metadata but similarly to ID3v1 it suffers from a limited
 * set of fields, although non-standard extra field cannot be added, notably there is no support for images.
 *
 * Many Wavc editors now instead/additionally add data with an ID3 tag
 */
public class WavInfoTag extends GenericTag
{
    //We dont use these fields but we need to read them so they can be written back if user modifies
    private List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagTextField> unrecognisedFields = new ArrayList<>();

    private Long startLocationInFile = null;

    //End location of this chunk
    private Long endLocationInFile = null;


    static
    {
        supportedKeys = EnumSet.of(

                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ARTIST,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM_ARTIST,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TITLE,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TRACK,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.GENRE,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COMMENT,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.YEAR,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.RECORD_LABEL,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ISRC,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COMPOSER,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.LYRICIST,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ENCODER,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CONDUCTOR,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.RATING,
                com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COPYRIGHT);
    }
    public String toString()
    {
        StringBuilder  output = new StringBuilder("Wav Info Tag:\n");
        if(getStartLocationInFile()!=null)
        {
            output.append("\tstartLocation:" + Hex.asDecAndHex(getStartLocationInFile()) + "\n");
        }
        if(getEndLocationInFile()!=null)
        {
            output.append("\tendLocation:" + Hex.asDecAndHex(getEndLocationInFile()) + "\n");
        }
        output.append(super.toString().replace("\0",""));
        if(unrecognisedFields.size()>0)
        {
            output.append("\nUnrecognized Tags:\n");
            for(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagTextField next:unrecognisedFields)
            {
                output.append("\t"+next.getId()+":"+next.getContent().replace("\0","")+"\n");
            }
        }
        return output.toString();
    }

    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField createCompilationField(boolean value) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        return createField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.IS_COMPILATION,String.valueOf(value));
    }

    public Long getStartLocationInFile()
    {
        return startLocationInFile;
    }

    public void setStartLocationInFile(long startLocationInFile)
    {
        this.startLocationInFile = startLocationInFile;
    }

    public Long getEndLocationInFile()
    {
        return endLocationInFile;
    }

    public void setEndLocationInFile(long endLocationInFile)
    {
        this.endLocationInFile = endLocationInFile;
    }

    public long getSizeOfTag()
    {
        if(endLocationInFile==null || startLocationInFile==null)
        {
            return 0;
        }
        return (endLocationInFile - startLocationInFile) - ChunkHeader.CHUNK_HEADER_SIZE;
    }

    public void addUnRecognizedField(String code, String contents)
    {;
        unrecognisedFields.add(new GenericTagTextField(code, contents));
    }

    public List<TagTextField> getUnrecognisedFields()
    {
        return unrecognisedFields;
    }
}