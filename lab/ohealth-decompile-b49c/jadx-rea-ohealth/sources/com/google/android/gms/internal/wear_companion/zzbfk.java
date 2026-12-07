package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;

/* loaded from: classes3.dex */
public final class zzbfk extends zzbfe {
    public String zza;

    public zzbfk() {
        super(null);
    }

    public final String toString() {
        return zzb().d("note", this.zza).toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfe
    public final void zza(zzbff zzbffVar) {
        zzbgb zzbgbVar = (zzbgb) zzbffVar;
        ContentProviderOperation.Builder builder = zzbgbVar.zza;
        builder.withValue("mimetype", "vnd.android.cursor.item/note").withValue("data1", this.zza);
        zzbgbVar.zzb.add(builder.build());
    }
}
