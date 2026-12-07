package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;

/* loaded from: classes3.dex */
public final class zzbft extends zzbfe {
    public String zza;
    public int zzb;
    public String zzc;

    public zzbft() {
        super(null);
    }

    public final String toString() {
        return zzb().d("sipAddress", this.zza).b("sipAddressType", this.zzb).d("customLabel", this.zzc).toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfe
    public final void zza(zzbff zzbffVar) {
        zzbgb zzbgbVar = (zzbgb) zzbffVar;
        ContentProviderOperation.Builder builder = zzbgbVar.zza;
        builder.withValue("mimetype", "vnd.android.cursor.item/sip_address").withValue("data1", this.zza).withValue("data2", Integer.valueOf(this.zzb)).withValue("data3", this.zzc);
        zzbgbVar.zzb.add(builder.build());
    }
}
