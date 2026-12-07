package com.google.android.gms.internal.wear_companion;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class zzjad {
    public static final zzjad zza = new zzjad("", "", false);
    public static final zzjad zzb = new zzjad("\n", "  ", true);
    private final String zzc;
    private final String zzd;
    private final boolean zze;

    private zzjad(String str, String str2, boolean z) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.zzc = str;
        this.zzd = str2;
        this.zze = z;
    }

    public final String zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zzd;
    }

    public final boolean zzc() {
        return this.zze;
    }
}
