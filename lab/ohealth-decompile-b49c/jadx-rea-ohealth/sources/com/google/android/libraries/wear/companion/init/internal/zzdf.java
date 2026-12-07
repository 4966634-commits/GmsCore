package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.libraries.wear.companion.incomingcall.listener.PhoneStateReceiver;

/* loaded from: classes4.dex */
final class zzdf implements com.google.android.libraries.wear.companion.incomingcall.listener.zzt {
    private final zzbg zza;
    private final zzdf zzb = this;

    public zzdf(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        PhoneStateReceiver phoneStateReceiver = (PhoneStateReceiver) obj;
        zzbg zzbgVar = this.zza;
        phoneStateReceiver.zza = zzix.zzd(zzbgVar.zzK());
        phoneStateReceiver.zzb = zzbgVar.zzq();
    }
}
