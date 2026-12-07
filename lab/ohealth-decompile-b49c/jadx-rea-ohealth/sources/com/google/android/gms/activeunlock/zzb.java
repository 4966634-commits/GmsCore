package com.google.android.gms.activeunlock;

import com.google.android.gms.common.Feature;

/* loaded from: classes3.dex */
public final class zzb {
    public static final Feature zza;
    public static final Feature zzb;
    public static final Feature[] zzc;

    static {
        Feature feature = new Feature("GET_SETTINGS_TILE_STATE", 1L);
        zza = feature;
        Feature feature2 = new Feature("IS_ENROLLED_AS_ASSOCIATED_DEVICE", 1L);
        zzb = feature2;
        zzc = new Feature[]{feature, feature2};
    }
}
