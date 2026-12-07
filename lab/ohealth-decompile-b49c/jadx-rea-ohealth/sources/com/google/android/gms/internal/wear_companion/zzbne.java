package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import android.util.Log;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbne {
    private static final boolean zza = Intrinsics.areEqual(Build.TYPE, "user");

    public static final boolean zza() {
        return zza;
    }

    @PublishedApi
    public static final String zzb(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (tag.length() <= 23) {
            return tag;
        }
        String strSubstring = tag.substring(0, 23);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int length = tag.length();
        int length2 = tag.length();
        StringBuilder sb = new StringBuilder(length2 + 32 + String.valueOf(length).length() + 76 + String.valueOf(strSubstring).length() + 1);
        sb.append("Log tag \"");
        sb.append(tag);
        sb.append("\" length is too large (");
        sb.append(length);
        sb.append(" > 23) which will cause crashes on pre-O devices. It has been truncated to \"");
        sb.append(strSubstring);
        sb.append("\"");
        Log.w(strSubstring, sb.toString());
        return strSubstring;
    }
}
