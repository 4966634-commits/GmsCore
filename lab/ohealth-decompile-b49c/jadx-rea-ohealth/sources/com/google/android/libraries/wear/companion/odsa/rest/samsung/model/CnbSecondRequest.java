package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import android.os.Build;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfkg;

/* loaded from: classes4.dex */
public class CnbSecondRequest extends RequestBase {

    @zzh(zza = "1.14")
    private String IMSI;

    @zzh(zza = "1.13")
    private String app;

    @zzh(zza = "5.00")
    private String entitlement_version;

    @zzg(zza = "1.13")
    private String imsi;
    private String terminal_id;

    @zzh(zza = "1.14")
    private String terminal_model;

    @zzh(zza = "1.14")
    private String terminal_sw_version;

    @zzh(zza = "1.14")
    private String terminal_vendor;

    @zzh(zza = "1.14")
    private Integer vers;

    private CnbSecondRequest(String str, String str2, String str3) {
        this.terminal_id = str;
        this.imsi = str2;
        this.IMSI = str3;
        if (zzfhd.zza().zzJ() == 3) {
            this.app = zzfhd.zza().zzai();
        } else if (zzfhd.zza().zzJ() == 1) {
            this.app = "CompanionDevice";
        }
        if (zzfhd.zza().zzM().compareTo(new zzfkg("5.0")) == 0) {
            this.entitlement_version = zzfjs.zzQ;
        } else {
            this.entitlement_version = zzfhd.zza().zzM().compareTo(new zzfkg("6.0")) >= 0 ? zzfhd.zza().zzM().toString() : null;
        }
        if (zzfhd.zza().zzab()) {
            this.terminal_vendor = Build.MANUFACTURER;
            this.terminal_model = Build.MODEL;
            this.terminal_sw_version = Build.VERSION.RELEASE;
            this.vers = Integer.valueOf(zzfhd.zza().zzaj());
        }
    }

    public static CnbSecondRequest make(String str, String str2, String str3) {
        return new CnbSecondRequest(str, str2, str3);
    }

    public String getApp() {
        return this.app;
    }

    public String getEntitlement_version() {
        return this.entitlement_version;
    }

    public String getImsi() {
        return this.imsi;
    }

    public String getTerminal_id() {
        return this.terminal_id;
    }

    public String getTerminal_model() {
        return this.terminal_model;
    }

    public String getTerminal_sw_version() {
        return this.terminal_sw_version;
    }

    public String getTerminal_vendor() {
        return this.terminal_vendor;
    }

    public Integer getVers() {
        return this.vers;
    }
}
