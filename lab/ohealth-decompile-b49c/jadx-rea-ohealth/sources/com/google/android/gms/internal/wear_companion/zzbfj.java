package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;

/* loaded from: classes3.dex */
public final class zzbfj extends zzbfe {
    public String zza;

    public zzbfj() {
        super(null);
    }

    public final String toString() {
        return zzb().d("nickName", this.zza).toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfe
    public final void zza(zzbff zzbffVar) {
        zzbgb zzbgbVar = (zzbgb) zzbffVar;
        ContentProviderOperation.Builder builder = zzbgbVar.zza;
        builder.withValue("mimetype", "vnd.android.cursor.item/nickname").withValue("data1", this.zza);
        zzbgbVar.zzb.add(builder.build());
    }
}
