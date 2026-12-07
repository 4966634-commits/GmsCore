package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzfhf {
    private String zza;
    private String zzb;
    private int zzc;

    public class zza {
        private String zza;
        private String zzb;
        private int zzc;

        public String toString() {
            return "CompanionConfigurationTS43.CompanionConfigurationTS43Builder(iccid=" + this.zza + ", companionDeviceService=" + this.zzb + ", serviceStatus=" + this.zzc + ")";
        }

        public zza zza(String str) {
            this.zza = str;
            return this;
        }

        public zza zzb(String str) {
            this.zzb = str;
            return this;
        }

        public zza zzc(int i) {
            this.zzc = i;
            return this;
        }

        public zzfhf zzd() {
            return new zzfhf(this.zza, this.zzb, this.zzc);
        }
    }

    public zzfhf(String str, String str2, int i) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
    }

    public static zza zza() {
        return new zza();
    }

    public String zzb() {
        return this.zza;
    }

    public String zzc() {
        return this.zzb;
    }

    public int zzd() {
        return this.zzc;
    }
}
