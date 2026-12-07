package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzfdf extends zzfdz {

    public class zza {
        private zzfeo zza;
        private int zzb;
        private zzfel zzc;

        public String toString() {
            return "CancelSubscriptionResponse.CancelSubscriptionResponseBuilder(result=" + this.zza + ", resultCode=" + this.zzb + ", esErrorCode=" + this.zzc + ")";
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

        public zzfdf zzd() {
            return new zzfdf(this.zza, this.zzb, this.zzc);
        }
    }

    public zzfdf(zzfeo zzfeoVar, int i, zzfel zzfelVar) {
        super(zzfeoVar, i, zzfelVar);
    }

    public static zza zza() {
        return new zza();
    }
}
