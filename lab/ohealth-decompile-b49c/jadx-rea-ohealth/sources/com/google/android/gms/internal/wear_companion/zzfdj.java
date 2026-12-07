package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzfdj extends zzfdz {
    private zzfeg zzd;
    private int zze;

    public class zza {
        private zzfeo zza;
        private int zzb;
        private zzfel zzc;
        private zzfeg zzd;
        private int zze;

        public String toString() {
            return "CheckDownloadInfoResponse.CheckDownloadInfoResponseBuilder(result=" + this.zza + ", resultCode=" + this.zzb + ", esErrorCode=" + this.zzc + ", downloadInfo=" + this.zzd + ", pollingInterval=" + this.zze + ")";
        }

        public zza zza(zzfeo zzfeoVar) {
            this.zza = zzfeoVar;
            return this;
        }

        public zza zzb(int i) {
            this.zzb = i;
            return this;
        }

        public zza zzc(zzfel zzfelVar) {
            this.zzc = zzfelVar;
            return this;
        }

        public zza zzd(zzfeg zzfegVar) {
            this.zzd = zzfegVar;
            return this;
        }

        public zza zze(int i) {
            this.zze = i;
            return this;
        }

        public zzfdj zzf() {
            return new zzfdj(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
        }
    }

    public zzfdj(zzfeg zzfegVar, int i) {
        this.zzd = zzfegVar;
        this.zze = i;
    }

    public static zza zza() {
        return new zza();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfdj)) {
            return false;
        }
        zzfdj zzfdjVar = (zzfdj) obj;
        if (!zzfdjVar.zzd(this) || zzc() != zzfdjVar.zzc()) {
            return false;
        }
        zzfeg zzfegVarZzb = zzb();
        zzfeg zzfegVarZzb2 = zzfdjVar.zzb();
        return zzfegVarZzb != null ? zzfegVarZzb.equals(zzfegVarZzb2) : zzfegVarZzb2 == null;
    }

    public int hashCode() {
        int iZzc = zzc() + 59;
        zzfeg zzfegVarZzb = zzb();
        return (iZzc * 59) + (zzfegVarZzb == null ? 43 : zzfegVarZzb.hashCode());
    }

    public zzfeg zzb() {
        return this.zzd;
    }

    public int zzc() {
        return this.zze;
    }

    public boolean zzd(Object obj) {
        return obj instanceof zzfdj;
    }

    public zzfdj(zzfeo zzfeoVar, int i, zzfel zzfelVar, zzfeg zzfegVar, int i2) {
        super(zzfeoVar, i, zzfelVar);
        this.zzd = zzfegVar;
        this.zze = i2;
    }
}
