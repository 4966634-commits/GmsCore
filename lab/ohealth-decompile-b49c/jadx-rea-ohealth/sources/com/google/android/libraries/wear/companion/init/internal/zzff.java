package com.google.android.libraries.wear.companion.init.internal;

import android.content.ContentResolver;
import com.google.android.gms.internal.wear_companion.zzbhg;
import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzbmr;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcyc;
import com.google.android.libraries.wear.companion.contacts.impl.ContactsSyncPeriodicWorker;

/* loaded from: classes4.dex */
final class zzff implements com.google.android.libraries.wear.companion.contacts.impl.zzaq {
    private final zzhv zza;
    private final zzff zzb = this;

    public zzff(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        ContactsSyncPeriodicWorker contactsSyncPeriodicWorker = (ContactsSyncPeriodicWorker) obj;
        contactsSyncPeriodicWorker.zza = zzbmr.zzd(zzbmq.zzc());
        zzhv zzhvVar = this.zza;
        contactsSyncPeriodicWorker.zzb = (zzcxc) zzhvVar.zzdq.zzb();
        contactsSyncPeriodicWorker.zzc = (zzcyc) zzhvVar.zzdr.zzb();
        contactsSyncPeriodicWorker.zzd = (zzbpj) zzhvVar.zzaN.zzb();
        contactsSyncPeriodicWorker.zze = new com.google.android.libraries.wear.companion.contacts.impl.zzax((zzbji) zzhvVar.zzbb.zzb(), (zzbhg) zzhvVar.zzav.zzb(), new com.google.android.libraries.wear.companion.contacts.impl.zzk((ContentResolver) zzhvVar.zzbK.zzb()), zzhvVar.zzd());
        contactsSyncPeriodicWorker.zzf = zzja.zzd(zzhvVar.zzz());
        contactsSyncPeriodicWorker.zzg = new com.google.android.libraries.wear.companion.contacts.impl.zzdd(zzhvVar.zzc());
    }
}
