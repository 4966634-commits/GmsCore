package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcyc;
import com.google.android.libraries.wear.companion.contacts.impl.ContactsSyncOneTimeWorker;

/* loaded from: classes4.dex */
final class zzbr implements com.google.android.libraries.wear.companion.contacts.impl.zzan {
    private final zzbg zza;
    private final zzbr zzb = this;

    public zzbr(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzbg zzbgVar = this.zza;
        ContactsSyncOneTimeWorker contactsSyncOneTimeWorker = (ContactsSyncOneTimeWorker) obj;
        contactsSyncOneTimeWorker.zza = (zzcxc) zzbgVar.zzeY.zzb();
        contactsSyncOneTimeWorker.zzb = (zzcyc) zzbgVar.zzeZ.zzb();
    }
}
