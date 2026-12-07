package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;

/* loaded from: classes3.dex */
public final class zzbfo extends zzbfe {
    public byte[] zza;

    public zzbfo() {
        super(null);
    }

    public final String toString() {
        return zzb().d("photoBytes", null).d("thumbnailBytes", null).toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfe
    public final void zza(zzbff zzbffVar) {
        zzbgb zzbgbVar = (zzbgb) zzbffVar;
        ContentProviderOperation.Builder builder = zzbgbVar.zza;
        builder.withValue("mimetype", "vnd.android.cursor.item/photo").withValue("data15", null);
        zzbgbVar.zzb.add(builder.build());
    }
}
