package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjrl {
    public static final double[] zza(int i) {
        double[] dArrZzf = zzjrz.zzf(i);
        return new double[]{dArrZzf[0], dArrZzf[1], dArrZzf[2]};
    }

    public static final double zzb(double[] dArr, double[] dArr2) {
        double d = dArr[0] - dArr2[0];
        double d2 = dArr[1] - dArr2[1];
        double d3 = dArr[2] - dArr2[2];
        return (d * d) + (d2 * d2) + (d3 * d3);
    }
}
