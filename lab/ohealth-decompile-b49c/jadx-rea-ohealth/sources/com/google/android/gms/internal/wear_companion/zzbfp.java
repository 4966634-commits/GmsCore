package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;

/* loaded from: classes3.dex */
public final class zzbfp extends zzbfe {
    public String zza;
    public int zzb;
    public String zzc;
    public String zzd;
    public String zze;
    public String zzf;
    public String zzl;
    public String zzm;
    public String zzn;
    public String zzo;

    public zzbfp() {
        super(null);
    }

    public final String toString() {
        return zzb().d("formattedAddress", this.zza).b("postalAddressType", this.zzb).d("customLabel", this.zzc).d("street", this.zzd).d("poBox", this.zze).d("neighborhood", this.zzf).d("city", this.zzl).d("region", this.zzm).d("postCode", this.zzn).d(AcOpenGetTokenExecutor.COUNTRY_KEY, this.zzo).toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfe
    public final void zza(zzbff zzbffVar) {
        zzbgb zzbgbVar = (zzbgb) zzbffVar;
        ContentProviderOperation.Builder builder = zzbgbVar.zza;
        builder.withValue("mimetype", "vnd.android.cursor.item/postal-address_v2").withValue("data1", this.zza).withValue("data3", this.zzc).withValue("data2", Integer.valueOf(this.zzb)).withValue("data4", this.zzd).withValue("data9", this.zzn).withValue("data5", this.zze).withValue("data7", this.zzl).withValue("data8", this.zzm).withValue("data10", this.zzo).withValue("data6", this.zzf);
        zzbgbVar.zzb.add(builder.build());
    }
}
