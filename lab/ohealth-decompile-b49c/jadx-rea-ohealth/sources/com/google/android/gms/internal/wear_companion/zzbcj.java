package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.ImmutableList;

/* loaded from: classes3.dex */
public abstract class zzbcj {
    public static zzbcj zzc(String str, zzm... zzmVarArr) {
        return new zzbcc(str, ImmutableList.copyOf(zzmVarArr));
    }

    public abstract String zza();

    public abstract ImmutableList zzb();
}
