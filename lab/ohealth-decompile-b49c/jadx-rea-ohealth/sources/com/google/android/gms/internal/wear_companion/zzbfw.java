package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;
import com.platform.account.webview.constant.Constants;

/* loaded from: classes3.dex */
public final class zzbfw extends zzbfe {
    public String zza;
    public int zzb;
    public String zzc;

    public zzbfw() {
        super(null);
    }

    public final String toString() {
        return zzb().d(Constants.KEY_WEB_URL, this.zza).b("websiteType", this.zzb).d("customLabel", this.zzc).toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfe
    public final void zza(zzbff zzbffVar) {
        zzbgb zzbgbVar = (zzbgb) zzbffVar;
        ContentProviderOperation.Builder builder = zzbgbVar.zza;
        builder.withValue("mimetype", "vnd.android.cursor.item/website").withValue("data1", this.zza).withValue("data2", Integer.valueOf(this.zzb)).withValue("data3", this.zzc);
        zzbgbVar.zzb.add(builder.build());
    }
}
