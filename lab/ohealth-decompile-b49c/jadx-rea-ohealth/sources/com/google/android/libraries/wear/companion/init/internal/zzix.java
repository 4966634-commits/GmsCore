package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjsr;
import com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration;

/* loaded from: classes4.dex */
public final class zzix implements zzjsm {
    private final zziw zza;

    private zzix(zziw zziwVar) {
        this.zza = zziwVar;
    }

    public static zzix zzc(zziw zziwVar) {
        return new zzix(zziwVar);
    }

    public static CallBridgingConfiguration zzd(zziw zziwVar) {
        CallBridgingConfiguration callBridgingConfigurationZzf = zziwVar.zzf();
        zzjsr.zzb(callBridgingConfigurationZzf);
        return callBridgingConfigurationZzf;
    }

    public final CallBridgingConfiguration zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
