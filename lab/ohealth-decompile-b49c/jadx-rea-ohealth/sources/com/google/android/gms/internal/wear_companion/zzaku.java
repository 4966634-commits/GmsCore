package com.google.android.gms.internal.wear_companion;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzaku {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final /* synthetic */ int[] zzd = {zza, zzb};
    private static final zzjjz zzc = new zzaks();

    public static int[] values$ar$edu$a59fe340_0() {
        return new int[]{zza, zzb};
    }

    public static /* synthetic */ String zza(int i) {
        return i != 1 ? i != 2 ? AbstractJsonLexerKt.NULL : "V1" : "UNKNOWN";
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
        if (i != 1) {
            return 0;
        }
        return zzb;
    }
}
