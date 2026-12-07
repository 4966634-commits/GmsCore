package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public class zzfdn extends zzfdz {
    private List<zzfea> zzd;
    private zzfew zze;
    private int zzf;

    public class zza {
        private zzfeo zza;
        private int zzb;
        private zzfel zzc;
        private List<zzfea> zzd;
        private zzfew zze;
        private int zzf;

        public String toString() {
            return "CheckOneNumberResponse.CheckOneNumberResponseBuilder(result=" + this.zza + ", resultCode=" + this.zzb + ", esErrorCode=" + this.zzc + ", activationStatusDataList=" + this.zzd + ", webViewData=" + this.zze + ", pollingInterval=" + this.zzf + ")";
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

        public zza zzd(List<zzfea> list) {
            this.zzd = list;
            return this;
        }

        public zza zze(zzfew zzfewVar) {
            this.zze = zzfewVar;
            return this;
        }

        public zza zzf(int i) {
            this.zzf = i;
            return this;
        }

        public zzfdn zzg() {
            return new zzfdn(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
        }
    }

    public zzfdn(List<zzfea> list, zzfew zzfewVar, int i) {
        this.zzd = list;
        this.zze = zzfewVar;
        this.zzf = i;
    }

    public static zza zza() {
        return new zza();
    }

    public List<zzfea> zzb() {
        return this.zzd;
    }

    public zzfew zzc() {
        return this.zze;
    }

    public int zzd() {
        return this.zzf;
    }

    public zzfdn(zzfeo zzfeoVar, int i, zzfel zzfelVar, List<zzfea> list, zzfew zzfewVar, int i2) {
        super(zzfeoVar, i, zzfelVar);
        this.zzd = list;
        this.zze = zzfewVar;
        this.zzf = i2;
    }
}
