package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;

/* loaded from: classes3.dex */
public final class zzbfd extends zzbfe {
    public String zza;
    public String zzb;
    public String zzc;
    public String zzd;
    public String zze;
    public String zzf;

    public zzbfd() {
        super(null);
    }

    public final String toString() {
        return zzb().d("mimeType", this.zza).d("userId", this.zzb).d("label", this.zzc).d("data2", this.zzd).d("data4", this.zze).d("data5", this.zzf).toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfe
    public final void zza(zzbff zzbffVar) {
        zzbgb zzbgbVar = (zzbgb) zzbffVar;
        ContentProviderOperation.Builder builder = zzbgbVar.zza;
        builder.withValue("mimetype", this.zza).withValue("data1", this.zzb).withValue("data2", this.zzd).withValue("data3", this.zzc).withValue("data4", this.zze).withValue("data5", this.zzf);
        zzbgbVar.zzb.add(builder.build());
    }
}
