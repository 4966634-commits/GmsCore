package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.libraries.wear.companion.dumplogger.writer.DumpLogReceiver;

/* loaded from: classes4.dex */
final class zzfj implements com.google.android.libraries.wear.companion.dumplogger.writer.zzb {
    private final zzhv zza;
    private final zzfj zzb = this;

    public zzfj(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        ((DumpLogReceiver) obj).zza = (com.google.android.libraries.wear.companion.dumplogger.writer.zzd) this.zza.zzdK.zzb();
    }
}
