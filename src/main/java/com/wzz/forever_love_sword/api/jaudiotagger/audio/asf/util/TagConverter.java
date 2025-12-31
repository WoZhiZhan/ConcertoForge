/*
 * Entagged Audio Tag library
 * Copyright (c) 2004-2005 Christian Laireiter <liree@web.de>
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
package com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.util;

import com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataContainer;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTagBannerField;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.reference.GenreTypes;

import java.util.Iterator;
import java.util.List;

/**
 * This class provides functionality to convert
 * {@link com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.AsfHeader}objects into
 * {@link Tag}objects.<br>
 *
 * @author Christian Laireiter (liree)
 */
public final class TagConverter
{

    /**
     * This method assigns those tags of <code>tag</code> which are defined to
     * be common by jaudiotagger. <br>
     *
     * @param tag         The tag from which the values are gathered. <br>
     *                    Assigned values are: <br>
     * @param description The extended content description which should receive the
     *                    values. <br>
     *                    <b>Warning: </b> the common values will be replaced.
     */
    public static void assignCommonTagValues(Tag tag, com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataContainer description)
    {
        assert description.getContainerType() == com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.EXTENDED_CONTENT;
        com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor tmp;
        if (!Utils.isBlank(tag.getFirst(FieldKey.ALBUM)))
        {
            tmp = new com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor(description.getContainerType(), com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.ALBUM.getFieldName(), com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_STRING);
            tmp.setStringValue(tag.getFirst(FieldKey.ALBUM));
            description.removeDescriptorsByName(tmp.getName());
            description.addDescriptor(tmp);
        }
        else
        {
            description.removeDescriptorsByName(com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.ALBUM.getFieldName());
        }
        if (!Utils.isBlank(tag.getFirst(FieldKey.TRACK)))
        {
            tmp = new com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor(description.getContainerType(), com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.TRACK.getFieldName(), com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_STRING);
            tmp.setStringValue(tag.getFirst(FieldKey.TRACK));
            description.removeDescriptorsByName(tmp.getName());
            description.addDescriptor(tmp);
        }
        else
        {
            description.removeDescriptorsByName(com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.TRACK.getFieldName());
        }
        if (!Utils.isBlank(tag.getFirst(FieldKey.YEAR)))
        {
            tmp = new com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor(description.getContainerType(), com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.YEAR.getFieldName(), com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_STRING);
            tmp.setStringValue(tag.getFirst(FieldKey.YEAR));
            description.removeDescriptorsByName(tmp.getName());
            description.addDescriptor(tmp);
        }
        else
        {
            description.removeDescriptorsByName(com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.YEAR.getFieldName());
        }
        if (!Utils.isBlank(tag.getFirst(FieldKey.GENRE)))
        {
            // Write Genre String value
            tmp = new com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor(description.getContainerType(), com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.GENRE.getFieldName(), com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_STRING);
            tmp.setStringValue(tag.getFirst(FieldKey.GENRE));
            description.removeDescriptorsByName(tmp.getName());
            description.addDescriptor(tmp);
            Integer genreNum = GenreTypes.getInstanceOf().getIdForName(tag.getFirst(FieldKey.GENRE));
            // ..and if it is one of the standard genre types used the id as
            // well
            if (genreNum != null)
            {
                tmp = new com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor(description.getContainerType(), com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.GENRE_ID.getFieldName(), com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_STRING);
                tmp.setStringValue("(" + genreNum + ")");
                description.removeDescriptorsByName(tmp.getName());
                description.addDescriptor(tmp);
            }
            else
            {
                description.removeDescriptorsByName(com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.GENRE_ID.getFieldName());
            }
        }
        else
        {
            description.removeDescriptorsByName(com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.GENRE.getFieldName());
            description.removeDescriptorsByName(com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.GENRE_ID.getFieldName());
        }
    }

    /**
     * This method creates a {@link Tag}and fills it with the contents of the
     * given {@link com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.AsfHeader}.<br>
     *
     * @param source The ASF header which contains the information. <br>
     * @return A Tag with all its values.
     */
    public static com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTag createTagOf(com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.AsfHeader source)
    {
        // TODO do we need to copy here.
        com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTag result = new com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTag(true);
        for (int i = 0; i < com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.values().length; i++)
        {
            com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataContainer current = source.findMetadataContainer(com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.values()[i]);
            if (current != null)
            {
                List<com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor> descriptors = current.getDescriptors();
                for (com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor descriptor : descriptors)
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTagField toAdd;
                    if (descriptor.getType() == com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataDescriptor.TYPE_BINARY)
                    {
                        if (descriptor.getName().equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.COVER_ART.getFieldName()))
                        {
                            toAdd = new com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTagCoverField(descriptor);
                        }
                        else if (descriptor.getName().equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.BANNER_IMAGE.getFieldName()))
                        {
                            toAdd = new AsfTagBannerField(descriptor);
                        }
                        else
                        {
                            toAdd = new com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTagField(descriptor);
                        }
                    }
                    else
                    {
                        toAdd = new com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTagTextField(descriptor);
                    }
                    result.addField(toAdd);
                }
            }
        }
        return result;
    }

    /**
     * This method distributes the tags fields among the
     * {@linkplain com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType#getOrdered()} {@linkplain com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataContainer
     * containers}.
     *
     * @param tag the tag with the fields to distribute.
     * @return distribution
     */
    public static com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataContainer[] distributeMetadata(final com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTag tag)
    {
        final Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTagField> asfFields = tag.getAsfFields();
        final MetadataContainer[] createContainers = com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.MetadataContainerFactory.getInstance().createContainers(com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.getOrdered());
        boolean assigned;
        com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfTagField current;
        while (asfFields.hasNext())
        {
            current = asfFields.next();
            assigned = false;
            for (int i = 0; !assigned && i < createContainers.length; i++)
            {
                if (com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.ContainerType.areInCorrectOrder(createContainers[i].getContainerType(), com.wzz.forever_love_sword.api.jaudiotagger.tag.asf.AsfFieldKey.getAsfFieldKey(current.getId()).getHighestContainer()))
                {
                    if (createContainers[i].isAddSupported(current.getDescriptor()))
                    {
                        createContainers[i].addDescriptor(current.getDescriptor());
                        assigned = true;
                    }
                }
            }
            assert assigned;
        }
        return createContainers;
    }

    /**
     * Hidden utility class constructor.
     */
    private TagConverter()
    {
        // Nothing to do.
    }

}