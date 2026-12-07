package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.libraries.wear.companion.wifi.WifiEntryActivity;

/* loaded from: classes4.dex */
final class zzdv implements com.google.android.libraries.wear.companion.wifi.zzc {
    private final zzbg zza;
    private final zzdv zzb = this;

    public zzdv(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzbg zzbgVar = this.zza;
        ((WifiEntryActivity) obj).zza = new com.google.android.libraries.wear.companion.wifi.zzo((Context) zzbgVar.zzf.zzb(), (zzbla) zzbgVar.zzc.zzb());
    }
}
