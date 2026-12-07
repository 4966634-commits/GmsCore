package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjsr;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;

/* loaded from: classes4.dex */
public final class zzjh implements zzjsm {
    private final zziw zza;

    private zzjh(zziw zziwVar) {
        this.zza = zziwVar;
    }

    public static zzjh zzc(zziw zziwVar) {
        return new zzjh(zziwVar);
    }

    public static StyleConfiguration zzd(zziw zziwVar) {
        StyleConfiguration styleConfigurationZze = zziwVar.zze();
        zzjsr.zzb(styleConfigurationZze);
        return styleConfigurationZze;
    }

    public final StyleConfiguration zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
