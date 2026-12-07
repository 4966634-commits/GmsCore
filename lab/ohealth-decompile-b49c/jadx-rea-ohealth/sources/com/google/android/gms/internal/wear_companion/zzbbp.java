package com.google.android.gms.internal.wear_companion;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzbbp {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final /* synthetic */ int[] zze = {zza, zzb, zzc, zzd};

    public static int[] values$ar$edu$d6f6539c_0() {
        return new int[]{zza, zzb, zzc, zzd};
    }

    public static /* synthetic */ String zza(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? AbstractJsonLexerKt.NULL : "FAILURE_REASON_INVALID_CONFIGURATION" : "FAILURE_REASON_AUTH_ERROR" : "FAILURE_REASON_GENERIC" : "FAILURE_REASON_UNKNOWN";
    }
}
