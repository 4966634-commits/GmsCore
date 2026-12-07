package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.libraries.wear.companion.setup.appupdate.AppUpdateResumeOneTimeWorker;

/* loaded from: classes4.dex */
final class zzm implements com.google.android.libraries.wear.companion.setup.appupdate.zzc {
    private final zzbg zza;
    private final zzm zzb = this;

    public zzm(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        AppUpdateResumeOneTimeWorker appUpdateResumeOneTimeWorker = (AppUpdateResumeOneTimeWorker) obj;
        zzbg zzbgVar = this.zza;
        appUpdateResumeOneTimeWorker.zzb = zzbgVar.zzE();
        appUpdateResumeOneTimeWorker.zzc = (zzbpj) zzbgVar.zzx.zzb();
    }
}
