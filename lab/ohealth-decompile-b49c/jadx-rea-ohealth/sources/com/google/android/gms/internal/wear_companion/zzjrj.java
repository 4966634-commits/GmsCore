package com.google.android.gms.internal.wear_companion;

import java.util.Map;

/* loaded from: classes3.dex */
final class zzjrj {
    public static final zzjrg zza(double d, double d2, Map map) {
        int i = 100;
        int i2 = 0;
        while (i2 < i) {
            int i3 = (i2 + i) / 2;
            double dZzb = zzb(i3, d, d2, map);
            int i4 = i3 + 1;
            double dZzb2 = zzb(i4, d, d2, map);
            if (zzb(i3, d, d2, map) >= d2 - 0.01d) {
                if (Math.abs(i2 - 50) < Math.abs(i - 50)) {
                    i = i3;
                } else {
                    if (i2 == i3) {
                        return zzjrg.zza(d, d2, i2);
                    }
                    i2 = i3;
                }
            } else if (dZzb < dZzb2) {
                i2 = i4;
            } else {
                i = i3;
            }
        }
        return zzjrg.zza(d, d2, i2);
    }

    private static final double zzb(int i, double d, double d2, Map map) {
        Integer numValueOf = Integer.valueOf(i);
        if (map.get(numValueOf) == null) {
            map.put(numValueOf, Double.valueOf(zzjrg.zza(d, 200.0d, i).zzd()));
        }
        return ((Double) map.get(numValueOf)).doubleValue();
    }
}
