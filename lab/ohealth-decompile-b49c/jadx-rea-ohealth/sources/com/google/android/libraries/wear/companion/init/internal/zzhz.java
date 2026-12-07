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
final class zzhz implements zzglz {
    private final zzhv zza;
    private final zzhz zzb = this;

    public zzhz(zzhv zzhvVar) {
        this.zza = zzhvVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzhv zzhvVar = this.zza;
        zzgnl zzgnlVar = (zzgnl) obj;
        zzgnlVar.zza = (zzbuo) zzhvVar.zzbI.zzb();
        zzgnlVar.zzb = new zzgnt();
        zzgnlVar.zzc = (com.google.android.libraries.wear.companion.watch.impl.zzbr) zzhvVar.zzcM.zzb();
        zzgnlVar.zzd = (zzgja) zzhvVar.zzfk.zzb();
        zzgnlVar.zze = (zzbpj) zzhvVar.zzaN.zzb();
        zzgnlVar.zzf = new zzgib((zzgzz) zzhvVar.zzff.zzb(), zzhvVar.zzb(), zzbmt.zzc());
        zzgnlVar.zzg = zzhvVar.zzu();
        zzgnlVar.zzh = (WorkManager) zzhvVar.zzcY.zzb();
    }
}
