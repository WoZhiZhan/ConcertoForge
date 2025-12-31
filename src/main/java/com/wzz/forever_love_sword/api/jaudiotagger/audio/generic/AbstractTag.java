/*
 * jaudiotagger library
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
package com.wzz.forever_love_sword.api.jaudiotagger.audio.generic;

import com.wzz.forever_love_sword.api.jaudiotagger.tag.TagTextField;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.images.Artwork;

import java.nio.charset.Charset;
import java.util.*;

/**
 * This class is the default implementation for
 * {@link com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag} and introduces some more useful
 * functionality to be implemented.<br>
 *
 * @author Raphaël Slinckx
 */
public abstract class AbstractTag implements com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag
{
    /**
     * Stores the amount of {@link com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField} with {@link com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField#isCommon()}
     * <code>true</code>.
     */
    protected int commonNumber = 0;

    /**
     * This map stores the {@linkplain com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField#getId() ids} of the stored
     * fields to the {@linkplain com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField fields} themselves. Because a linked hashMap is used the order
     * that they are added in is preserved, the only exception to this rule is when two fields of the same id
     * exist, both will be returned according to when the first item was added to the file. <br>
     */
    protected Map<String, List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>> fields = new LinkedHashMap<String, List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>>();

    /**
     * Add field
     *
     * @see com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag#addField(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField)
     *
     *      Changed so add empty fields
     */
    @Override
    public void addField(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField field)
    {
        if (field == null)
        {
            return;
        }
        List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> list = fields.get(field.getId());

        // There was no previous item
        if (list == null)
        {
            list = new ArrayList<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>();
            list.add(field);
            fields.put(field.getId(), list);
            if (field.isCommon())
            {
                commonNumber++;
            }
        }
        else
        {
            // We append to existing list
            list.add(field);
        }
    }


    /**
     * Get list of fields within this tag with the specified id
     *
     * @see com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag#getFields(java.lang.String)
     */
    @Override
    public List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> getFields(String id)
    {
        List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> list = fields.get(id);

        if (list == null)
        {
            return new ArrayList<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>();
        }

        return list;
    }



    public List<String> getAll(String id) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        List<String>   fields = new ArrayList<String>();
        List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> tagFields = getFields(id);
        for(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagField:tagFields)
        {
            fields.add(tagField.toString());
        }
        return fields;
    }

    /**
     *
     * @param id
     * @param index
     * @return
     */
    public String getItem(String id,int index)
    {
        List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> l = getFields(id);
        return (l.size()>index) ? l.get(index).toString() : "";
    }

    /**
     * Retrieve the first value that exists for this generic key
     *
     * @param genericKey
     * @return
     */
    @Override
    public String getFirst(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        return getValue(genericKey,0);
    }

    @Override
    public String getFirst(String id)
    {
        List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> l = getFields(id);
        return (l.size() != 0) ? l.get(0).toString() : "";
    }

    @Override
    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField getFirstField(String id)
    {
        List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> l = getFields(id);
        return (l.size() != 0) ? l.get(0) : null;
    }

    public List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> getAll()
    {
        List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> fieldList = new ArrayList<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>();
        for(List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> listOfFields : fields.values())
        {
            for(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField next:listOfFields)
            {
                fieldList.add(next);
            }
        }
        return fieldList;
    }

    @Override
    public Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> getFields()
    {
        final Iterator<Map.Entry<String, List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>>> it = this.fields.entrySet().iterator();
        return new Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>()
        {
            private Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> fieldsIt;

            private void changeIt()
            {
                if (!it.hasNext())
                {
                    return;
                }

                Map.Entry<String, List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>> e = it.next();
                List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> l = e.getValue();
                fieldsIt = l.iterator();
            }

            @Override
            public boolean hasNext()
            {
                if (fieldsIt == null)
                {
                    changeIt();
                }
                return it.hasNext() || (fieldsIt != null && fieldsIt.hasNext());
            }

            @Override
            public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField next()
            {
                if (!fieldsIt.hasNext())
                {
                    changeIt();
                }

                return fieldsIt.next();
            }

            @Override
            public void remove()
            {
                fieldsIt.remove();
            }
        };
    }

    /**
     * Return field count
     *
     * TODO:There must be a more efficient way to do this.
     *
     * @return field count
     */
    @Override
    public int getFieldCount()
    {
        Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> it = getFields();
        int count = 0;
        while (it.hasNext())
        {
            count++;
            it.next();
        }
        return count;
    }

    @Override
    public int getFieldCountIncludingSubValues()
    {
        return getFieldCount();
    }

    /**
     * Does this tag contain any comon fields
     *
     * @see com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag#hasCommonFields()
     */
    @Override
    public boolean hasCommonFields()
    {
        return commonNumber != 0;
    }

    /**
     * Does this tag contain a field with the specified id
     *
     * @see com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag#hasField(java.lang.String)
     */
    @Override
    public boolean hasField(String id)
    {
        return getFields(id).size() != 0;
    }

    @Override
    public boolean hasField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey fieldKey)
    {
        return hasField(fieldKey.name());
    }

    /**
     * Determines whether the given charset encoding may be used for the
     * represented tagging system.
     *
     * @param enc charset encoding.
     * @return <code>true</code> if the given encoding can be used.
     */
    protected abstract boolean isAllowedEncoding(Charset enc);

    /**
     * Is this tag empty
     *
     * @see com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag#isEmpty()
     */
    @Override
    public boolean isEmpty()
    {
        return fields.size() == 0;
    }

    /**
     * Create new field and set it in the tag
     *
     * @param genericKey
     * @param value
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
     */
    @Override
    public void setField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey, String... value) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(genericKey,value);
        setField(tagfield);
    }

     /**
     * Create new field and add it to the tag
     *
     * @param genericKey
     * @param value
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
     */
     @Override
    public void addField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey, String... value) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(genericKey,value);
        addField(tagfield);
    }

    /**
     * Set field
     *
     * Changed:Just because field is empty it doesn't mean it should be deleted. That should be the choice
     * of the developer. (Or does this break things)
     *
     * @see com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag#setField(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField)
     */
    @Override
    public void setField(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField field)
    {
        if (field == null)
        {
            return;
        }

        // If there is already an existing field with same id
        // and both are TextFields, we replace the first element
        List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> list = fields.get(field.getId());
        if (list != null)
        {
            list.set(0, field);
            return;
        }

        // Else we put the new field in the fields.
        list = new ArrayList<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>();
        list.add(field);
        fields.put(field.getId(), list);
        if (field.isCommon())
        {
            commonNumber++;
        }
    }

    /**
     * Set or add encoding
     *
     * @see com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag#setEncoding(java.lang.String)
     */
    public boolean setEncoding(final Charset enc)
    {
        if (!isAllowedEncoding(enc))
        {
            return false;
        }

        Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> it = getFields();
        while (it.hasNext())
        {
            com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField field = (com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField) it.next();
            if (field instanceof com.wzz.forever_love_sword.api.jaudiotagger.tag.TagTextField)
            {
                ((TagTextField) field).setEncoding(enc);
            }
        }

        return true;
    }

    /**
     * (overridden)
     *
     * @see java.lang.Object#toString()
     */
    public String toString()
    {
        StringBuffer out = new StringBuffer();
        out.append("Tag content:\n");
        Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> it = getFields();
        while (it.hasNext())
        {
            com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField field = (com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField) it.next();
            out.append("\t");
            out.append(field.getId());
            out.append(":");
            out.append(field.toString());
            out.append("\n");
        }
        return out.toString().substring(0, out.length() - 1);
    }

    /**
     *
     * @param genericKey
     * @param value
     * @return
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
     */
    public abstract com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField createField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey, String... value) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException;

    /**
     * 
     * @param genericKey
     * @return
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     */
    public abstract com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField getFirstField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException;

    /**
     * 
     * @param fieldKey
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     */
    public abstract void deleteField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey fieldKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException;


    /**
     * Delete all occurrences of field with this id.
     *
     * @param key
     */
    public void deleteField(String key)
    {
        fields.remove(key);
    }

    public Artwork getFirstArtwork()
    {
        List<Artwork> artwork = getArtworkList();
        if(artwork.size()>0)
        {
            return artwork.get(0);
        }
        return null;
    }

     /**
     * Create field and then set within tag itself
     *
     * @param artwork
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
     */
    public void setField(Artwork artwork) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        this.setField(createField(artwork));
    }

     /**
     * Create field and then add within tag itself
     *
     * @param artwork
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
     */
    public void addField(Artwork artwork) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
       this.addField(createField(artwork));
    }


    /**
     * Delete all instance of artwork Field
     *
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     */
    public void deleteArtworkField() throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        this.deleteField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART);
    }



}
