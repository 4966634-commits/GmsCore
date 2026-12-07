package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.libraries.wear.companion.setup.appupdate.AppUpdateResumeOneTimeWorker;

/* loaded from: classes4.dex */
final class zzem implements com.google.android.libraries.wear.companion.setup.appupdate.zzc {
    private final zzhv zza;
    private final zzem zzb = this;

    public zzem(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        AppUpdateResumeOneTimeWorker appUpdateResumeOneTimeWorker = (AppUpdateResumeOneTimeWorker) obj;
        zzhv zzhvVar = this.zza;
        appUpdateResumeOneTimeWorker.zzb = zzhvVar.zzu();
        appUpdateResumeOneTimeWorker.zzc = (zzbpj) zzhvVar.zzaN.zzb();
    }
}
