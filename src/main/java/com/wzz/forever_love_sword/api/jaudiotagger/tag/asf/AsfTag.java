package com.wzz.forever_love_sword.api.jaudiotagger.tag.asf;

import com.wzz.forever_love_sword.api.jaudiotagger.audio.asf.data.AsfHeader;
import com.wzz.forever_love_sword.api.jaudiotagger.audio.generic.AbstractTag;
import com.wzz.forever_love_sword.api.jaudiotagger.logging.ErrorMessage;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.TagTextField;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.images.Artwork;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.images.ArtworkFactory;
import com.wzz.forever_love_sword.api.jaudiotagger.tag.reference.PictureTypes;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.*;

/**
 * Tag implementation for ASF.<br>
 *
 * @author Christian Laireiter
 */
public final class AsfTag extends AbstractTag
{
    /**
     * This iterator is used to iterator an {@link Iterator} with
     * {@link com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField} objects and returns them by casting to
     * {@link AsfTagField}.<br>
     *
     * @author Christian Laireiter
     */
    private static class AsfFieldIterator implements Iterator<AsfTagField>
    {

        /**
         * source iterator.
         */
        private final Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> fieldIterator;

        /**
         * Creates an isntance.
         *
         * @param iterator iterator to read from.
         */
        public AsfFieldIterator(final Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> iterator)
        {
            assert iterator != null;
            this.fieldIterator = iterator;
        }

        /**
         * {@inheritDoc}
         */
        public boolean hasNext()
        {
            return this.fieldIterator.hasNext();
        }

        /**
         * {@inheritDoc}
         */
        public AsfTagField next()
        {
            return (AsfTagField) this.fieldIterator.next();
        }

        /**
         * {@inheritDoc}
         */
        public void remove()
        {
            this.fieldIterator.remove();
        }
    }

    /**
     * Stores a list of field keys, which identify common fields.<br>
     */
    public final static Set<AsfFieldKey> COMMON_FIELDS;

    /**
     * This map contains the mapping from {@link com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey} to
     * {@link AsfFieldKey}.
     */
    private static final EnumMap<com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey, AsfFieldKey> tagFieldToAsfField;

    // Mapping from generic key to asf key

    static
    {
        tagFieldToAsfField = new EnumMap<com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey, AsfFieldKey>(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.class);

        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ACOUSTID_FINGERPRINT, AsfFieldKey.ACOUSTID_FINGERPRINT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ACOUSTID_ID, AsfFieldKey.ACOUSTID_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM, AsfFieldKey.ALBUM);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM_ARTIST, AsfFieldKey.ALBUM_ARTIST);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM_ARTIST_SORT, AsfFieldKey.ALBUM_ARTIST_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM_ARTISTS, AsfFieldKey.ALBUM_ARTISTS);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM_ARTISTS_SORT, AsfFieldKey.ALBUM_ARTISTS_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM_SORT, AsfFieldKey.ALBUM_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ALBUM_YEAR, AsfFieldKey.ALBUM_YEAR);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.AMAZON_ID, AsfFieldKey.AMAZON_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ARRANGER, AsfFieldKey.ARRANGER);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ARRANGER_SORT, AsfFieldKey.ARRANGER_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ARTIST, AsfFieldKey.AUTHOR);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ARTISTS, AsfFieldKey.ARTISTS);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ARTISTS_SORT, AsfFieldKey.ARTISTS_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ARTIST_SORT, AsfFieldKey.ARTIST_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.BARCODE, AsfFieldKey.BARCODE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.BPM, AsfFieldKey.BPM);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CATALOG_NO, AsfFieldKey.CATALOG_NO);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CHOIR, AsfFieldKey.CHOIR);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CHOIR_SORT, AsfFieldKey.CHOIR_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CLASSICAL_CATALOG, AsfFieldKey.CLASSICAL_CATALOG);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CLASSICAL_NICKNAME, AsfFieldKey.CLASSICAL_NICKNAME);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COMMENT, AsfFieldKey.DESCRIPTION);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COMPOSER, AsfFieldKey.COMPOSER);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COMPOSER_SORT, AsfFieldKey.COMPOSER_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CONDUCTOR, AsfFieldKey.CONDUCTOR);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CONDUCTOR_SORT, AsfFieldKey.CONDUCTOR_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COPYRIGHT, AsfFieldKey.COPYRIGHT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COUNTRY, AsfFieldKey.COUNTRY);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART, AsfFieldKey.COVER_ART);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CUSTOM1, AsfFieldKey.CUSTOM1);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CUSTOM2, AsfFieldKey.CUSTOM2);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CUSTOM3, AsfFieldKey.CUSTOM3);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CUSTOM4, AsfFieldKey.CUSTOM4);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.CUSTOM5, AsfFieldKey.CUSTOM5);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.DISC_NO, AsfFieldKey.DISC_NO);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.DISC_SUBTITLE, AsfFieldKey.DISC_SUBTITLE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.DISC_TOTAL, AsfFieldKey.DISC_TOTAL);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.DJMIXER, AsfFieldKey.DJMIXER);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.DJMIXER_SORT, AsfFieldKey.DJMIXER_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_ELECTRONIC, AsfFieldKey.MOOD_ELECTRONIC);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ENCODER, AsfFieldKey.ENCODER);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ENGINEER, AsfFieldKey.ENGINEER);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ENGINEER_SORT, AsfFieldKey.ENGINEER_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ENSEMBLE, AsfFieldKey.ENSEMBLE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ENSEMBLE_SORT, AsfFieldKey.ENSEMBLE_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.FBPM, AsfFieldKey.FBPM);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.GENRE, AsfFieldKey.GENRE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.GROUP, AsfFieldKey.GROUP);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.GROUPING, AsfFieldKey.GROUPING);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.INSTRUMENT, AsfFieldKey.INSTRUMENT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.INVOLVEDPEOPLE, AsfFieldKey.INVOLVED_PERSON);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.IPI, AsfFieldKey.IPI);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ISRC, AsfFieldKey.ISRC);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ISWC, AsfFieldKey.ISWC);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.IS_CLASSICAL, AsfFieldKey.IS_CLASSICAL);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.IS_COMPILATION, AsfFieldKey.IS_COMPILATION);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.IS_GREATEST_HITS, AsfFieldKey.IS_GREATEST_HITS);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.IS_HD, AsfFieldKey.IS_HD);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.IS_LIVE, AsfFieldKey.IS_LIVE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.IS_SOUNDTRACK, AsfFieldKey.IS_SOUNDTRACK);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.JAIKOZ_ID, AsfFieldKey.JAIKOZ_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.KEY, AsfFieldKey.INITIAL_KEY);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.LANGUAGE, AsfFieldKey.LANGUAGE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.LYRICIST, AsfFieldKey.LYRICIST);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.LYRICIST_SORT, AsfFieldKey.LYRICIST_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.LYRICS, AsfFieldKey.LYRICS);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MEDIA, AsfFieldKey.MEDIA);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MIXER, AsfFieldKey.MIXER);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MIXER_SORT, AsfFieldKey.MIXER_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD, AsfFieldKey.MOOD);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_ACOUSTIC, AsfFieldKey.MOOD_ACOUSTIC);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_AGGRESSIVE, AsfFieldKey.MOOD_AGGRESSIVE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_AROUSAL, AsfFieldKey.MOOD_AROUSAL);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_DANCEABILITY, AsfFieldKey.MOOD_DANCEABILITY);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_HAPPY, AsfFieldKey.MOOD_HAPPY);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_INSTRUMENTAL, AsfFieldKey.MOOD_INSTRUMENTAL);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_PARTY, AsfFieldKey.MOOD_PARTY);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_RELAXED, AsfFieldKey.MOOD_RELAXED);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_SAD, AsfFieldKey.MOOD_SAD);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOOD_VALENCE, AsfFieldKey.MOOD_VALENCE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOVEMENT, AsfFieldKey.MOVEMENT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOVEMENT_NO, AsfFieldKey.MOVEMENT_NO);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MOVEMENT_TOTAL, AsfFieldKey.MOVEMENT_TOTAL);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_ARTISTID, AsfFieldKey.MUSICBRAINZ_ARTISTID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_DISC_ID, AsfFieldKey.MUSICBRAINZ_DISC_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_ORIGINAL_RELEASE_ID, AsfFieldKey.MUSICBRAINZ_ORIGINAL_RELEASEID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_RELEASEARTISTID, AsfFieldKey.MUSICBRAINZ_RELEASEARTISTID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_RELEASEID, AsfFieldKey.MUSICBRAINZ_RELEASEID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_RELEASE_COUNTRY, AsfFieldKey.MUSICBRAINZ_RELEASE_COUNTRY);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_RELEASE_GROUP_ID, AsfFieldKey.MUSICBRAINZ_RELEASEGROUPID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_RELEASE_STATUS, AsfFieldKey.MUSICBRAINZ_RELEASE_STATUS);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_RELEASE_TRACK_ID, AsfFieldKey.MUSICBRAINZ_RELEASETRACKID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_RELEASE_TYPE, AsfFieldKey.MUSICBRAINZ_RELEASE_TYPE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_TRACK_ID, AsfFieldKey.MUSICBRAINZ_TRACK_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK, AsfFieldKey.MUSICBRAINZ_WORK);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_ID, AsfFieldKey.MUSICBRAINZ_WORKID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_RECORDING_WORK, AsfFieldKey.MUSICBRAINZ_RECORDING_WORK);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_RECORDING_WORK_ID, AsfFieldKey.MUSICBRAINZ_RECORDING_WORK_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL1, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL1);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL1_ID, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL1_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL1_TYPE, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL1_TYPE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL2, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL2);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL2_ID, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL2_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL2_TYPE, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL2_TYPE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL3, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL3);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL3_ID, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL3_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL3_TYPE, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL3_TYPE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL4, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL4);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL4_ID, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL4_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL4_TYPE, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL4_TYPE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL5, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL5);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL5_ID, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL5_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL5_TYPE, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL5_TYPE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL6, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL6);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL6_ID, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL6_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICBRAINZ_WORK_PART_LEVEL6_TYPE, AsfFieldKey.MUSICBRAINZ_WORK_PART_LEVEL6_TYPE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.MUSICIP_ID, AsfFieldKey.MUSICIP_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.OCCASION, AsfFieldKey.OCCASION);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.OPUS, AsfFieldKey.OPUS);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ORCHESTRA, AsfFieldKey.ORCHESTRA);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ORCHESTRA_SORT, AsfFieldKey.ORCHESTRA_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ORIGINAL_ALBUM, AsfFieldKey.ORIGINAL_ALBUM);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ORIGINAL_ARTIST, AsfFieldKey.ORIGINAL_ARTIST);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ORIGINAL_LYRICIST, AsfFieldKey.ORIGINAL_LYRICIST);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ORIGINAL_YEAR, AsfFieldKey.ORIGINAL_YEAR);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ORIGINALRELEASEDATE, AsfFieldKey.ORIGINALRELEASEDATE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.OVERALL_WORK, AsfFieldKey.OVERALL_WORK);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.PART, AsfFieldKey.PART);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.PART_NUMBER, AsfFieldKey.PART_NUMBER);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.PART_TYPE, AsfFieldKey.PART_TYPE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.PERFORMER, AsfFieldKey.PERFORMER);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.PERFORMER_NAME, AsfFieldKey.PERFORMER_NAME);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.PERFORMER_NAME_SORT, AsfFieldKey.PERFORMER_NAME_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.PERIOD, AsfFieldKey.PERIOD);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.PRODUCER, AsfFieldKey.PRODUCER);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.PRODUCER_SORT, AsfFieldKey.PRODUCER_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.QUALITY, AsfFieldKey.QUALITY);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.RANKING, AsfFieldKey.RANKING);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.RATING, AsfFieldKey.USER_RATING);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.RECORD_LABEL, AsfFieldKey.RECORD_LABEL);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.RECORDINGDATE, AsfFieldKey.RECORDINGDATE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.RECORDINGSTARTDATE, AsfFieldKey.RECORDINGSTARTDATE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.RECORDINGENDDATE, AsfFieldKey.RECORDINGENDDATE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.RECORDINGLOCATION, AsfFieldKey.RECORDINGLOCATION);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.REMIXER, AsfFieldKey.REMIXER);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ROONALBUMTAG, AsfFieldKey.ROONALBUMTAG);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.ROONTRACKTAG, AsfFieldKey.ROONTRACKTAG);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.SCRIPT, AsfFieldKey.SCRIPT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.SECTION, AsfFieldKey.SECTION);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.SINGLE_DISC_TRACK_NO, AsfFieldKey.SINGLE_DISC_TRACK_NO);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.SONGKONG_ID, AsfFieldKey.SONGKONG_ID);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.SUBTITLE, AsfFieldKey.SUBTITLE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TAGS, AsfFieldKey.TAGS);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TEMPO, AsfFieldKey.TEMPO);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TIMBRE, AsfFieldKey.TIMBRE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TITLE, AsfFieldKey.TITLE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TITLE_MOVEMENT, AsfFieldKey.TITLE_MOVEMENT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TITLE_SORT, AsfFieldKey.TITLE_SORT);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TONALITY, AsfFieldKey.TONALITY);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TRACK, AsfFieldKey.TRACK);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.TRACK_TOTAL, AsfFieldKey.TRACK_TOTAL);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.URL_DISCOGS_ARTIST_SITE, AsfFieldKey.URL_DISCOGS_ARTIST_SITE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.URL_DISCOGS_RELEASE_SITE, AsfFieldKey.URL_DISCOGS_RELEASE_SITE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.URL_LYRICS_SITE, AsfFieldKey.URL_LYRICS_SITE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.URL_OFFICIAL_ARTIST_SITE, AsfFieldKey.URL_OFFICIAL_ARTIST_SITE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.URL_OFFICIAL_RELEASE_SITE, AsfFieldKey.URL_OFFICIAL_RELEASE_SITE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.URL_WIKIPEDIA_ARTIST_SITE, AsfFieldKey.URL_WIKIPEDIA_ARTIST_SITE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.URL_WIKIPEDIA_RELEASE_SITE, AsfFieldKey.URL_WIKIPEDIA_RELEASE_SITE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.VERSION, AsfFieldKey.VERSION);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.WORK, AsfFieldKey.WORK);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.WORK_TYPE, AsfFieldKey.WORK_TYPE);
        tagFieldToAsfField.put(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.YEAR, AsfFieldKey.YEAR);

    }

    static
    {
        COMMON_FIELDS = new HashSet<AsfFieldKey>();
        COMMON_FIELDS.add(AsfFieldKey.ALBUM);
        COMMON_FIELDS.add(AsfFieldKey.AUTHOR);
        COMMON_FIELDS.add(AsfFieldKey.DESCRIPTION);
        COMMON_FIELDS.add(AsfFieldKey.GENRE);
        COMMON_FIELDS.add(AsfFieldKey.TITLE);
        COMMON_FIELDS.add(AsfFieldKey.TRACK);
        COMMON_FIELDS.add(AsfFieldKey.YEAR);
    }

    /**
     * @see #isCopyingFields()
     */
    private final boolean copyFields;

    /**
     * Creates an empty instance.
     */
    public AsfTag()
    {
        this(false);
    }

    /**
     * Creates an instance and sets the field conversion property.<br>
     *
     * @param copy look at {@link #isCopyingFields()}.
     */
    public AsfTag(final boolean copy)
    {
        super();
        this.copyFields = copy;
    }

    /**
     * Creates an instance and copies the fields of the source into the own
     * structure.<br>
     *
     * @param source source to read tag fields from.
     * @param copy   look at {@link #isCopyingFields()}.
     * @throws UnsupportedEncodingException {@link com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField#getRawContent()} which may be called
     */
    public AsfTag(final com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag source, final boolean copy) throws UnsupportedEncodingException
    {
        this(copy);
        copyFrom(source);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    // TODO introduce copy idea to all formats
    public void addField(final com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField field)
    {
        if (isValidField(field))
        {
            if (AsfFieldKey.isMultiValued(field.getId()))
            {
                super.addField(copyFrom(field));
            }
            else
            {
                super.setField(copyFrom(field));
            }
        }
    }

    /**
     * Creates a field for copyright and adds it.<br>
     *
     * @param copyRight copyright content
     */
    public void addCopyright(final String copyRight)
    {
        addField(createCopyrightField(copyRight));
    }

    /**
     * Creates a field for rating and adds it.<br>
     *
     * @param rating rating.
     */
    public void addRating(final String rating)
    {
        addField(createRatingField(rating));
    }

    /**
     * This method copies tag fields from the source.<br>
     *
     * @param source source to read tag fields from.
     */
    private void copyFrom(final com.wzz.forever_love_sword.api.jaudiotagger.tag.Tag source)
    {
        final Iterator<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> fieldIterator = source.getFields();
        // iterate over all fields
        while (fieldIterator.hasNext())
        {
            final com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField copy = copyFrom(fieldIterator.next());
            if (copy != null)
            {
                super.addField(copy);
            }
        }
    }

    /**
     * If {@link #isCopyingFields()} is <code>true</code>, Creates a copy of
     * <code>source</code>, if its not empty-<br>
     * However, plain {@link com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField} objects can only be transformed into
     * binary fields using their {@link com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField#getRawContent()} method.<br>
     *
     * @param source source field to copy.
     * @return A copy, which is as close to the source as possible, or
     *         <code>null</code> if the field is empty (empty byte[] or blank
     *         string}.
     */
    private com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField copyFrom(final com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField source)
    {
        com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField result;
        if (isCopyingFields())
        {
            if (source instanceof AsfTagField)
            {
                try
                {
                    result = (com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField) ((AsfTagField) source).clone();
                }
                catch (CloneNotSupportedException e)
                {
                    result = new AsfTagField(((AsfTagField) source).getDescriptor());
                }
            }
            else if (source instanceof com.wzz.forever_love_sword.api.jaudiotagger.tag.TagTextField)
            {
                final String content = ((TagTextField) source).getContent();
                result = new AsfTagTextField(source.getId(), content);
            }
            else
            {
                throw new RuntimeException("Unknown Asf Tag Field class:" // NOPMD
                        // by
                        // Christian
                        // Laireiter
                        // on
                        // 5/9/09
                        // 5:44
                        // PM
                        + source.getClass());
            }
        }
        else
        {
            result = source;
        }
        return result;
    }


    /**
     * Creates an {@link AsfTagCoverField} from given artwork
     *
     * @param artwork artwork to create a ASF field from.
     * @return ASF field capable of storing artwork.
     */
    public AsfTagCoverField createField(final Artwork artwork)
    {
        return new AsfTagCoverField(artwork.getBinaryData(), artwork.getPictureType(), artwork.getDescription(), artwork.getMimeType());
    }

    /**
     * Create artwork field
     *
     * @param data raw image data
     * @return creates a default ASF picture field with default
     *         {@linkplain PictureTypes#DEFAULT_ID picture type}.
     */
    public AsfTagCoverField createArtworkField(final byte[] data)
    {
        return new AsfTagCoverField(data, PictureTypes.DEFAULT_ID, null, null);
    }

    /**
     * Creates a field for storing the copyright.<br>
     *
     * @param content Copyright value.
     * @return {@link AsfTagTextField}
     */
    public AsfTagTextField createCopyrightField(final String content)
    {
        return new AsfTagTextField(AsfFieldKey.COPYRIGHT, content);
    }

    /**
     * Creates a field for storing the copyright.<br>
     *
     * @param content Rating value.
     * @return {@link AsfTagTextField}
     */
    public AsfTagTextField createRatingField(final String content)
    {
        return new AsfTagTextField(AsfFieldKey.RATING, content);
    }

    /**
     * Create tag text field using ASF key
     *
     * Uses the correct subclass for the key.<br>
     *
     * @param asfFieldKey field key to create field for.
     * @param value       string value for the created field.
     * @return text field with given content.
     */
    public AsfTagTextField createField(final AsfFieldKey asfFieldKey, final String value)
    {
        if (value == null)
        {
            throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
        }
        if (asfFieldKey == null)
        {
            throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
        }
        switch (asfFieldKey)
        {
            case COVER_ART:
                throw new UnsupportedOperationException("Cover Art cannot be created using this method");
            case BANNER_IMAGE:
                throw new UnsupportedOperationException("Banner Image cannot be created using this method");
            default:
                return new AsfTagTextField(asfFieldKey.getFieldName(), value);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AsfTagTextField createField(final com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey, final String... values) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        if (values == null || values[0] == null)
        {
            throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
        }
        if (genericKey == null)
        {
            throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
        }
        final AsfFieldKey asfFieldKey = tagFieldToAsfField.get(genericKey);
        if (asfFieldKey == null)
        {
            throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException(genericKey.toString());
        }
        return createField(asfFieldKey, values[0]);
    }

    /**
     * Removes all fields which are stored to the provided field key.
     *
     * @param fieldKey fields to remove.
     */
    public void deleteField(final AsfFieldKey fieldKey)
    {
        super.deleteField(fieldKey.getFieldName());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteField(final com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey fieldKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        if (fieldKey == null)
        {
            throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException();
        }
        super.deleteField(tagFieldToAsfField.get(fieldKey).getFieldName());
    }

    /**
     * {@inheritDoc}
     */
    public List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> getFields(final com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey fieldKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        if (fieldKey == null)
        {
            throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException();
        }
        AsfFieldKey asfKey = tagFieldToAsfField.get(fieldKey);
        if (asfKey == null)
        {
            throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException();
        }
        return super.getFields(asfKey.getFieldName());
    }

    /**
     * Maps the generic key to the ogg key and return the list of values for this field as strings
     *
     * @param genericKey
     * @return
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     */
    public List<String> getAll(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        AsfFieldKey asfFieldKey = tagFieldToAsfField.get(genericKey);
        if (asfFieldKey == null)
        {
            throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException();
        }
        return super.getAll(asfFieldKey.getFieldName());
    }

    /**
     * @return
     */
    public List<Artwork> getArtworkList()
    {
        final List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> coverartList = getFields(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.COVER_ART);
        final List<Artwork> artworkList = new ArrayList<Artwork>(coverartList.size());

        for (final com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField next : coverartList)
        {
            final AsfTagCoverField coverArt = (AsfTagCoverField) next;
            final Artwork artwork = ArtworkFactory.getNew();
            artwork.setBinaryData(coverArt.getRawImageData());
            artwork.setMimeType(coverArt.getMimeType());
            artwork.setDescription(coverArt.getDescription());
            artwork.setPictureType(coverArt.getPictureType());
            artworkList.add(artwork);
        }
        return artworkList;
    }

    /**
     * This method iterates through all stored fields.<br>
     * This method can only be used if this class has been created with field
     * conversion turned on.
     *
     * @return Iterator for iterating through ASF fields.
     */
    public Iterator<AsfTagField> getAsfFields()
    {
        if (!isCopyingFields())
        {
            throw new IllegalStateException("Since the field conversion is not enabled, this method cannot be executed");
        }
        return new AsfFieldIterator(getFields());
    }

    /**
     * Returns a list of stored copyrights.
     *
     * @return list of stored copyrights.
     */
    public List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> getCopyright()
    {
        return getFields(AsfFieldKey.COPYRIGHT.getFieldName());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getFirst(final com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        return getValue(genericKey, 0);
    }

    /**
     * Retrieve the first value that exists for this asfkey
     *
     * @param asfKey
     * @return
     * @throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
     */
    public String getFirst(AsfFieldKey asfKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        if (asfKey == null)
        {
            throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException();
        }
        return super.getFirst(asfKey.getFieldName());
    }

    /**
     * {@inheritDoc}
     */
    public String getValue(final com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey, int index) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        if (genericKey == null)
        {
            throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException();
        }
        return super.getItem(tagFieldToAsfField.get(genericKey).getFieldName(), index);
    }

    /**
     * Returns the Copyright.
     *
     * @return the Copyright.
     */
    public String getFirstCopyright()
    {
        return getFirst(AsfFieldKey.COPYRIGHT.getFieldName());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AsfTagField getFirstField(final com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException
    {
        if (genericKey == null)
        {
            throw new com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException();
        }
        return (AsfTagField) super.getFirstField(tagFieldToAsfField.get(genericKey).getFieldName());
    }

    /**
     * Returns the Rating.
     *
     * @return the Rating.
     */
    public String getFirstRating()
    {
        return getFirst(AsfFieldKey.RATING.getFieldName());
    }

    /**
     * Returns a list of stored ratings.
     *
     * @return list of stored ratings.
     */
    public List<com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField> getRating()
    {
        return getFields(AsfFieldKey.RATING.getFieldName());
    }

    /**
     * {@inheritDoc}
     * @param enc
     */
    @Override
    protected boolean isAllowedEncoding(final Charset enc)
    {
        return AsfHeader.ASF_CHARSET.name().equals(enc);
    }

    /**
     * If <code>true</code>, the {@link #copyFrom(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField)} method creates a
     * new {@link AsfTagField} instance and copies the content from the source.<br>
     * This method is utilized by {@link #addField(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField)} and
     * {@link #setField(com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField)}.<br>
     * So if <code>true</code> it is ensured that the {@link AsfTag} instance
     * has its own copies of fields, which cannot be modified after assignment
     * (which could pass some checks), and it just stores {@link AsfTagField}
     * objects.<br>
     * Only then {@link #getAsfFields()} can work. otherwise
     * {@link IllegalStateException} is thrown.
     *
     * @return state of field conversion.
     */
    public boolean isCopyingFields()
    {
        return this.copyFields;
    }

    /**
     * Check field is valid and can be added to this tag
     *
     * @param field field to add
     * @return <code>true</code> if field may be added.
     */
    // TODO introduce this concept to all formats
    private boolean isValidField(final com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField field)
    {
        if (field == null)
        {
            return false;
        }

        if (!(field instanceof AsfTagField))
        {
            return false;
        }

        return !field.isEmpty();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    // TODO introduce copy idea to all formats
    public void setField(final com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField field)
    {
        if (isValidField(field))
        {
            // Copy only occurs if flag setField
            super.setField(copyFrom(field));
        }
    }

    /**
     * Sets the copyright.<br>
     *
     * @param Copyright the copyright to set.
     */
    public void setCopyright(final String Copyright)
    {
        setField(createCopyrightField(Copyright));
    }

    /**
     * Sets the Rating.<br>
     *
     * @param rating the rating to set.
     */
    public void setRating(final String rating)
    {
        setField(createRatingField(rating));
    }

    /**
     *
     * @param genericKey
     * @return
     */
    public boolean hasField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey genericKey)
    {
        AsfFieldKey mp4FieldKey = tagFieldToAsfField.get(genericKey);
        return getFields(mp4FieldKey.getFieldName()).size() != 0;
    }

     /**
     *
     * @param asfFieldKey
     * @return
     */
    public boolean hasField(AsfFieldKey asfFieldKey)
    {
        return getFields(asfFieldKey.getFieldName()).size() != 0;
    }

    public com.wzz.forever_love_sword.api.jaudiotagger.tag.TagField createCompilationField(boolean value) throws com.wzz.forever_love_sword.api.jaudiotagger.tag.KeyNotFoundException, com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldDataInvalidException
    {
        return createField(com.wzz.forever_love_sword.api.jaudiotagger.tag.FieldKey.IS_COMPILATION,String.valueOf(value));
    }
}
