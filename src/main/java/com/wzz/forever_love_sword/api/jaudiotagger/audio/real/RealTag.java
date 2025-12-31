package com.wzz.forever_love_sword.api.jaudiotagger.audio.real;

import com.wzz.forever_love_sword.api.jaudiotagger.audio.generic.GenericTag;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField;

public class RealTag extends GenericTag
{
    public String toString()
    {
        String output = "REAL " + super.toString();
        return output;
    }

    public TagField createCompilationField(boolean value) throws KeyNotFoundException, FieldDataInvalidException
    {
        return createField(FieldKey.IS_COMPILATION,String.valueOf(value));
    }
}
