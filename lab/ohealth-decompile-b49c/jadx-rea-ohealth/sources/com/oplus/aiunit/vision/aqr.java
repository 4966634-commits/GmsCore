package com.oplus.aiunit.vision;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import androidx.health.connect.client.records.CervicalMucusRecord;
import com.google.android.gms.internal.measurement.zzbz;

/* loaded from: classes3.dex */
public final class aqr implements Runnable {
    public final /* synthetic */ zzbz i;
    public final /* synthetic */ ServiceConnection j;
    public final /* synthetic */ gqr k;

    public aqr(gqr gqrVar, zzbz zzbzVar, ServiceConnection serviceConnection) {
        this.i = zzbzVar;
        this.j = serviceConnection;
        this.k = gqrVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0104  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws IllegalStateException {
        gqr gqrVar = this.k;
        rpr rprVar = gqrVar.j;
        String str = gqrVar.i;
        zzbz zzbzVar = this.i;
        ServiceConnection serviceConnection = this.j;
        Bundle bundleA = rprVar.a(str, zzbzVar);
        rprVar.a.zzl().i();
        rprVar.a.L();
        if (bundleA != null) {
            long j = bundleA.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                rprVar.a.zzj().G().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleA.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    rprVar.a.zzj().B().a("No referrer defined in Install Referrer response");
                } else {
                    rprVar.a.zzj().F().b("InstallReferrer API result", string);
                    Bundle bundleX = rprVar.a.G().x(Uri.parse("?" + string), pps.a() && rprVar.a.u().o(cuq.Q0));
                    if (bundleX == null) {
                        rprVar.a.zzj().B().a("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = bundleX.getString(CervicalMucusRecord.Sensation.MEDIUM);
                        if (string2 == null || "(not set)".equalsIgnoreCase(string2) || "organic".equalsIgnoreCase(string2)) {
                            if (j == rprVar.a.A().h.a()) {
                                rprVar.a.zzj().F().a("Logging Install Referrer campaign from module while it may have already been logged.");
                            }
                            if (rprVar.a.k()) {
                                rprVar.a.A().h.b(j);
                                rprVar.a.zzj().F().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                bundleX.putString("_cis", "referrer API v2");
                                rprVar.a.C().c0("auto", "_cmp", bundleX, str);
                            }
                        } else {
                            long j2 = bundleA.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j2 == 0) {
                                rprVar.a.zzj().B().a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                bundleX.putLong("click_timestamp", j2);
                                if (j == rprVar.a.A().h.a()) {
                                }
                                if (rprVar.a.k()) {
                                }
                            }
                        }
                    }
                }
            }
        }
        if (serviceConnection != null) {
            vy3.b().c(rprVar.a.zza(), serviceConnection);
        }
    }
}
