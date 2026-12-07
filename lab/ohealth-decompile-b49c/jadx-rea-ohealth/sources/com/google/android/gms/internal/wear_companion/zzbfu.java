package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;

/* loaded from: classes3.dex */
public final class zzbfu extends zzbfe {
    public String zza;
    public String zzb;
    public String zzc;
    public String zzd;
    public String zze;
    public String zzf;
    public String zzl;
    public String zzm;
    public String zzn;

    public zzbfu() {
        super(null);
    }

    public final String toString() {
        return zzb().d("displayName", this.zza).d("givenName", this.zzb).d("middleName", this.zzc).d("familyName", this.zzd).d("prefix", this.zze).d("suffix", this.zzf).d("phoneticGiven", this.zzl).d("phoneticMiddle", this.zzm).d("phoneticFamily", this.zzn).toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfe
    public final void zza(zzbff zzbffVar) {
        zzbgb zzbgbVar = (zzbgb) zzbffVar;
        ContentProviderOperation.Builder builder = zzbgbVar.zza;
        builder.withValue("mimetype", "vnd.android.cursor.item/name").withValue("data1", this.zza).withValue("data2", this.zzb).withValue("data5", this.zzc).withValue("data3", this.zzd).withValue("data4", this.zze).withValue("data6", this.zzf).withValue("data7", this.zzl).withValue("data8", this.zzm).withValue("data9", this.zzn);
        zzbgbVar.zzb.add(builder.build());
    }
}
