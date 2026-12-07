package com.oplus.aiunit.vision;

import android.content.res.TypedArray;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes10.dex */
public class vc0 {
    public static boolean a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, boolean z) {
        try {
            return !e(xmlPullParser, str) ? z : typedArray.getBoolean(i, z);
        } catch (Exception unused) {
            f2b.g("AndroidTypedArrayUtils", "AndroidTypedArrayUtils getNamedBoolean --> error");
            return z;
        }
    }

    public static int b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        try {
            return !e(xmlPullParser, str) ? i2 : typedArray.getColor(i, i2);
        } catch (Exception unused) {
            f2b.g("AndroidTypedArrayUtils", "AndroidTypedArrayUtils getNamedColor --> error");
            return i2;
        }
    }

    public static float c(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, float f) {
        try {
            return !e(xmlPullParser, str) ? f : typedArray.getFloat(i, f);
        } catch (Exception unused) {
            f2b.g("AndroidTypedArrayUtils", "AndroidTypedArrayUtils getNamedFloat --> error");
            return f;
        }
    }

    public static int d(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        try {
            if (e(xmlPullParser, str)) {
                return typedArray.getInt(i, -1);
            }
            return -1;
        } catch (Exception unused) {
            f2b.g("AndroidTypedArrayUtils", "AndroidTypedArrayUtils getNamedInt --> error");
            return -1;
        }
    }

    public static boolean e(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }
}
