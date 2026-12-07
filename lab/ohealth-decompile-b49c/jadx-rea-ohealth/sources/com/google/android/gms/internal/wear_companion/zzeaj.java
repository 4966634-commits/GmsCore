package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;

/* loaded from: classes3.dex */
public final class zzeaj implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzeaj(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzeaj zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzeaj(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeai zzb() {
        return new zzeai((zzbhg) this.zza.zzb(), (ISdkConfiguration) this.zzb.zzb());
    }
}
