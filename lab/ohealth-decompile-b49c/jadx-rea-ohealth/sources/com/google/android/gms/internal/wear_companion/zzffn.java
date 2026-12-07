package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzffn {
    private zzffo zza;
    private zzfew zzb;
    private zzfel zzc;
    private int zzd;

    public class zza {
        private zzffo zza;
        private zzfew zzb;
        private zzfel zzc;
        private int zzd;

        public String toString() {
            return "AuthResponse.AuthResponseBuilder(result=" + this.zza + ", webViewData=" + this.zzb + ", esErrorCode=" + this.zzc + ", flowState=" + this.zzd + ")";
        }

        public zza zza(zzffo zzffoVar) {
            this.zza = zzffoVar;
            return this;
        }

        public zza zzb(zzfew zzfewVar) {
            this.zzb = zzfewVar;
            return this;
        }

        public zza zzc(zzfel zzfelVar) {
            this.zzc = zzfelVar;
            return this;
        }

        public zza zzd(int i) {
            this.zzd = i;
            return this;
        }

        public zzffn zze() {
            return new zzffn(this.zza, this.zzb, this.zzc, this.zzd);
        }
    }

    public zzffn(zzffo zzffoVar, zzfew zzfewVar, zzfel zzfelVar, int i) {
        this.zza = zzffoVar;
        this.zzb = zzfewVar;
        this.zzc = zzfelVar;
        this.zzd = i;
    }

    public static zza zza() {
        return new zza();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzffn)) {
            return false;
        }
        zzffn zzffnVar = (zzffn) obj;
        if (!zzffnVar.zzf(this) || zze() != zzffnVar.zze()) {
            return false;
        }
        zzffo zzffoVarZzb = zzb();
        zzffo zzffoVarZzb2 = zzffnVar.zzb();
        if (zzffoVarZzb != null ? !zzffoVarZzb.equals(zzffoVarZzb2) : zzffoVarZzb2 != null) {
            return false;
        }
        zzfew zzfewVarZzc = zzc();
        zzfew zzfewVarZzc2 = zzffnVar.zzc();
        if (zzfewVarZzc != null ? !zzfewVarZzc.equals(zzfewVarZzc2) : zzfewVarZzc2 != null) {
            return false;
        }
        zzfel zzfelVarZzd = zzd();
        zzfel zzfelVarZzd2 = zzffnVar.zzd();
        return zzfelVarZzd != null ? zzfelVarZzd.equals(zzfelVarZzd2) : zzfelVarZzd2 == null;
    }

    public int hashCode() {
        int iZze = zze() + 59;
        zzffo zzffoVarZzb = zzb();
        int iHashCode = zzffoVarZzb == null ? 43 : zzffoVarZzb.hashCode();
        zzfew zzfewVarZzc = zzc();
        int i = ((iZze * 59) + iHashCode) * 59;
        int iHashCode2 = zzfewVarZzc == null ? 43 : zzfewVarZzc.hashCode();
        zzfel zzfelVarZzd = zzd();
        return ((i + iHashCode2) * 59) + (zzfelVarZzd != null ? zzfelVarZzd.hashCode() : 43);
    }

    public String toString() {
        return "AuthResponse(mResult=" + zzb() + ", mWebViewData=" + zzc() + ", mEsErrorCode=" + zzd() + ", mFlowState=" + zze() + ")";
    }

    public zzffo zzb() {
        return this.zza;
    }

    public zzfew zzc() {
        return this.zzb;
    }

    public zzfel zzd() {
        return this.zzc;
    }

    public int zze() {
        return this.zzd;
    }

    public boolean zzf(Object obj) {
        return obj instanceof zzffn;
    }

    public void zzg(int i) {
        this.zzd = i;
    }
}
