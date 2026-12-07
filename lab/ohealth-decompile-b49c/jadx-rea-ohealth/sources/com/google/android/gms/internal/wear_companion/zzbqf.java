package com.google.android.gms.internal.wear_companion;

import android.view.accessibility.AccessibilityManager;

/* loaded from: classes3.dex */
public final class zzbqf implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzbqf(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzbqf zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzbqf(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzbqe((zzgzz) this.zza.zzb(), (AccessibilityManager) this.zzb.zzb(), ((zzbmu) this.zzc).zzb());
    }
}
