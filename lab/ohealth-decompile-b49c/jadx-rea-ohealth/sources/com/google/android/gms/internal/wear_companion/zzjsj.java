package com.google.android.gms.internal.wear_companion;

import java.util.HashSet;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public final class zzjsj {
    public static HashSet zza(int i) {
        return new HashSet(zzc(i));
    }

    public static LinkedHashMap zzb(int i) {
        return new LinkedHashMap(zzc(i));
    }

    private static int zzc(int i) {
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }
}
