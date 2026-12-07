package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzhn;
import com.google.android.gms.measurement.internal.zzmu;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class yyr implements Callable<List<zzmu>> {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ Bundle j;
    public final /* synthetic */ zzhn k;

    public yyr(zzhn zzhnVar, com.google.android.gms.measurement.internal.zzn zznVar, Bundle bundle) {
        this.i = zznVar;
        this.j = bundle;
        this.k = zzhnVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzmu> call() throws Exception {
        this.k.zza.p0();
        com.google.android.gms.measurement.internal.n nVar = this.k.zza;
        com.google.android.gms.measurement.internal.zzn zznVar = this.i;
        Bundle bundle = this.j;
        nVar.zzl().i();
        if (!srs.a() || !nVar.a0().y(zznVar.zza, cuq.C0) || zznVar.zza == null) {
            return new ArrayList();
        }
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("uriSources");
            long[] longArray = bundle.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    nVar.zzj().B().a("Uri sources and timestamps do not match");
                } else {
                    for (int i = 0; i < intArray.length; i++) {
                        rnq rnqVarC0 = nVar.c0();
                        String str = zznVar.zza;
                        int i2 = intArray[i];
                        long j = longArray[i];
                        ise.f(str);
                        rnqVarC0.i();
                        rnqVarC0.p();
                        try {
                            int iDelete = rnqVarC0.w().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i2), String.valueOf(j)});
                            rnqVarC0.zzj().F().d("Pruned " + iDelete + " trigger URIs. appId, source, timestamp", str, Integer.valueOf(i2), Long.valueOf(j));
                        } catch (SQLiteException e) {
                            rnqVarC0.zzj().B().c("Error pruning trigger URIs. appId", nkr.q(str), e);
                        }
                    }
                }
            }
        }
        return nVar.c0().M0(zznVar.zza);
    }
}
