package com.google.android.libraries.wear.companion.contacts.impl;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzcr {
    private zzcr() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap.CompressFormat zzb() {
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String upperCase = "JPEG".toUpperCase(US);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        int iHashCode = upperCase.hashCode();
        if (iHashCode != 79369) {
            if (iHashCode != 2283624) {
                if (iHashCode == 2660252 && upperCase.equals("WEBP")) {
                    return Bitmap.CompressFormat.WEBP;
                }
            } else if (upperCase.equals("JPEG")) {
                return Bitmap.CompressFormat.JPEG;
            }
        } else if (upperCase.equals("PNG")) {
            return Bitmap.CompressFormat.PNG;
        }
        String str = zzcs.zzb;
        if (Log.isLoggable(str, 6)) {
            StringBuilder sb = new StringBuilder(upperCase.length() + 29);
            sb.append("Unknown compression format: ");
            sb.append(upperCase);
            sb.append(".");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public /* synthetic */ zzcr(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
