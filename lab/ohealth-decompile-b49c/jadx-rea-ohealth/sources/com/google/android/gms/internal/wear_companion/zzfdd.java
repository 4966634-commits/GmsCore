package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzfdd extends zzfdz {
    private zzfeh zzd;
    private zzfea zze;
    private zzfew zzf;

    public class zza {
        private zzfeo zza;
        private int zzb;
        private zzfel zzc;
        private zzfeh zzd;
        private zzfea zze;
        private zzfew zzf;

        public String toString() {
            return "ActivateServiceResponse.ActivateServiceResponseBuilder(result=" + this.zza + ", resultCode=" + this.zzb + ", esErrorCode=" + this.zzc + ", downloadtype=" + this.zzd + ", activationResult=" + this.zze + ", webViewData=" + this.zzf + ")";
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

        public zza zzd(zzfeh zzfehVar) {
            this.zzd = zzfehVar;
            return this;
        }

        public zza zze(zzfea zzfeaVar) {
            this.zze = zzfeaVar;
            return this;
        }

        public zza zzf(zzfew zzfewVar) {
            this.zzf = zzfewVar;
            return this;
        }

        public zzfdd zzg() {
            return new zzfdd(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
        }
    }

    public zzfdd(zzfeo zzfeoVar, int i, zzfel zzfelVar, zzfeh zzfehVar, zzfea zzfeaVar, zzfew zzfewVar) {
        super(zzfeoVar, i, zzfelVar);
        this.zzd = zzfehVar;
        this.zze = zzfeaVar;
        this.zzf = zzfewVar;
    }

    public static zza zza() {
        return new zza();
    }

    public zzfeh zzb() {
        return this.zzd;
    }

    public zzfea zzc() {
        return this.zze;
    }

    public zzfew zzd() {
        return this.zzf;
    }
}
