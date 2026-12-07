package com.google.android.gms.internal.wear_companion;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzns {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    private static final /* synthetic */ int[] zzh = {zza, zzb, zzc, zzd, zze, zzf};
    private static final zzjjz zzg = new zznq();

    public static String toString$ar$edu$9c249966_0(int i) {
        if (i != 0) {
            return Integer.toString(i - 1);
        }
        throw null;
    }

    public static int[] values$ar$edu$1494c229_0() {
        return new int[]{zza, zzb, zzc, zzd, zze, zzf};
    }

    public static /* synthetic */ String zza(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "ACTIVATED";
            case 3:
                return "ACTIVATING";
            case 4:
                return "DEACTIVATED";
            case 5:
                return "DEACTIVATED_NO_REUSE";
            case 6:
                return "DEACTIVATED_PROFILE_MISMATCH";
            default:
                return AbstractJsonLexerKt.NULL;
        }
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
        if (i == 4) {
            return zze;
        }
        if (i != 5) {
            return 0;
        }
        return zzf;
    }
}
