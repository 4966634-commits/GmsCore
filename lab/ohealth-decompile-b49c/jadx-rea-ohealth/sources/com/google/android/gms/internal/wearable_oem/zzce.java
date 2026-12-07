package com.google.android.gms.internal.wearable_oem;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzce {
    static final zzce zza = new zzce(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private final Map zzd;

    public zzce() {
        this.zzd = new HashMap();
    }

    public static zzce zza() {
        int i = zzbj.zza;
        return zza;
    }

    public final zzcq zzb(zzdx zzdxVar, int i) {
        return (zzcq) this.zzd.get(new zzcd(zzdxVar, i));
    }

    public zzce(boolean z) {
        this.zzd = Collections.EMPTY_MAP;
    }
}
