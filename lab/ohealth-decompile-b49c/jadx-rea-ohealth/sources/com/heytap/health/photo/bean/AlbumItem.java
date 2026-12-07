package com.heytap.health.photo.bean;

import com.oplus.aiunit.vision.f2b;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class AlbumItem {
    private static final String TAG = "AlbumItem";
    private int mCount;
    private String mCoverPath;
    private String mDate;
    private String mId;
    private String mKey;
    private String mName;

    public AlbumItem() {
    }

    public boolean equals(Object obj) {
        String str = this.mId;
        if (str != null) {
            try {
                return str.equals(((AlbumItem) obj).mId);
            } catch (Exception e) {
                f2b.v(TAG, "equals Exception " + e);
            }
        }
        return super.equals(obj);
    }

    public int getCount() {
        return this.mCount;
    }

    public String getCoverPath() {
        return this.mCoverPath;
    }

    public String getDate() {
        return this.mDate;
    }

    public String getId() {
        return this.mId;
    }

    public String getKey() {
        return this.mKey;
    }

    public String getName() {
        return this.mName;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public void setCount(int i) {
        this.mCount = i;
    }

    public void setCoverPath(String str) {
        this.mCoverPath = str;
    }

    public void setDate(String str) {
        this.mDate = str;
    }

    public void setId(String str) {
        this.mId = str;
    }

    public void setKey(String str) {
        this.mKey = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public String toString() {
        return "AlbumItem{mId='" + this.mId + "', mCoverPath='" + this.mCoverPath + "', mCount=" + this.mCount + ", mName='" + this.mName + "', mKey='" + this.mKey + "', mDate='" + this.mDate + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public AlbumItem(String str, String str2, int i, String str3, String str4, String str5) {
        this.mId = str;
        this.mCoverPath = str2;
        this.mCount = i;
        this.mName = str3;
        this.mKey = str4;
        this.mDate = str5;
    }
}
