package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes3.dex */
public final class zzhxf implements zzjsm {
    private final zzjss zza;

    private zzhxf(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzhxf zzc(zzjss zzjssVar) {
        return new zzhxf(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzhxe zzb() {
        return new zzhxe((WatchApi) this.zza.zzb());
    }
}
