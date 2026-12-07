package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.internal.wear_companion.zzfdh;
import com.google.android.gms.internal.wear_companion.zzfdj;
import com.google.android.gms.internal.wear_companion.zzfdl;
import com.google.android.gms.internal.wear_companion.zzfdn;
import com.google.android.gms.internal.wear_companion.zzfdu;
import com.google.android.gms.internal.wear_companion.zzfdw;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class zzfdb {
    private static zzfdb zza;
    private final Context zzb;
    private final zzfhd zzc;
    private final HandlerThread zzd;
    private final Handler zze;
    private final AtomicBoolean zzg;
    private final HashMap zzf = new HashMap();
    private boolean zzh = false;

    private zzfdb(Context context) {
        this.zzb = context;
        HandlerThread handlerThread = new HandlerThread("ODSA", 0);
        this.zzd = handlerThread;
        handlerThread.start();
        zzfda zzfdaVar = new zzfda(this, handlerThread.getLooper());
        this.zze = zzfdaVar;
        this.zzc = new zzfhd(context, handlerThread.getLooper(), zzfdaVar);
        this.zzg = new AtomicBoolean(false);
    }

    public static synchronized zzfdb zza(Context context) {
        try {
            if (zza == null) {
                zza = new zzfdb(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    public static /* synthetic */ boolean zzn(zzfdb zzfdbVar, boolean z) {
        zzfdbVar.zzh = false;
        return false;
    }

    private final synchronized boolean zzq() {
        AtomicBoolean atomicBoolean = this.zzg;
        if (atomicBoolean.get()) {
            OdsaLog.d("During processing event, The next event request come");
            return true;
        }
        atomicBoolean.compareAndSet(false, true);
        return false;
    }

    public final void finalize() throws Throwable {
        this.zzd.quitSafely();
        super.finalize();
    }

    public final void zzb(zzfdq zzfdqVar, zzfdx zzfdxVar) {
        if (zzq()) {
            this.zzf.clear();
            this.zzc.zzb();
        }
        this.zzc.zzc().obtainMessage(1, zzfdqVar).sendToTarget();
        this.zzf.put(2, zzfdxVar);
    }

    public final void zzc(zzfdv zzfdvVar, zzfdx zzfdxVar) {
        if (!zzq()) {
            this.zzc.zzc().obtainMessage(24, 3, 0, zzfdvVar).sendToTarget();
            this.zzf.put(4, zzfdxVar);
        } else {
            zzfdw.zza zzaVarZza = zzfdw.zza();
            zzaVarZza.zza(zzfeo.FAIL);
            zzaVarZza.zzb(7000);
            zzfdxVar.zza(zzaVarZza.zzg());
        }
    }

    public final void zzd(zzfdm zzfdmVar, zzfdx zzfdxVar) {
        if (!zzq()) {
            this.zzc.zzc().obtainMessage(24, 9, 0, zzfdmVar).sendToTarget();
            this.zzf.put(10, zzfdxVar);
        } else {
            zzfdn.zza zzaVarZza = zzfdn.zza();
            zzaVarZza.zza(zzfeo.FAIL);
            zzaVarZza.zzb(7000);
            zzfdxVar.zza(zzaVarZza.zzg());
        }
    }

    public final void zze(zzfdi zzfdiVar, zzfdx zzfdxVar) {
        if (!zzq()) {
            this.zzc.zzc().obtainMessage(24, 11, 0, zzfdiVar).sendToTarget();
            this.zzf.put(12, zzfdxVar);
        } else {
            zzfdj.zza zzaVarZza = zzfdj.zza();
            zzaVarZza.zza(zzfeo.FAIL);
            zzaVarZza.zzb(7000);
            zzfdxVar.zza(zzaVarZza.zzf());
        }
    }

    public final void zzf(zzfdk zzfdkVar, zzfdx zzfdxVar) {
        if (!zzq()) {
            this.zzc.zzc().obtainMessage(24, 13, 0, zzfdkVar).sendToTarget();
            this.zzf.put(14, zzfdxVar);
        } else {
            zzfdl.zza zzaVarZza = zzfdl.zza();
            zzaVarZza.zza(zzfeo.FAIL);
            zzaVarZza.zzb(7000);
            zzfdxVar.zza(zzaVarZza.zze());
        }
    }

    public final void zzg(zzfdg zzfdgVar, zzfdx zzfdxVar) {
        if (!zzq()) {
            this.zzc.zzc().obtainMessage(24, 15, 0, zzfdgVar).sendToTarget();
            this.zzf.put(16, zzfdxVar);
            return;
        }
        zzfdh.zza zzaVarZza = zzfdh.zza();
        zzaVarZza.zza(zzfeo.FAIL);
        zzaVarZza.zzb(7000);
        zzaVarZza.zzc(zzfdgVar.zzb());
        zzfdxVar.zza(zzaVarZza.zzf());
    }

    public final void zzh(zzfdo zzfdoVar, zzfdx zzfdxVar) {
        this.zzc.zzc().obtainMessage(17, zzfdoVar).sendToTarget();
        this.zzf.put(18, zzfdxVar);
    }

    public final void zzi(zzfdt zzfdtVar, zzfdx zzfdxVar) {
        if (!zzq()) {
            this.zzc.zzc().obtainMessage(24, 19, 0, zzfdtVar).sendToTarget();
            this.zzf.put(20, zzfdxVar);
        } else {
            zzfdu.zza zzaVarZza = zzfdu.zza();
            zzaVarZza.zza(zzfeo.FAIL);
            zzaVarZza.zzb(7000);
            zzfdxVar.zza(zzaVarZza.zze());
        }
    }

    public final void zzj(zzfds zzfdsVar) {
        if (this.zzh) {
            return;
        }
        this.zzh = true;
        Intent intent = new Intent("com.google.android.companion.odsa.push");
        intent.setPackage(this.zzb.getPackageName());
        intent.setFlags(268435456);
        intent.putExtra("pushType", zzfdsVar.zza().name());
        new Handler().postDelayed(new zzfcx(this, intent), 10000L);
    }

    public final void zzk(final String str, final String str2, final int i) {
        final zzfiw zzfiwVarZzb = zzfiw.zzb(this.zzb);
        this.zze.post(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzfcz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfiwVarZzb.zzi(str, str2, i);
            }
        });
    }

    public final void zzl(final String str, final String str2, final int i) {
        final zzfiw zzfiwVarZzb = zzfiw.zzb(this.zzb);
        this.zze.post(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzfcy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfiwVarZzb.zzj(str, str2, i);
            }
        });
    }
}
