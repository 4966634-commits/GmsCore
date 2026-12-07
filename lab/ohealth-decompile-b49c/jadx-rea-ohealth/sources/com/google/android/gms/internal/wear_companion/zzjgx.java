package com.google.android.gms.internal.wear_companion;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzjgx {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    public static final int zzi = 9;
    public static final int zzj = 10;
    private static final /* synthetic */ int[] zzk = {zza, zzb, zzc, zzd, zze, zzf, zzg, zzh, zzi, zzj};

    public static int[] values$ar$edu$d29701c4_0() {
        return new int[]{zza, zzb, zzc, zzd, zze, zzf, zzg, zzh, zzi, zzj};
    }

    public static /* synthetic */ String zza(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return AbstractJsonLexerKt.NULL;
        }
    }
}
