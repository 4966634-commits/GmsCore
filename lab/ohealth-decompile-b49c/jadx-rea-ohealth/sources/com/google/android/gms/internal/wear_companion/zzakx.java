package com.google.android.gms.internal.wear_companion;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzakx {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final /* synthetic */ int[] zzg = {zza, zzb, zzc, zzd, zze};
    private static final zzjjz zzf = new zzakv();

    public static int[] values$ar$edu$1b57d5b1_0() {
        return new int[]{zza, zzb, zzc, zzd, zze};
    }

    public static /* synthetic */ String zza(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? AbstractJsonLexerKt.NULL : "KYANITE" : "IOLITE" : "FELDSPAR" : "EMERALD_AND_BELOW" : "VERSION_UNKNOWN";
    }

    public static int zzb(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static int zzc(int i) {
        if (i == 0) {
            return zza;
        }
        if (i == 1) {
            return zzb;
        }
        if (i == 2) {
            return zzc;
        }
        if (i == 3) {
            return zzd;
        }
        if (i != 4) {
            return 0;
        }
        return zze;
    }
}
