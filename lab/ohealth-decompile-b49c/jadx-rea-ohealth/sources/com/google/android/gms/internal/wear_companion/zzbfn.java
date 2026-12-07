package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;
import androidx.autofill.HintConstants;

/* loaded from: classes3.dex */
public final class zzbfn extends zzbfe {
    public String zza;
    public String zzb;
    public int zzc;
    public String zzd;

    public zzbfn() {
        super(null);
    }

    public final String toString() {
        return zzb().d(HintConstants.AUTOFILL_HINT_PHONE_NUMBER, this.zza).d("normalizedNumber", this.zzb).b("phoneType", this.zzc).d("customLabel", this.zzd).toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfe
    public final void zza(zzbff zzbffVar) {
        zzbgb zzbgbVar = (zzbgb) zzbffVar;
        ContentProviderOperation.Builder builder = zzbgbVar.zza;
        builder.withValue("mimetype", "vnd.android.cursor.item/phone_v2").withValue("data1", this.zza).withValue("data4", this.zzb).withValue("data2", Integer.valueOf(this.zzc)).withValue("data3", this.zzd);
        zzbgbVar.zzb.add(builder.build());
    }
}
