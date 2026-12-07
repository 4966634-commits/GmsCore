package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcyc;
import com.google.android.libraries.wear.companion.contacts.impl.ContactsSyncOneTimeWorker;

/* loaded from: classes4.dex */
final class zzfd implements com.google.android.libraries.wear.companion.contacts.impl.zzan {
    private final zzhv zza;
    private final zzfd zzb = this;

    public zzfd(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        ContactsSyncOneTimeWorker contactsSyncOneTimeWorker = (ContactsSyncOneTimeWorker) obj;
        zzhv zzhvVar = this.zza;
        contactsSyncOneTimeWorker.zza = (zzcxc) zzhvVar.zzdq.zzb();
        contactsSyncOneTimeWorker.zzb = (zzcyc) zzhvVar.zzdr.zzb();
    }
}
