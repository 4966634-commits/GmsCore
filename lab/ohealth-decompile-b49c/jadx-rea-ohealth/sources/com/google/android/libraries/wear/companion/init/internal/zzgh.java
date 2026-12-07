package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.libraries.wear.companion.setup.status.impl.PersistentSetupStatusReceiver;

/* loaded from: classes4.dex */
final class zzgh implements com.google.android.libraries.wear.companion.setup.status.impl.zze {
    private final zzhv zza;
    private final zzgh zzb = this;

    public zzgh(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        ((PersistentSetupStatusReceiver) obj).zzb = (com.google.android.libraries.wear.companion.setup.status.impl.zzg) this.zza.zzcW.zzb();
    }
}
