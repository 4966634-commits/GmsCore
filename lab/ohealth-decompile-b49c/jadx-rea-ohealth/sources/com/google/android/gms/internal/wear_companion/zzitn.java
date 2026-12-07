package com.google.android.gms.internal.wear_companion;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzitn extends RuntimeException {
    private zzitn(String str, String str2) {
        super(str);
    }

    public static zzitn zza(String str, String str2, int i, int i2) {
        return new zzitn(zze(str, str2, i, i2), str2);
    }

    public static zzitn zzb(String str, String str2, int i) {
        return new zzitn(zze(str, str2, i, i + 1), str2);
    }

    public static zzitn zzc(String str, String str2, int i) {
        return new zzitn(zze(str, str2, i, -1), str2);
    }

    public static zzitn zzd(String str, String str2) {
        return new zzitn(str, str2);
    }

    private static String zze(String str, String str2, int i, int i2) {
        if (i2 < 0) {
            i2 = str2.length();
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(": ");
        if (i > 8) {
            sb.append("...");
            sb.append((CharSequence) str2, i - 5, i);
        } else {
            sb.append((CharSequence) str2, 0, i);
        }
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append(str2.substring(i, i2));
        sb.append(AbstractJsonLexerKt.END_LIST);
        if (str2.length() - i2 > 8) {
            sb.append((CharSequence) str2, i2, i2 + 5);
            sb.append("...");
        } else {
            sb.append((CharSequence) str2, i2, str2.length());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
