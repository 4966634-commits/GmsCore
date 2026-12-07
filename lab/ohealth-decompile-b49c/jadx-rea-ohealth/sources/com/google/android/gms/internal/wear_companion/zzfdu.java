package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzfdu extends zzfdz {
    private zzfew zzd;

    public class zza {
        private zzfeo zza;
        private int zzb;
        private zzfew zzc;
        private zzfel zzd;

        public String toString() {
            return "RefreshPushTokenResponse.RefreshPushTokenResponseBuilder(result=" + this.zza + ", resultCode=" + this.zzb + ", webViewData=" + this.zzc + ", esErrorCode=" + this.zzd + ")";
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

        public zza zzd(zzfel zzfelVar) {
            this.zzd = zzfelVar;
            return this;
        }

        public zzfdu zze() {
            return new zzfdu(this.zza, this.zzb, this.zzc, this.zzd);
        }
    }

    public zzfdu(zzfew zzfewVar) {
        this.zzd = zzfewVar;
    }

    public static zza zza() {
        return new zza();
    }

    public zzfew zzb() {
        return this.zzd;
    }

    public zzfdu(zzfeo zzfeoVar, int i, zzfew zzfewVar, zzfel zzfelVar) {
        super(zzfeoVar, i, zzfelVar);
        this.zzd = zzfewVar;
    }
}
