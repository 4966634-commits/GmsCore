package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzfdh extends zzfdz {
    private zzfew zzd;
    private zzfec zze;

    public class zza {
        private zzfeo zza;
        private int zzb;
        private zzfec zzc;
        private zzfew zzd;
        private zzfel zze;

        public String toString() {
            return "ChangeSubscriptionResponse.ChangeSubscriptionResponseBuilder(result=" + this.zza + ", resultCode=" + this.zzb + ", type=" + this.zzc + ", webViewData=" + this.zzd + ", esErrorCode=" + this.zze + ")";
        }

        public zza zza(zzfeo zzfeoVar) {
            this.zza = zzfeoVar;
            return this;
        }

        public zza zzb(int i) {
            this.zzb = i;
            return this;
        }

        public zza zzc(zzfec zzfecVar) {
            this.zzc = zzfecVar;
            return this;
        }

        public zza zzd(zzfew zzfewVar) {
            this.zzd = zzfewVar;
            return this;
        }

        public zza zze(zzfel zzfelVar) {
            this.zze = zzfelVar;
            return this;
        }

        public zzfdh zzf() {
            return new zzfdh(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
        }
    }

    public zzfdh(zzfew zzfewVar, zzfec zzfecVar) {
        this.zzd = zzfewVar;
        this.zze = zzfecVar;
    }

    public static zza zza() {
        return new zza();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfdh)) {
            return false;
        }
        zzfdh zzfdhVar = (zzfdh) obj;
        if (!zzfdhVar.zzd(this)) {
            return false;
        }
        zzfew zzfewVarZzb = zzb();
        zzfew zzfewVarZzb2 = zzfdhVar.zzb();
        if (zzfewVarZzb != null ? !zzfewVarZzb.equals(zzfewVarZzb2) : zzfewVarZzb2 != null) {
            return false;
        }
        zzfec zzfecVarZzc = zzc();
        zzfec zzfecVarZzc2 = zzfdhVar.zzc();
        return zzfecVarZzc != null ? zzfecVarZzc.equals(zzfecVarZzc2) : zzfecVarZzc2 == null;
    }

    public int hashCode() {
        zzfew zzfewVarZzb = zzb();
        int iHashCode = zzfewVarZzb == null ? 43 : zzfewVarZzb.hashCode();
        zzfec zzfecVarZzc = zzc();
        return ((iHashCode + 59) * 59) + (zzfecVarZzc != null ? zzfecVarZzc.hashCode() : 43);
    }

    public zzfew zzb() {
        return this.zzd;
    }

    public zzfec zzc() {
        return this.zze;
    }

    public boolean zzd(Object obj) {
        return obj instanceof zzfdh;
    }

    public zzfdh(zzfeo zzfeoVar, int i, zzfec zzfecVar, zzfew zzfewVar, zzfel zzfelVar) {
        super(zzfeoVar, i, zzfelVar);
        this.zzd = zzfewVar;
        this.zze = zzfecVar;
    }
}
