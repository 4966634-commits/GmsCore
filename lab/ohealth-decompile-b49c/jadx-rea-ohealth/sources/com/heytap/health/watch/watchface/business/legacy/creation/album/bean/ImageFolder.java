package com.heytap.health.watch.watchface.business.legacy.creation.album.bean;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.hnp;
import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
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
                hnp.b("ImageFolder", "[equals] --> " + e.getMessage());
            }
        }
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    @NonNull
    public String toString() {
        return "ImageFolder{mName='" + this.mName + "', mPath='" + this.mPath + "', mCover=" + this.mCover + ", mImages=" + this.mImages + AbstractJsonLexerKt.END_OBJ;
    }
}
