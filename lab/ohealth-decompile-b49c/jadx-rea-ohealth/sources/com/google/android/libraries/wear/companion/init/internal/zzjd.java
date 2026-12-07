package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjsr;
import com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration;

/* loaded from: classes4.dex */
public final class zzjd implements zzjsm {
    private final zziw zza;

    private zzjd(zziw zziwVar) {
        this.zza = zziwVar;
    }

    public static zzjd zzc(zziw zziwVar) {
        return new zzjd(zziwVar);
    }

    public static MemoryOptimizationConfiguration zzd(zziw zziwVar) {
        MemoryOptimizationConfiguration memoryOptimizationConfigurationZzh = zziwVar.zzh();
        zzjsr.zzb(memoryOptimizationConfigurationZzh);
        return memoryOptimizationConfigurationZzh;
    }

    public final MemoryOptimizationConfiguration zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
