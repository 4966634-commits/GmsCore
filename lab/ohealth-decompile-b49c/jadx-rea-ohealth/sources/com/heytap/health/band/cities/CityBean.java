package com.heytap.health.band.cities;

import android.database.Cursor;
import android.text.TextUtils;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.g73;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class CityBean implements Serializable {
    public static final String ALLSPELL = "full_spell";
    public static final String CITYID = "city_id";
    public static final String CONTINENT = "continent";
    public static final String FLAG = "flag";
    public static final String FLAG2 = "flag2";
    public static final String FLETTER = "first_letter";
    public static final String FSPELL = "first_spell";
    public static final String INDEX = "city_index";
    public static final String LAT = "latitude";
    public static final String LOCALE = "locale";
    public static final String LON = "longitude";
    public static final String NAME = "name";
    public static final String POS = "pos";
    public static final String RAWOFFSET = "raw_offset";
    public static final String REGION = "region";
    public static final String SORTORDER = "sort_order";
    public static final String TIMEZONEID = "timezone_id";
    private final int city_id;
    private final int city_index;
    private final String continent;
    private final String first_letter;
    private final String first_spell;
    private final int flag;
    private final int flag2;
    private final String full_spell;
    private final float latitude;
    private final String locale;
    private final float longitude;
    private final String name;
    public String nameEn;
    private final int pos;
    private final int raw_offset;
    private final String region;
    private final int sort_order;
    private final String timezone_id;

    public CityBean(Cursor cursor) {
        this.city_id = cursor.getInt(cursor.getColumnIndex("city_id"));
        this.name = cursor.getString(cursor.getColumnIndex("name"));
        this.first_letter = cursor.getString(cursor.getColumnIndex(FLETTER));
        this.city_index = cursor.getInt(cursor.getColumnIndex(INDEX));
        this.timezone_id = cursor.getString(cursor.getColumnIndex(TIMEZONEID));
        this.raw_offset = cursor.getInt(cursor.getColumnIndex(RAWOFFSET));
        this.latitude = cursor.getFloat(cursor.getColumnIndex("latitude"));
        this.longitude = cursor.getFloat(cursor.getColumnIndex("longitude"));
        this.first_spell = cursor.getString(cursor.getColumnIndex(FSPELL));
        this.full_spell = cursor.getString(cursor.getColumnIndex(ALLSPELL));
        this.flag = cursor.getInt(cursor.getColumnIndex(FLAG));
        this.flag2 = cursor.getInt(cursor.getColumnIndex(FLAG2));
        this.sort_order = cursor.getInt(cursor.getColumnIndex(SORTORDER));
        this.pos = cursor.getInt(cursor.getColumnIndex(POS));
        this.locale = cursor.getString(cursor.getColumnIndex(LOCALE));
        this.region = cursor.getString(cursor.getColumnIndex("region"));
        this.continent = cursor.getString(cursor.getColumnIndex(CONTINENT));
    }

    public static String getALLSPELL() {
        return ALLSPELL;
    }

    public static String getCITYID() {
        return "city_id";
    }

    public static String getCONTINENT() {
        return CONTINENT;
    }

    public static String getFLAG() {
        return FLAG;
    }

    public static String getFLAG2() {
        return FLAG2;
    }

    public static String getFLETTER() {
        return FLETTER;
    }

    public static String getFSPELL() {
        return FSPELL;
    }

    public static String getINDEX() {
        return INDEX;
    }

    public static String getLAT() {
        return "latitude";
    }

    public static String getLOCALE() {
        return LOCALE;
    }

    public static String getLON() {
        return "longitude";
    }

    public static String getNAME() {
        return "name";
    }

    public static String getPOS() {
        return POS;
    }

    public static String getRAWOFFSET() {
        return RAWOFFSET;
    }

    public static String getREGION() {
        return "region";
    }

    public static String getSORTORDER() {
        return SORTORDER;
    }

    public static String getTIMEZONEID() {
        return TIMEZONEID;
    }

    public int getCity_id() {
        return this.city_id;
    }

    public int getCity_index() {
        return this.city_index;
    }

    public String getContinent() {
        return this.continent;
    }

    public String getDisplayName() {
        String strC = new g73().c(this);
        this.nameEn = strC;
        if (TextUtils.isEmpty(strC)) {
            this.nameEn = this.name;
        }
        String str = this.nameEn.split(Consistents.CONTACT_DOS)[0];
        this.nameEn = str;
        return str.replaceAll("[^\\x20-\\x7e]", "");
    }

    public String getFirst_letter() {
        return this.first_letter;
    }

    public String getFirst_spell() {
        return this.first_spell;
    }

    public int getFlag() {
        return this.flag;
    }

    public int getFlag2() {
        return this.flag2;
    }

    public String getFull_spell() {
        return this.full_spell;
    }

    public float getLatitude() {
        return this.latitude;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getLocaleName() {
        String strB = new g73().b(this);
        return strB == null ? "" : strB;
    }

    public float getLongitude() {
        return this.longitude;
    }

    public String getName() {
        return this.name;
    }

    public int getPos() {
        return this.pos;
    }

    public int getRaw_offset() {
        return this.raw_offset;
    }

    public String getRegion() {
        return this.region;
    }

    public int getSort_order() {
        return this.sort_order;
    }

    public String getTimezone_id() {
        return this.timezone_id;
    }

    public String toString() {
        return "CityBean{city_id=" + this.city_id + ", name='" + this.name + "', first_letter='" + this.first_letter + "', city_index=" + this.city_index + ", timezone_id='" + this.timezone_id + "', raw_offset=" + this.raw_offset + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", first_spell='" + this.first_spell + "', full_spell='" + this.full_spell + "', flag=" + this.flag + ", flag2=" + this.flag2 + ", sort_order=" + this.sort_order + ", pos=" + this.pos + ", locale='" + this.locale + "', region='" + this.region + "', continent='" + this.continent + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
