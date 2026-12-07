package com.google.android.gms.internal.wear_companion;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbsr implements zzjsm {
    private final zzjss zza;

    private zzbsr(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbsr zzc(zzjss zzjssVar) {
        return new zzbsr(zzjssVar);
    }

    public static DevicePolicyManager zzd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("device_policy");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) systemService;
        zzjsr.zzb(devicePolicyManager);
        return devicePolicyManager;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final DevicePolicyManager zzb() {
        return zzd((Context) this.zza.zzb());
    }
}
