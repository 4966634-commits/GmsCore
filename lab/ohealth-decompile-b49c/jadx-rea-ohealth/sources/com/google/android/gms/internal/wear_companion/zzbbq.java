package com.google.android.gms.internal.wear_companion;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzbbq {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final /* synthetic */ int[] zzd = {zza, zzb, zzc};

    public static int[] values$ar$edu$8d1a8a97_0() {
        return new int[]{zza, zzb, zzc};
    }

    public static /* synthetic */ String zza(int i) {
        return i != 1 ? i != 2 ? i != 3 ? AbstractJsonLexerKt.NULL : "FAILED" : "SUCCEEDED" : "UNKNOWN";
    }
}
