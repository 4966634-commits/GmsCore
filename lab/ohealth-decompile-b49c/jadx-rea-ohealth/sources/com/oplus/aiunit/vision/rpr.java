package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzbz;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes3.dex */
public final class rpr {
    public final bur a;

    public rpr(com.google.android.gms.measurement.internal.n nVar) {
        this.a = nVar.j0();
    }

    @VisibleForTesting
    @WorkerThread
    public final Bundle a(String str, zzbz zzbzVar) {
        this.a.zzl().i();
        if (zzbzVar == null) {
            this.a.zzj().G().a("Attempting to use Install Referrer Service while it is not initialized");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(DBTableConstants.DisturbSleep.PACKAGE_NAME, str);
        try {
            Bundle bundleZza = zzbzVar.zza(bundle);
            if (bundleZza != null) {
                return bundleZza;
            }
            this.a.zzj().B().a("Install Referrer Service returned a null response");
            return null;
        } catch (Exception e) {
            this.a.zzj().B().b("Exception occurred while retrieving the Install Referrer", e.getMessage());
            return null;
        }
    }

    @VisibleForTesting
    public final boolean b() {
        try {
            x3e x3eVarA = gwp.a(this.a.zza());
            if (x3eVarA != null) {
                return x3eVarA.e("com.android.vending", 128).versionCode >= 80837300;
            }
            this.a.zzj().F().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            this.a.zzj().F().b("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }
}
