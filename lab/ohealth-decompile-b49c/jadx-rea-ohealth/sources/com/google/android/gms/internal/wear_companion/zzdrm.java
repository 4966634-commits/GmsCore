package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdrm implements zzjsm {
    private final zzjss zza;

    private zzdrm(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdrm zza(zzjss zzjssVar) {
        return new zzdrm(zzjssVar);
    }

    public static zzdrl zzd(zzdsk sdkConfigurationRestricted) {
        Intrinsics.checkNotNullParameter(sdkConfigurationRestricted, "sdkConfigurationRestricted");
        return sdkConfigurationRestricted.zzb().zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzdrl zzb() {
        return zzd((zzdsk) this.zza.zzb());
    }
}
