package com.google.android.gms.internal.wear_companion;

import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import java.util.logging.Level;

/* loaded from: classes3.dex */
public abstract class zzipn implements zzipw, zziqx {
    private static final String zza = new String();
    private final Level zzb;
    private final long zzc;
    private zzipm zzd;
    private zzipq zze;
    private zziqe zzf;
    private zzisc zzg;
    private Object[] zzh;

    public zzipn(Level level, boolean z) {
        long jZzk = zzirz.zzk();
        this.zzd = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = null;
        this.zzh = null;
        zzitq.zza(level, DBPhysicalMentalAchievement.LEVEL);
        this.zzb = level;
        this.zzc = jZzk;
    }

    public abstract zzitm zza();

    public boolean zzb(zzipr zziprVar) {
        zzipm zzipmVar = this.zzd;
        if (zzipmVar != null) {
            if (zziprVar != null) {
                zziqe zziqeVarZzc = zziqe.zzc(zziqe.zzc(zzipg.zza(zzipmVar, zziprVar, this.zzc), zzipd.zza(this.zzd, zziprVar)), zziqh.zza(this.zzd, zziprVar));
                this.zzf = zziqeVarZzc;
                if (zziqeVarZzc == zziqe.zzc) {
                    return false;
                }
            }
            zzipm zzipmVar2 = this.zzd;
            zzipz zzipzVar = zzipl.zzi;
            zziqj zziqjVar = (zziqj) zzipmVar2.zzd(zzipzVar);
            if (zziqjVar != null) {
                zzipm zzipmVar3 = this.zzd;
                if (zzipmVar3 != null) {
                    zzipmVar3.zzf(zzipzVar);
                }
                zzirf zzirfVarZzl = zzl();
                zzipz zzipzVar2 = zzipl.zza;
                zzm(zzipzVar2, new zzipu((Throwable) zzirfVarZzl.zzd(zzipzVar2), zziqjVar, zzitp.zzb(zzipn.class, zziqjVar.zza(), 1)));
            }
        }
        return true;
    }

    public abstract zzipw zzc();

    public abstract zzipb zzd();

    @Override // com.google.android.gms.internal.wear_companion.zziqx
    public final Level zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqx
    public final long zzf() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqx
    public final zzipq zzg() {
        zzipq zzipqVar = this.zze;
        if (zzipqVar != null) {
            return zzipqVar;
        }
        throw new IllegalStateException("cannot request log site information prior to postProcess()");
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqx
    public final zzisc zzh() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqx
    public final Object[] zzi() {
        zzitq.zzc(this.zzg != null, "cannot get arguments unless a template context exists");
        Object[] objArr = this.zzh;
        if (objArr != null) {
            return objArr;
        }
        throw new IllegalStateException("cannot get arguments before calling log()");
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqx
    public final Object zzj() {
        zzitq.zzc(this.zzg == null, "cannot get literal argument if a template context exists");
        Object[] objArr = this.zzh;
        if (objArr != null) {
            return objArr[0];
        }
        throw new IllegalStateException("cannot get literal argument before calling log()");
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqx
    public final boolean zzk() {
        zzipm zzipmVar = this.zzd;
        return zzipmVar != null && Boolean.TRUE.equals(zzipmVar.zzd(zzipl.zzg));
    }

    @Override // com.google.android.gms.internal.wear_companion.zziqx
    public final zzirf zzl() {
        zzipm zzipmVar = this.zzd;
        return zzipmVar != null ? zzipmVar : zzirf.zzg();
    }

    public final void zzm(zzipz zzipzVar, Object obj) {
        if (this.zzd == null) {
            this.zzd = new zzipm();
        }
        this.zzd.zze(zzipzVar, obj);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipw
    public final zzipw zzn(String str, String str2, int i, String str3) {
        zzipq zzipqVar = zzipq.zza;
        zzipp zzippVar = new zzipp(str, str2, i, str3, null);
        if (this.zze == null) {
            this.zze = zzippVar;
        }
        return zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipw
    public final void zzo(String str, Object obj) {
        zzipm zzipmVar;
        if (this.zze == null) {
            this.zze = zzirz.zzb().zzb(zzipn.class, 1);
        }
        zzipr zziprVarZza = this.zze;
        if (zziprVarZza != zzipq.zza) {
            zzipm zzipmVar2 = this.zzd;
            if (zzipmVar2 != null && zzipmVar2.zza() > 0) {
                zzitq.zza(zziprVarZza, "logSiteKey");
                int iZza = zzipmVar2.zza();
                for (int i = 0; i < iZza; i++) {
                    if (zzipl.zzf.equals(zzipmVar2.zzb(i))) {
                        Object objZzc = zzipmVar2.zzc(i);
                        zziprVarZza = objZzc instanceof zzipx ? ((zzipx) objZzc).zza(zziprVarZza) : zziqi.zza(zziprVarZza, objZzc);
                    }
                }
            }
        } else {
            zziprVarZza = null;
        }
        boolean zZzb = zzb(zziprVarZza);
        zziqe zziqeVar = this.zzf;
        if (zziqeVar != null) {
            int iZza2 = zziqd.zza(zziqeVar, zziprVarZza, this.zzd);
            if (zZzb && iZza2 > 0 && (zzipmVar = this.zzd) != null) {
                zzipmVar.zze(zzipl.zze, Integer.valueOf(iZza2));
            }
            zZzb &= iZza2 >= 0;
        }
        if (zZzb) {
            this.zzh = new Object[]{obj};
            if (str != zza) {
                this.zzg = new zzisc(zza(), str);
            }
            zzitd zzitdVarZzi = zzirz.zzi();
            if (!zzitdVarZzi.zzc()) {
                zzirf zzirfVarZzl = zzl();
                zzipz zzipzVar = zzipl.zzh;
                zzitd zzitdVar = (zzitd) zzirfVarZzl.zzd(zzipzVar);
                if (zzitdVar != null) {
                    zzitdVarZzi = zzitdVarZzi.zzd(zzitdVar);
                }
                zzm(zzipzVar, zzitdVarZzi);
            }
            zzd().zzd(this);
        }
    }
}
