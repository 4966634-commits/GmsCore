package com.heytap.health.watch.watchface.business.album.bean;

import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class ImageFolder {
    public static final String TAG = "ImageFolder";
    public ImageItem mCover;
    public ArrayList<ImageItem> mImages;
    public String mName;
    public String mPath;

    public boolean equals(Object obj) {
        String str = this.mPath;
        if (str != null && this.mName != null) {
            try {
                ImageFolder imageFolder = (ImageFolder) obj;
                if (str.equalsIgnoreCase(imageFolder.mPath)) {
                    return this.mName.equalsIgnoreCase(imageFolder.mName);
                }
                return false;
            } catch (ClassCastException e) {
                f2b.g("ImageFolder", e.getMessage());
                f2b.g("ImageFolder", "[equals] --> " + e.getMessage());
            }
        }
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return "ImageFolder{mName='" + this.mName + "', mPath='" + this.mPath + "', mCover=" + this.mCover + ", mImages=" + this.mImages + AbstractJsonLexerKt.END_OBJ;
    }
}
