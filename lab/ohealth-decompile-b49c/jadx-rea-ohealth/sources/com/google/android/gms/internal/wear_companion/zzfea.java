package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzfea {
    private String zza;
    private zzfev zzb;
    private zzfet zzc;
    private zzfeu zzd;
    private zzfeu zze;
    private zzfeu zzf;

    public class zza {
        private String zza;
        private zzfev zzb;
        private zzfet zzc;
        private zzfeu zzd;
        private zzfeu zze;
        private zzfeu zzf;

        public String toString() {
            return "ActivationStatusData.ActivationStatusDataBuilder(secondaryDeviceIccid=" + this.zza + ", subscriptionStatus=" + this.zzb + ", serviceStatus=" + this.zzc + ", callForkStatus=" + this.zzd + ", msgSyncStatus=" + this.zze + ", logSyncStatus=" + this.zzf + ")";
        }

        public zza zza(String str) {
            this.zza = str;
            return this;
        }

        public zza zzb(zzfev zzfevVar) {
            this.zzb = zzfevVar;
            return this;
        }

        public zza zzc(zzfet zzfetVar) {
            this.zzc = zzfetVar;
            return this;
        }

        public zza zzd(zzfeu zzfeuVar) {
            this.zzd = zzfeuVar;
            return this;
        }

        public zza zze(zzfeu zzfeuVar) {
            this.zze = zzfeuVar;
            return this;
        }

        public zza zzf(zzfeu zzfeuVar) {
            this.zzf = zzfeuVar;
            return this;
        }

        public zzfea zzg() {
            return new zzfea(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
        }
    }

    public zzfea(String str, zzfev zzfevVar, zzfet zzfetVar, zzfeu zzfeuVar, zzfeu zzfeuVar2, zzfeu zzfeuVar3) {
        this.zza = str;
        this.zzb = zzfevVar;
        this.zzc = zzfetVar;
        this.zzd = zzfeuVar;
        this.zze = zzfeuVar2;
        this.zzf = zzfeuVar3;
    }

    public static zza zza() {
        return new zza();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfea)) {
            return false;
        }
        zzfea zzfeaVar = (zzfea) obj;
        if (!zzfeaVar.zzn(this)) {
            return false;
        }
        String strZzh = zzh();
        String strZzh2 = zzfeaVar.zzh();
        if (strZzh != null ? !strZzh.equals(strZzh2) : strZzh2 != null) {
            return false;
        }
        zzfev zzfevVarZzi = zzi();
        zzfev zzfevVarZzi2 = zzfeaVar.zzi();
        if (zzfevVarZzi != null ? !zzfevVarZzi.equals(zzfevVarZzi2) : zzfevVarZzi2 != null) {
            return false;
        }
        zzfet zzfetVarZzj = zzj();
        zzfet zzfetVarZzj2 = zzfeaVar.zzj();
        if (zzfetVarZzj != null ? !zzfetVarZzj.equals(zzfetVarZzj2) : zzfetVarZzj2 != null) {
            return false;
        }
        zzfeu zzfeuVarZzk = zzk();
        zzfeu zzfeuVarZzk2 = zzfeaVar.zzk();
        if (zzfeuVarZzk != null ? !zzfeuVarZzk.equals(zzfeuVarZzk2) : zzfeuVarZzk2 != null) {
            return false;
        }
        zzfeu zzfeuVarZzl = zzl();
        zzfeu zzfeuVarZzl2 = zzfeaVar.zzl();
        if (zzfeuVarZzl != null ? !zzfeuVarZzl.equals(zzfeuVarZzl2) : zzfeuVarZzl2 != null) {
            return false;
        }
        zzfeu zzfeuVarZzm = zzm();
        zzfeu zzfeuVarZzm2 = zzfeaVar.zzm();
        return zzfeuVarZzm != null ? zzfeuVarZzm.equals(zzfeuVarZzm2) : zzfeuVarZzm2 == null;
    }

    public int hashCode() {
        String strZzh = zzh();
        int iHashCode = strZzh == null ? 43 : strZzh.hashCode();
        zzfev zzfevVarZzi = zzi();
        int iHashCode2 = zzfevVarZzi == null ? 43 : zzfevVarZzi.hashCode();
        int i = iHashCode + 59;
        zzfet zzfetVarZzj = zzj();
        int iHashCode3 = zzfetVarZzj == null ? 43 : zzfetVarZzj.hashCode();
        int i2 = ((i * 59) + iHashCode2) * 59;
        zzfeu zzfeuVarZzk = zzk();
        int iHashCode4 = ((i2 + iHashCode3) * 59) + (zzfeuVarZzk == null ? 43 : zzfeuVarZzk.hashCode());
        zzfeu zzfeuVarZzl = zzl();
        int i3 = iHashCode4 * 59;
        int iHashCode5 = zzfeuVarZzl == null ? 43 : zzfeuVarZzl.hashCode();
        zzfeu zzfeuVarZzm = zzm();
        return ((i3 + iHashCode5) * 59) + (zzfeuVarZzm != null ? zzfeuVarZzm.hashCode() : 43);
    }

    public String toString() {
        return "ActivationStatusData(mSecondaryDeviceIccid=" + zzh() + ", mSubscriptionStatus=" + zzi() + ", mServiceStatus=" + zzj() + ", mCallForkStatus=" + zzk() + ", mMsgSyncStatus=" + zzl() + ", mLogSyncStatus=" + zzm() + ")";
    }

    public void zzb(String str) {
        this.zza = str;
    }

    public void zzc(zzfev zzfevVar) {
        this.zzb = zzfevVar;
    }

    public void zzd(zzfet zzfetVar) {
        this.zzc = zzfetVar;
    }

    public void zze(zzfeu zzfeuVar) {
        this.zzd = zzfeuVar;
    }

    public void zzf(zzfeu zzfeuVar) {
        this.zze = zzfeuVar;
    }

    public void zzg(zzfeu zzfeuVar) {
        this.zzf = zzfeuVar;
    }

    public String zzh() {
        return this.zza;
    }

    public zzfev zzi() {
        return this.zzb;
    }

    public zzfet zzj() {
        return this.zzc;
    }

    public zzfeu zzk() {
        return this.zzd;
    }

    public zzfeu zzl() {
        return this.zze;
    }

    public zzfeu zzm() {
        return this.zzf;
    }

    public boolean zzn(Object obj) {
        return obj instanceof zzfea;
    }
}
