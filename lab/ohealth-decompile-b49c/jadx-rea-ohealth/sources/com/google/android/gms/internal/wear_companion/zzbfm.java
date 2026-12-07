package com.google.android.gms.internal.wear_companion;

import android.content.ContentProviderOperation;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;

/* loaded from: classes3.dex */
public final class zzbfm extends zzbfe {
    public String zza;
    public int zzb;
    public String zzc;
    public String zzd;
    public String zze;
    public String zzf;

    public zzbfm() {
        super(null);
    }

    public final String toString() {
        return zzb().d("company", this.zza).b("type", this.zzb).d("customLabel", this.zzc).d(DBHealthReviewPlan.TITLE, this.zzd).d("phoneticName", this.zze).d(DBHealthReviewPlan.DEPARTMENT, this.zzf).toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbfe
    public final void zza(zzbff zzbffVar) {
        zzbgb zzbgbVar = (zzbgb) zzbffVar;
        ContentProviderOperation.Builder builder = zzbgbVar.zza;
        builder.withValue("mimetype", "vnd.android.cursor.item/organization").withValue("data1", this.zza).withValue("data2", Integer.valueOf(this.zzb)).withValue("data3", this.zzc).withValue("data4", this.zzd).withValue("data8", this.zze).withValue("data5", this.zzf);
        zzbgbVar.zzb.add(builder.build());
    }
}
