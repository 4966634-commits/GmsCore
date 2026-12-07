package com.google.android.gms.internal.wear_companion;

import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes3.dex */
public class zzfew {
    private zzfem zza;
    private String zzb;
    private HashMap<String, String> zzc;
    private String zzd;
    private HashSet<String> zze;

    public class zza {
        private zzfem zza;
        private String zzb;
        private HashMap<String, String> zzc;
        private String zzd;
        private HashSet<String> zze;

        public String toString() {
            return "WebViewData.WebViewDataBuilder(methodType=" + this.zza + ", url=" + this.zzb + ", headers=" + this.zzc + ", body=" + this.zzd + ", cookies=" + this.zze + ")";
        }

        public zza zza(zzfem zzfemVar) {
            this.zza = zzfemVar;
            return this;
        }

        public zza zzb(String str) {
            this.zzb = str;
            return this;
        }

        public zza zzc(HashMap<String, String> map) {
            this.zzc = map;
            return this;
        }

        public zza zzd(String str) {
            this.zzd = str;
            return this;
        }

        public zza zze(HashSet<String> hashSet) {
            this.zze = hashSet;
            return this;
        }

        public zzfew zzf() {
            return new zzfew(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
        }
    }

    public zzfew(zzfem zzfemVar, String str, HashMap<String, String> map, String str2, HashSet<String> hashSet) {
        this.zza = zzfemVar;
        this.zzb = str;
        this.zzc = map;
        this.zzd = str2;
        this.zze = hashSet;
    }

    public static zza zza() {
        return new zza();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfew)) {
            return false;
        }
        zzfew zzfewVar = (zzfew) obj;
        if (!zzfewVar.zzg(this)) {
            return false;
        }
        zzfem zzfemVarZzb = zzb();
        zzfem zzfemVarZzb2 = zzfewVar.zzb();
        if (zzfemVarZzb != null ? !zzfemVarZzb.equals(zzfemVarZzb2) : zzfemVarZzb2 != null) {
            return false;
        }
        String strZzc = zzc();
        String strZzc2 = zzfewVar.zzc();
        if (strZzc != null ? !strZzc.equals(strZzc2) : strZzc2 != null) {
            return false;
        }
        HashMap<String, String> mapZzd = zzd();
        HashMap<String, String> mapZzd2 = zzfewVar.zzd();
        if (mapZzd != null ? !mapZzd.equals(mapZzd2) : mapZzd2 != null) {
            return false;
        }
        String strZze = zze();
        String strZze2 = zzfewVar.zze();
        if (strZze != null ? !strZze.equals(strZze2) : strZze2 != null) {
            return false;
        }
        HashSet<String> hashSetZzf = zzf();
        HashSet<String> hashSetZzf2 = zzfewVar.zzf();
        return hashSetZzf != null ? hashSetZzf.equals(hashSetZzf2) : hashSetZzf2 == null;
    }

    public int hashCode() {
        zzfem zzfemVarZzb = zzb();
        int iHashCode = zzfemVarZzb == null ? 43 : zzfemVarZzb.hashCode();
        String strZzc = zzc();
        int iHashCode2 = strZzc == null ? 43 : strZzc.hashCode();
        int i = iHashCode + 59;
        HashMap<String, String> mapZzd = zzd();
        int iHashCode3 = mapZzd == null ? 43 : mapZzd.hashCode();
        int i2 = ((i * 59) + iHashCode2) * 59;
        String strZze = zze();
        int i3 = (i2 + iHashCode3) * 59;
        int iHashCode4 = strZze == null ? 43 : strZze.hashCode();
        HashSet<String> hashSetZzf = zzf();
        return ((i3 + iHashCode4) * 59) + (hashSetZzf != null ? hashSetZzf.hashCode() : 43);
    }

    public String toString() {
        return "WebViewData(mMethodType=" + zzb() + ", mUrl=" + zzc() + ", mHeaders=" + zzd() + ", mBody=" + zze() + ", mCookies=" + zzf() + ")";
    }

    public zzfem zzb() {
        return this.zza;
    }

    public String zzc() {
        return this.zzb;
    }

    public HashMap<String, String> zzd() {
        return this.zzc;
    }

    public String zze() {
        return this.zzd;
    }

    public HashSet<String> zzf() {
        return this.zze;
    }

    public boolean zzg(Object obj) {
        return obj instanceof zzfew;
    }
}
