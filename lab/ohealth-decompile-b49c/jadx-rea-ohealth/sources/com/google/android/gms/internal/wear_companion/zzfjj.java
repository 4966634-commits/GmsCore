package com.google.android.gms.internal.wear_companion;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.wear_companion.zzfdd;
import com.google.android.gms.internal.wear_companion.zzfdh;
import com.google.android.gms.internal.wear_companion.zzfdj;
import com.google.android.gms.internal.wear_companion.zzfdl;
import com.google.android.gms.internal.wear_companion.zzfdn;
import com.google.android.gms.internal.wear_companion.zzfdu;
import com.google.android.gms.internal.wear_companion.zzfdw;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public abstract class zzfjj {
    public static final String zza = "AuthApi";
    protected zzfki zzb;
    protected zzfez zzc;
    protected int zzd;

    public class zza extends Handler {
        protected zzjxr zza;
        protected zzjxu zzb;

        public zza(Looper looper) {
            super(looper);
        }

        public void zza(zzjxr zzjxrVar, zzjxu zzjxuVar) {
            this.zza = zzjxrVar;
            this.zzb = zzjxuVar;
        }
    }

    public zzfjj(zzfki zzfkiVar, zzfez zzfezVar) {
        this.zzb = zzfkiVar;
        this.zzc = zzfezVar;
    }

    private void zzl(String str, zzkac zzkacVar) {
        if (zza.equals(str)) {
            throw new zzfjr();
        }
        zzm(str, zzkacVar);
    }

    private void zzm(String str, zzkac zzkacVar) {
        Object objZzg;
        int iZzd = zzd(zzkacVar);
        zzfel zzfelVarZze = zze(str, zzkacVar);
        OdsaLog.d("RestErrorController - state : " + this.zzb.getState());
        int state = this.zzb.getState();
        if (state == 3) {
            zzfdw.zza zzaVarZza = zzfdw.zza();
            zzaVarZza.zza(zzfeo.FAIL);
            zzaVarZza.zzb(iZzd);
            zzaVarZza.zzf(zzfelVarZze);
            objZzg = zzaVarZza.zzg();
        } else if (state == 7) {
            zzfdd.zza zzaVarZza2 = zzfdd.zza();
            zzaVarZza2.zza(zzfeo.FAIL);
            zzaVarZza2.zzb(2003);
            zzaVarZza2.zzc(zzfelVarZze);
            zzaVarZza2.zzd(zzfhd.zza().zzaz());
            objZzg = zzaVarZza2.zzg();
        } else if (state == 9) {
            zzfdn.zza zzaVarZza3 = zzfdn.zza();
            zzaVarZza3.zza(zzfeo.FAIL);
            zzaVarZza3.zzb(iZzd);
            zzaVarZza3.zzc(zzfelVarZze);
            objZzg = zzaVarZza3.zzg();
        } else if (state == 11) {
            zzfdj.zza zzaVarZza4 = zzfdj.zza();
            zzaVarZza4.zza(zzfeo.FAIL);
            zzaVarZza4.zzb(iZzd);
            zzaVarZza4.zzc(zzfelVarZze);
            objZzg = zzaVarZza4.zzf();
        } else if (state == 13) {
            zzfdl.zza zzaVarZza5 = zzfdl.zza();
            zzaVarZza5.zza(zzfeo.FAIL);
            zzaVarZza5.zzb(iZzd);
            zzaVarZza5.zzd(zzfelVarZze);
            objZzg = zzaVarZza5.zze();
        } else if (state == 15) {
            zzfdh.zza zzaVarZza6 = zzfdh.zza();
            zzaVarZza6.zza(zzfeo.FAIL);
            zzaVarZza6.zzb(iZzd);
            zzaVarZza6.zze(zzfelVarZze);
            zzaVarZza6.zzc(zzfhd.zza().zzaB());
            objZzg = zzaVarZza6.zzf();
        } else if (state != 19) {
            OdsaLog.d("This state is not handled on RestErrorController : " + this.zzb.getState());
            objZzg = null;
        } else {
            zzfdu.zza zzaVarZza7 = zzfdu.zza();
            zzaVarZza7.zza(zzfeo.FAIL);
            zzaVarZza7.zzb(iZzd);
            zzaVarZza7.zzd(zzfelVarZze);
            objZzg = zzaVarZza7.zze();
        }
        this.zzd = 0;
        zzfki zzfkiVar = this.zzb;
        zzfkiVar.obtainMessage(101, zzfhi.zza(zzfkiVar.getState()), 0, objZzg).sendToTarget();
    }

    public void zza(String str, zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        if (zzjxrVar.zzc()) {
            OdsaLog.d("The call has been cancelled");
            zzm(str, zzkacVar);
            return;
        }
        try {
            if (zzg()) {
                zzl(str, zzkacVar);
                return;
            }
            if (zzh(zzkacVar)) {
                zzjxrVar.clone().zza(zzjxuVar);
                this.zzd++;
            } else if (zzc(str, zzkacVar, zzjxrVar, zzjxuVar)) {
                this.zzd++;
            } else {
                zzm(str, zzkacVar);
            }
        } catch (zzfjr unused) {
            OdsaLog.d("RunNextAuthException has occurred");
            this.zzd = 0;
            this.zzc.zzc(zzf(zzkacVar), zze(str, zzkacVar));
        }
    }

    public void zzb() {
        OdsaLog.d("Clear rest retry count");
        this.zzd = 0;
    }

    public abstract boolean zzc(String str, @NonNull zzkac zzkacVar, zzjxr zzjxrVar, zzjxu zzjxuVar);

    public abstract int zzd(zzkac zzkacVar);

    public abstract zzfel zze(String str, zzkac zzkacVar);

    public abstract int zzf(zzkac zzkacVar);

    public abstract boolean zzg();

    public boolean zzh(zzkac zzkacVar) {
        return zzkacVar == null;
    }

    public abstract void zzi();

    public int zzj() {
        return this.zzd;
    }

    public void zzk(int i) {
        this.zzd = i;
    }
}
