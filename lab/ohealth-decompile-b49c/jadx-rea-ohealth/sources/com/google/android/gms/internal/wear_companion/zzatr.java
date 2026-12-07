package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzatr {
    public static final int zza = 2;
    public static final int zzb = 3;
    public static final int zzc = 4;
    public static final int zzd = 1;
    private static final /* synthetic */ int[] zzf = {zza, zzb, zzc, zzd};
    private static final zzjjz zze = new zzatq();

    public static int[] values$ar$edu$4c1980f2_0() {
        return new int[]{zza, zzb, zzc, zzd};
    }

    public static int zza(int i) {
        if (i == 0) {
            throw null;
        }
        if (i != zzd) {
            return i - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
