package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public class zzfio {
    private Context zza;
    private Handler zzb;
    private zzfhz zzc;
    private zzfie zzd;
    private zzjsd zze;
    private ServiceConnection zzf = new zzfin(this);

    public zzfio(Context context, Handler handler, zzfhz zzfhzVar) {
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }
        if (handler == null) {
            throw new NullPointerException("executionHandler is marked non-null but is null");
        }
        if (zzfhzVar == null) {
            throw new NullPointerException("carrierConfig is marked non-null but is null");
        }
        this.zza = context;
        this.zzb = handler;
        this.zzc = zzfhzVar;
        this.zzd = zzh();
    }

    private zzfie zzh() throws PackageManager.NameNotFoundException {
        zzfhz zzfhzVar = this.zzc;
        if (zzfhzVar == null) {
            return null;
        }
        zzfie[] zzfieVarArrZzc = zzfhzVar.zzc();
        PackageManager packageManager = this.zza.getPackageManager();
        for (zzfie zzfieVar : zzfieVarArrZzc) {
            try {
                packageManager.getPackageInfo(zzfieVar.getEpsPackageName(), 0);
                return zzfieVar;
            } catch (PackageManager.NameNotFoundException unused) {
                OdsaLog.e("Package:" + zzfieVar.getEpsPackageName() + " does not not exist");
            }
        }
        return null;
    }

    private Intent zzi() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(this.zzd.getEpsPackageName(), this.zzd.getEpsClassName()));
        return intent;
    }

    private boolean zzj() throws PackageManager.NameNotFoundException {
        try {
            this.zza.getPackageManager().getServiceInfo(new ComponentName(this.zzd.getEpsPackageName(), this.zzd.getEpsClassName()), 131072);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private boolean zzk() {
        return (this.zza.getPackageManager().getApplicationInfo(this.zzd.getEpsPackageName(), 0).flags & 129) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzl() {
        OdsaLog.d("Unbinding from service...");
        this.zza.unbindService(this.zzf);
    }

    public synchronized void zza() {
        if (this.zze != null) {
            OdsaLog.e("Already bound to service");
            return;
        }
        if (this.zzc == null) {
            OdsaLog.e("Invalid carrier config");
            this.zzb.sendEmptyMessage(14);
            return;
        }
        if (this.zzd == null) {
            OdsaLog.e("No EPS Package exists on Device");
            this.zzb.sendEmptyMessage(13);
            return;
        }
        if (!zzj()) {
            OdsaLog.e("Class '" + this.zzd.getEpsClassName() + "' does not exist");
            this.zzb.sendEmptyMessage(13);
            return;
        }
        zzfhw zzfhwVarZzb = this.zzc.zzb();
        zzfhw zzfhwVar = zzfhw.MOCK;
        if (zzfhwVarZzb != zzfhwVar && !zzk()) {
            OdsaLog.e("Package '" + this.zzd.getEpsPackageName() + "' is not a system app");
            this.zzb.sendEmptyMessage(2);
            return;
        }
        Intent intentZzi = zzi();
        if (this.zzc.zzb() == zzfhwVar) {
            Handler handler = this.zzb;
            if (handler instanceof zzfiq) {
                intentZzi.putExtra("serviceRequestType", "START_SUBSCRIPTION");
            } else if (handler instanceof zzfid) {
                intentZzi.putExtra("serviceRequestType", "CHECK_SERVICE_STATUS");
            } else if (handler instanceof zzfib) {
                intentZzi.putExtra("serviceRequestType", "CHECK_ELIGIBLE_ONLY");
            }
        }
        OdsaLog.d("Binding to service...");
        if (this.zza.bindService(intentZzi, this.zzf, 1)) {
            return;
        }
        OdsaLog.e("Failed to bind to service");
        this.zzb.sendEmptyMessage(2);
    }

    public zzfie zzb() {
        return this.zzd;
    }

    public synchronized void zzc() {
        if (this.zze == null) {
            OdsaLog.e("Already unbounded from service");
        } else {
            zzl();
            this.zze = null;
        }
    }

    public synchronized void zzd(String str, zzjse zzjseVar) {
        if (str == null) {
            throw new NullPointerException("requestJSON is marked non-null but is null");
        }
        if (zzjseVar == null) {
            throw new NullPointerException("epsCallback is marked non-null but is null");
        }
        try {
            zzjsd zzjsdVar = this.zze;
            if (zzjsdVar != null) {
                zzjsdVar.zza(str, zzjseVar);
            } else {
                OdsaLog.e("Binder service is null (Request failed)");
                this.zzb.sendEmptyMessage(5);
            }
        } catch (RemoteException e) {
            OdsaLog.e("Remote exception occured (Request failed)".concat(String.valueOf(Log.getStackTraceString(e))));
            this.zzb.sendEmptyMessage(5);
        }
    }
}
