package com.wzz.forever_love_sword.api.jaudiotagger.tag.flac;

import com.wzz.forever_love_sword.api.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;
import com.wzz.forever_love_sword.api.jaudiotagger.logging.ErrorMessage;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.images.Artwork;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.images.ArtworkFactory;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.reference.PictureTypes;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.vorbiscomment.VorbisCommentFieldKey;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.vorbiscomment.VorbisCommentTag;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Flac uses Vorbis Comment for most of its metadata and a Flac Picture Block for images
 *
 *
 * This class enscapulates the items into a single tag
 */
public class FlacTag implements com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag
{
    private VorbisCommentTag tag = null;
    private List<MetadataBlockDataPicture> images = new ArrayList<MetadataBlockDataPicture>();

    public FlacTag()
    {
        this(VorbisCommentTag.createNewTag(), new ArrayList< MetadataBlockDataPicture >());
    }

    public FlacTag(VorbisCommentTag tag, List<MetadataBlockDataPicture> images)
    {
        this.tag = tag;
        this.images = images;
    }

    /**
     * @return images
     */
    public List<MetadataBlockDataPicture> getImages()
    {
        return images;
    }

    /**
     * @return the vorbis tag (this is what handles text metadata)
     */
    public VorbisCommentTag getVorbisCommentTag()
    {
        return tag;
    }

    public void addField(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField field) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        if (field instanceof MetadataBlockDataPicture)
        {
            images.add((MetadataBlockDataPicture) field);
        }
        else
        {
            tag.addField(field);
        }
    }

    public List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> getFields(String id)
    {
        if (id.equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART.name()))
        {
            List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> castImages = new ArrayList<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>();
            for (MetadataBlockDataPicture image : images)
            {
                castImages.add(image);
            }
            return castImages;
        }
        else
        {
            return tag.getFields(id);
        }
    }

     /**
     * Maps the generic key to the specific key and return the list of values for this field as strings
     *
     * @param genericKey
     * @return
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     */
    public List<String> getAll(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        if (genericKey== com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART)
        {
            throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
        }
        else
        {
            return tag.getAll(genericKey);
        }
    }

    public boolean hasCommonFields()
    {
        return tag.hasCommonFields();
    }




    /**
     * Determines whether the tag has no fields specified.<br>
     *
     * <p>If there are no images we return empty if either there is no VorbisTag or if there is a
     * VorbisTag but it is empty
     *
     * @return <code>true</code> if tag contains no field.
     */
    public boolean isEmpty()
    {
        return (tag == null || tag.isEmpty()) && images.size() == 0;
    }

    @Override
    public void setField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey, String... values) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        if (values == null || values[0] == null)
        {
            throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
        }
        String value = values[0];
        if(genericKey== com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM_ARTIST)
        {
            switch(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagOptionSingleton.getInstance().getVorbisAlbumArtistSaveOptions())
            {
                case WRITE_ALBUMARTIST:
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(genericKey, value);
                    setField(tagfield);
                    return;
                }

                case WRITE_JRIVER_ALBUMARTIST:
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(VorbisCommentFieldKey.ALBUMARTIST_JRIVER, value);
                    setField(tagfield);
                    return;
                }

                case WRITE_ALBUMARTIST_AND_DELETE_JRIVER_ALBUMARTIST:
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(genericKey, value);
                    setField(tagfield);
                    deleteField(VorbisCommentFieldKey.ALBUMARTIST_JRIVER.getFieldName());
                    return;
                }

                case WRITE_JRIVER_ALBUMARTIST_AND_DELETE_ALBUMARTIST:
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(VorbisCommentFieldKey.ALBUMARTIST_JRIVER, value);
                    setField(tagfield);
                    deleteField(VorbisCommentFieldKey.ALBUMARTIST.getFieldName());
                    return;
                }
                case WRITE_BOTH:
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield1 = createField(genericKey, value);
                    setField(tagfield1);
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield2 = createField(VorbisCommentFieldKey.ALBUMARTIST_JRIVER, value);
                    setField(tagfield2);
                    return;
                }

            }
        }
        else
        {
            com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(genericKey, value);
            setField(tagfield);
        }
    }

    /**
     * Create new field and add it to the tag
     *
     * @param genericKey
     * @param values
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
     */
    @Override
    public void addField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey, String... values) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        if (values == null || values[0] == null)
        {
            throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
        }
        String value = values[0];
        if(genericKey== com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM_ARTIST)
        {
            switch(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagOptionSingleton.getInstance().getVorbisAlbumArtistSaveOptions())
            {
                case WRITE_ALBUMARTIST:
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(genericKey, value);
                    addField(tagfield);
                    return;
                }

                case WRITE_JRIVER_ALBUMARTIST:
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(VorbisCommentFieldKey.ALBUMARTIST_JRIVER, value);
                    addField(tagfield);
                    return;
                }
                case WRITE_ALBUMARTIST_AND_DELETE_JRIVER_ALBUMARTIST:
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(genericKey, value);
                    addField(tagfield);
                    deleteField(VorbisCommentFieldKey.ALBUMARTIST_JRIVER.getFieldName());
                    return;
                }

                case WRITE_JRIVER_ALBUMARTIST_AND_DELETE_ALBUMARTIST:
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(VorbisCommentFieldKey.ALBUMARTIST_JRIVER, value);
                    addField(tagfield);
                    deleteField(VorbisCommentFieldKey.ALBUMARTIST.getFieldName());
                    return;
                }
                case WRITE_BOTH:
                {
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield1 = createField(genericKey, value);
                    addField(tagfield1);
                    com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield2 = createField(VorbisCommentFieldKey.ALBUMARTIST_JRIVER, value);
                    addField(tagfield2);
                    return;
                }

            }
        }
        else
        {
            com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(genericKey, value);
            addField(tagfield);
        }
    }

    /**
     * Create and set field with name of vorbisCommentkey
     *
     * @param vorbisCommentKey
     * @param value
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
     */
    public void setField(String vorbisCommentKey, String value) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(vorbisCommentKey,value);
        setField(tagfield);
    }

    /**
     * Create and add field with name of vorbisCommentkey
     * @param vorbisCommentKey
     * @param value
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
     */
    public void addField(String vorbisCommentKey, String value) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField tagfield = createField(vorbisCommentKey,value);
        addField(tagfield);
    }

    /**
     * @param field
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
     */
    public void setField(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField field) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        if (field instanceof MetadataBlockDataPicture)
        {
            if (images.size() == 0)
            {
                images.add(0, (MetadataBlockDataPicture) field);
            }
            else
            {
                images.set(0, (MetadataBlockDataPicture) field);
            }
        }
        else
        {
            tag.setField(field);
        }
    }

    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField createField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey, String... value) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        if (genericKey.equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART))
        {
            throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
        }
        else
        {
            return tag.createField(genericKey, value);
        }
    }

    /**
     * Create Tag Field using ogg key
     *
     * @param vorbisCommentFieldKey
     * @param value
     * @return
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
     */
    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField createField(VorbisCommentFieldKey vorbisCommentFieldKey, String value) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        if (vorbisCommentFieldKey.equals(VorbisCommentFieldKey.COVERART))
        {
            throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
        }
        return tag.createField(vorbisCommentFieldKey,value);
    }

    /**
     * Create Tag Field using ogg key
     *
     * This method is provided to allow you to create key of any value because VorbisComment allows
     * arbitary keys.
     *
     * @param vorbisCommentFieldKey
     * @param value
     * @return
     */
    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField createField(String vorbisCommentFieldKey, String value)
    {
        if (vorbisCommentFieldKey.equals(VorbisCommentFieldKey.COVERART.getFieldName()))
        {
            throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
        }
        return tag.createField(vorbisCommentFieldKey,value);
    }

    public String getFirst(String id)
    {
        if (id.equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART.name()))
        {
            throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
        }
        else
        {
            return tag.getFirst(id);
        }
    }

    public String getValue(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey id, int index) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        if (id.equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART))
        {
            throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_RETRIEVED_WITH_THIS_METHOD.getMsg());
        }
        else
        {
            return tag.getValue(id, index);
        }
    }

    public String getFirst(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey id) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        return getValue(id,0);
    }

    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField getFirstField(String id)
    {
        if (id.equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART.name()))
        {
            if (images.size() > 0)
            {
                return images.get(0);
            }
            else
            {
                return null;
            }
        }
        else
        {
            return tag.getFirstField(id);
        }
    }

    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField getFirstField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        if (genericKey == null)
        {
            throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException();
        }

        if(genericKey == com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART )
        {
            return getFirstField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART.name());
        }
        else
        {
            return tag.getFirstField(genericKey);            
        }
    }

    /**
     * Delete any instance of tag fields with this key
     *
     * @param fieldKey
     */
    public void deleteField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey fieldKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        if (fieldKey.equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART))
        {
            images.clear();
        }
        else
        {
            tag.deleteField(fieldKey);
        }
    }

    public void deleteField(String id) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
      {
          if (id.equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART.name()))
          {
              images.clear();
          }
          else
          {
              tag.deleteField(id);
          }
      }


    //TODO addField images to iterator
    public Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> getFields()
    {
        return tag.getFields();
    }

    public int getFieldCount()
    {
        return tag.getFieldCount() + images.size();
    }

    public int getFieldCountIncludingSubValues()
    {
       return getFieldCount();
    }

    @Override
    public boolean setEncoding(Charset enc) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        return tag.setEncoding(enc);
    }

    public List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> getFields(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey id) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        if (id.equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART))
        {
            List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> castImages = new ArrayList<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField>();
            for (MetadataBlockDataPicture image : images)
            {
                castImages.add(image);
            }
            return castImages;
        }
        else
        {
            return tag.getFields(id);
        }
     }

    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField createArtworkField(byte[] imageData, int pictureType, String mimeType, String description, int width, int height, int colourDepth, int indexedColouredCount) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        if(imageData==null)
        {
            throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException("ImageData cannot be null");
        }
        return new MetadataBlockDataPicture(imageData, pictureType, mimeType, description, width, height, colourDepth, indexedColouredCount);
    }

    /**
     * Create Link to Image File, not recommended because if either flac or image file is moved link
     * will be broken.
     * @param url
     * @return
     */
    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField createLinkedArtworkField(String url)
    {
        //Add to image list
        return new MetadataBlockDataPicture(url.getBytes(StandardCharsets.ISO_8859_1), PictureTypes.DEFAULT_ID, MetadataBlockDataPicture.IMAGE_IS_URL, "", 0, 0, 0, 0);
    }

     /**
     * Create artwork field
     *
     * @return
     */
    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField createField(Artwork artwork) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        if(artwork.isLinked())
        {
            return new MetadataBlockDataPicture(
                    artwork.getImageUrl().getBytes(StandardCharsets.ISO_8859_1),
                    artwork.getPictureType(),
                    MetadataBlockDataPicture.IMAGE_IS_URL,
                    "",
                    0,
                    0,
                    0,
                    0);
        }
        else
        {
            if(!artwork.setImageFromData())
            {
                throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException("Unable to createField buffered image from the image");
            }

            return new MetadataBlockDataPicture(artwork.getBinaryData(),
                    artwork.getPictureType(),
                    artwork.getMimeType(),
                    artwork.getDescription(),
                    artwork.getWidth(),
                    artwork.getHeight(),
                    0,
                    0);
        }
    }

    public void setField(Artwork artwork) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        this.setField(createField(artwork));
    }

    public void addField(Artwork artwork) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        this.addField(createField(artwork));
    }

    public List<Artwork> getArtworkList()
    {         
        List<Artwork>  artworkList  = new ArrayList<Artwork>(images.size());

        for(MetadataBlockDataPicture coverArt:images)
        {
            Artwork artwork= ArtworkFactory.createArtworkFromMetadataBlockDataPicture(coverArt);
            artworkList.add(artwork);
        }
        return artworkList;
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
     * Delete all instance of artwork Field
     *
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     */
    public void deleteArtworkField() throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        this.deleteField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART);
    }

     /**
     *
     * @param genericKey
     * @return
     */
    public boolean hasField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey)
    {
        if (genericKey== com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART)
        {
            return images.size() > 0;
        }
        else
        {
            return tag.hasField(genericKey);
        }
    }

    /**
     *
     * @param vorbisFieldKey
     * @return
     */
    public boolean hasField(VorbisCommentFieldKey vorbisFieldKey)
    {
        return tag.hasField(vorbisFieldKey);
    }

    public boolean hasField(String id)
    {
       if (id.equals(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART.name()))
       {
           return images.size() > 0;
       }
       else
       {
           return tag.hasField(id);
       }
   }

    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField createCompilationField(boolean value) throws KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        return tag.createCompilationField(value);
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder("FLAC " + getVorbisCommentTag());
        if(images.size()>0)
        {
            sb.append("\n\tImages\n");
            for (MetadataBlockDataPicture next : images)
            {
                sb.append(next);
            }
        }
        return sb.toString();
    }

}