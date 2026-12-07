package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.libraries.wear.companion.dumplogger.writer.DumpLogReceiver;

/* loaded from: classes4.dex */
final class zzbx implements com.google.android.libraries.wear.companion.dumplogger.writer.zzb {
    private final zzbg zza;
    private final zzbx zzb = this;

    public zzbx(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        ((DumpLogReceiver) obj).zza = (com.google.android.libraries.wear.companion.dumplogger.writer.zzd) this.zza.zzfa.zzb();
    }
}
