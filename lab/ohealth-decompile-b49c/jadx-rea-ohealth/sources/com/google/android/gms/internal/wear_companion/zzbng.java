package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import androidx.annotation.Size;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@JvmInline
@SuppressLint({"LogTagMismatch"})
/* loaded from: classes3.dex */
public final class zzbng {
    public static final zzbnf zza = new zzbnf(null);

    public static final String zza(String[] strArr) {
        return strArr[1];
    }

    public static final void zzb(String[] strArr, String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        strArr[1] = prefix;
    }

    public static final /* synthetic */ String[] zzc(String[] strArr) {
        zzd(strArr);
        return strArr;
    }

    private static String[] zzd(@Size(2) String[] strArr) {
        if (StringsKt.isBlank(strArr[0])) {
            throw new IllegalArgumentException("The log tag must not be empty");
        }
        if (strArr[0].length() <= 23) {
            return strArr;
        }
        StringBuilder sb = new StringBuilder(strArr.toString().length() + 51);
        sb.append("The log tag must be shorter than 23 characters: ");
        sb.append(strArr);
        sb.append("[0]");
        throw new IllegalArgumentException(sb.toString());
    }

    public final boolean equals(Object obj) {
        throw null;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        throw null;
    }
}
