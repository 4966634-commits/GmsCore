package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzfdw extends zzfdz {
    private zzfew zzd;
    private zzfeg zze;
    private boolean zzf;

    public class zza {
        private zzfeo zza;
        private int zzb;
        private zzfew zzc;
        private zzfeg zzd;
        private boolean zze;
        private zzfel zzf;

        public String toString() {
            return "StartSubscriptionResponse.StartSubscriptionResponseBuilder(result=" + this.zza + ", resultCode=" + this.zzb + ", webViewData=" + this.zzc + ", downloadInfo=" + this.zzd + ", provisioningRequired=" + this.zze + ", esErrorCode=" + this.zzf + ")";
        }

        public zza zza(zzfeo zzfeoVar) {
            this.zza = zzfeoVar;
            return this;
        }

        public zza zzb(int i) {
            this.zzb = i;
            return this;
        }

        public zza zzc(zzfew zzfewVar) {
            this.zzc = zzfewVar;
            return this;
        }

        public zza zzd(zzfeg zzfegVar) {
            this.zzd = zzfegVar;
            return this;
        }

        public zza zze(boolean z) {
            this.zze = z;
            return this;
        }

        public zza zzf(zzfel zzfelVar) {
            this.zzf = zzfelVar;
            return this;
        }

        public zzfdw zzg() {
            return new zzfdw(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
        }
    }

    public zzfdw(zzfew zzfewVar, zzfeg zzfegVar, boolean z) {
        this.zzd = zzfewVar;
        this.zze = zzfegVar;
        this.zzf = z;
    }

    public static zza zza() {
        return new zza();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfdw)) {
            return false;
        }
        zzfdw zzfdwVar = (zzfdw) obj;
        if (!zzfdwVar.zze(this) || zzd() != zzfdwVar.zzd()) {
            return false;
        }
        zzfew zzfewVarZzb = zzb();
        zzfew zzfewVarZzb2 = zzfdwVar.zzb();
        if (zzfewVarZzb != null ? !zzfewVarZzb.equals(zzfewVarZzb2) : zzfewVarZzb2 != null) {
            return false;
        }
        zzfeg zzfegVarZzc = zzc();
        zzfeg zzfegVarZzc2 = zzfdwVar.zzc();
        return zzfegVarZzc != null ? zzfegVarZzc.equals(zzfegVarZzc2) : zzfegVarZzc2 == null;
    }

    public int hashCode() {
        int i = true != zzd() ? 97 : 79;
        zzfew zzfewVarZzb = zzb();
        int iHashCode = zzfewVarZzb == null ? 43 : zzfewVarZzb.hashCode();
        int i2 = i + 59;
        zzfeg zzfegVarZzc = zzc();
        return (((i2 * 59) + iHashCode) * 59) + (zzfegVarZzc != null ? zzfegVarZzc.hashCode() : 43);
    }

    public zzfew zzb() {
        return this.zzd;
    }

    public zzfeg zzc() {
        return this.zze;
    }

    public boolean zzd() {
        return this.zzf;
    }

    public boolean zze(Object obj) {
        return obj instanceof zzfdw;
    }

    public zzfdw(zzfeo zzfeoVar, int i, zzfew zzfewVar, zzfeg zzfegVar, boolean z, zzfel zzfelVar) {
        super(zzfeoVar, i, zzfelVar);
        this.zzd = zzfewVar;
        this.zze = zzfegVar;
        this.zzf = z;
    }
}
