package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzffp {
    SHARED_TOKEN(zzffm.zza, 0, 3),
    EAP_AKA("EAP-AKA", 10, 13),
    OPEN_ID("OpenID Connect", 20, 25),
    OAUTH2("OAuth2.0", 30, 34),
    CNB("Cellular Network Based", 40, 43),
    SMS_OTP("SMS OTP", 50, 56),
    IP_AUTH("IP Auth", 60, 62);

    private String zzh;
    private int zzi;
    private int zzj;

    zzffp(String str, int i, int i2) {
        this.zzh = str;
        this.zzi = i;
        this.zzj = i2;
    }

    public int zzb(zzffp zzffpVar) {
        return zzffpVar.zzi;
    }

    public int zzc(zzffp zzffpVar) {
        return zzffpVar.zzj;
    }

    public String zzd(zzffp zzffpVar) {
        return zzffpVar.zzh;
    }
}
