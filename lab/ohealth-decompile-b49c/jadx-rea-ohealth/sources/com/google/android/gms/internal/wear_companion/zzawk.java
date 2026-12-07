package com.google.android.gms.internal.wear_companion;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzawk {
    public static final int zza = 2;
    public static final int zzb = 3;
    public static final int zzc = 4;
    public static final int zzd = 5;
    public static final int zze = 1;
    private static final /* synthetic */ int[] zzg = {zza, zzb, zzc, zzd, zze};
    private static final zzjjz zzf = new zzawj();

    public static int[] values$ar$edu$d6f8f10a_0() {
        return new int[]{zza, zzb, zzc, zzd, zze};
    }

    public static /* synthetic */ String zza(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? AbstractJsonLexerKt.NULL : "ERROR_MULTIPLE_FAVORITES_NOT_OPTED_IN" : "ERROR_INVALID_ARGUMENTS" : "ERROR_UNKNOWN" : "SUCCESS" : "UNRECOGNIZED";
    }
}
