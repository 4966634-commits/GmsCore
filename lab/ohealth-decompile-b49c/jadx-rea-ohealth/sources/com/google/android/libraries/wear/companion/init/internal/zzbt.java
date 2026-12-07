package com.google.android.libraries.wear.companion.init.internal;

import android.content.ContentResolver;
import com.google.android.gms.internal.wear_companion.zzbhg;
import com.google.android.gms.internal.wear_companion.zzbjd;
import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzbmr;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcyc;
import com.google.android.gms.internal.wear_companion.zzjss;
import com.google.android.libraries.wear.companion.contacts.impl.ContactsSyncPeriodicWorker;

/* loaded from: classes4.dex */
final class zzbt implements com.google.android.libraries.wear.companion.contacts.impl.zzaq {
    private final zzbg zza;
    private final zzbt zzb = this;

    public zzbt(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        ContactsSyncPeriodicWorker contactsSyncPeriodicWorker = (ContactsSyncPeriodicWorker) obj;
        contactsSyncPeriodicWorker.zza = zzbmr.zzd(zzbmq.zzc());
        zzbg zzbgVar = this.zza;
        contactsSyncPeriodicWorker.zzb = (zzcxc) zzbgVar.zzeY.zzb();
        contactsSyncPeriodicWorker.zzc = (zzcyc) zzbgVar.zzeZ.zzb();
        contactsSyncPeriodicWorker.zzd = (zzbpj) zzbgVar.zzx.zzb();
        zzjss zzjssVar = zzbgVar.zzJ;
        contactsSyncPeriodicWorker.zze = new com.google.android.libraries.wear.companion.contacts.impl.zzax((zzbji) zzjssVar.zzb(), (zzbhg) zzbgVar.zzt.zzb(), new com.google.android.libraries.wear.companion.contacts.impl.zzk((ContentResolver) zzbgVar.zzas.zzb()), new com.google.android.libraries.wear.companion.contacts.impl.zzak((zzbjd) zzbgVar.zze.zzb(), (zzbji) zzjssVar.zzb()));
        contactsSyncPeriodicWorker.zzf = zzja.zzd(zzbgVar.zzK());
        contactsSyncPeriodicWorker.zzg = new com.google.android.libraries.wear.companion.contacts.impl.zzdd(zzbgVar.zzn());
    }
}
