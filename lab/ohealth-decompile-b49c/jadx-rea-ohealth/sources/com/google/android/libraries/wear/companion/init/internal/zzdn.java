package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.libraries.wear.companion.bugreport.BugReportApi;
import com.google.android.libraries.wear.companion.bugreport.TriggerBugReportBroadcastReceiver;

/* loaded from: classes4.dex */
final class zzdn implements com.google.android.libraries.wear.companion.bugreport.zzd {
    private final zzbg zza;
    private final zzdn zzb = this;

    public zzdn(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        ((TriggerBugReportBroadcastReceiver) obj).zzb = (BugReportApi) this.zza.zzbE.zzb();
    }
}
