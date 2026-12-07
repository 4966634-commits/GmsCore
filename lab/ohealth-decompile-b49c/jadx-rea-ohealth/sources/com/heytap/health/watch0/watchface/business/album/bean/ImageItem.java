package com.heytap.health.watch0.watchface.business.album.bean;

import com.oplus.aiunit.vision.hnp;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class ImageItem {
    public static final String TAG = "ImageItem";
    public long mAddTime;
    public int mHeight;
    public long mId;
    public boolean mIsGray;
    public String mMimeType;
    public String mName;
    public String mPath;
    public long mSize;
    public String mUriPath;
    public int mWidth;

    public boolean equals(Object obj) {
        String str;
        String str2 = this.mPath;
        if (str2 != null) {
            try {
                ImageItem imageItem = (ImageItem) obj;
                if (imageItem != null && (str = imageItem.mPath) != null) {
                    return str2.equalsIgnoreCase(str);
                }
                return false;
            } catch (ClassCastException e) {
                hnp.b("ImageItem", "[equals] --> " + e.getMessage());
            }
        }
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return "ImageItem{mId=" + this.mId + ", mUriPath='" + this.mUriPath + "', mName='" + this.mName + "', mPath='" + this.mPath + "', mSize=" + this.mSize + ", mWidth=" + this.mWidth + ", mHeight=" + this.mHeight + ", mMimeType='" + this.mMimeType + "', mAddTime=" + this.mAddTime + ", mIsGray=" + this.mIsGray + AbstractJsonLexerKt.END_OBJ;
    }
}
