package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjsr;
import com.google.android.libraries.wear.companion.init.configuration.CdmConfiguration;

/* loaded from: classes4.dex */
public final class zziy implements zzjsm {
    private final zziw zza;

    private zziy(zziw zziwVar) {
        this.zza = zziwVar;
    }

    public static zziy zzc(zziw zziwVar) {
        return new zziy(zziwVar);
    }

    public static CdmConfiguration zzd(zziw zziwVar) {
        CdmConfiguration cdmConfigurationZzg = zziwVar.zzg();
        zzjsr.zzb(cdmConfigurationZzg);
        return cdmConfigurationZzg;
    }

    public final CdmConfiguration zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
