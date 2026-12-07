package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjsr;
import com.google.android.libraries.wear.companion.init.configuration.ConnectConfiguration;

/* loaded from: classes4.dex */
public final class zziz implements zzjsm {
    private final zziw zza;

    private zziz(zziw zziwVar) {
        this.zza = zziwVar;
    }

    public static zziz zzc(zziw zziwVar) {
        return new zziz(zziwVar);
    }

    public static ConnectConfiguration zzd(zziw zziwVar) {
        ConnectConfiguration connectConfigurationZzi = zziwVar.zzi();
        zzjsr.zzb(connectConfigurationZzi);
        return connectConfigurationZzi;
    }

    public final ConnectConfiguration zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
