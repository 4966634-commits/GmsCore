package com.google.android.libraries.wear.companion.init.internal;

import androidx.work.WorkManager;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzbuo;
import com.google.android.gms.internal.wear_companion.zzgib;
import com.google.android.gms.internal.wear_companion.zzgja;
import com.google.android.gms.internal.wear_companion.zzglz;
import com.google.android.gms.internal.wear_companion.zzgnl;
import com.google.android.gms.internal.wear_companion.zzgnt;
import com.google.android.gms.internal.wear_companion.zzgzz;

/* loaded from: classes4.dex */
final class zzdl implements zzglz {
    private final zzbg zza;
    private final zzdl zzb = this;

    public zzdl(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzbg zzbgVar = this.zza;
        zzgnl zzgnlVar = (zzgnl) obj;
        zzgnlVar.zza = (zzbuo) zzbgVar.zzaq.zzb();
        zzgnlVar.zzb = new zzgnt();
        zzgnlVar.zzc = (com.google.android.libraries.wear.companion.watch.impl.zzbr) zzbgVar.zzbt.zzb();
        zzgnlVar.zzd = (zzgja) zzbgVar.zzcx.zzb();
        zzgnlVar.zze = (zzbpj) zzbgVar.zzx.zzb();
        zzgnlVar.zzf = new zzgib((zzgzz) zzbgVar.zzbL.zzb(), zzbgVar.zzu(), zzbmt.zzc());
        zzgnlVar.zzg = zzbgVar.zzE();
        zzgnlVar.zzh = (WorkManager) zzbgVar.zzcE.zzb();
    }
}
