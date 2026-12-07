package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import android.os.Build;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfkg;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
public class InitialRequestTs43 extends RequestBase {
    private String EAP_ID;
    private String entitlement_version;
    private String terminal_id;
    private Integer vers = Integer.valueOf(zzfhd.zza().zzaj());
    private String app = zzfhd.zza().zzai();
    private String terminal_vendor = zzfkj.zzh(Build.MANUFACTURER, 4);
    private String terminal_model = zzfkj.zzh(Build.MODEL, 10);
    private String terminal_sw_version = zzfkj.zzh(Build.VERSION.RELEASE, 20);

    private InitialRequestTs43(String str, String str2) {
        this.terminal_id = str;
        this.EAP_ID = str2;
        if (zzfhd.zza().zzM().compareTo(new zzfkg("5.0")) == 0) {
            this.entitlement_version = zzfjs.zzQ;
        } else {
            this.entitlement_version = zzfhd.zza().zzM().compareTo(new zzfkg("6.0")) >= 0 ? zzfhd.zza().zzM().toString() : null;
        }
        OdsaLog.d("SAMSUNG - EAP Identity response : ".concat(String.valueOf(str2)));
    }

    public static InitialRequestTs43 make(@Nullable String str, @Nullable String str2) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("terminal_id is null");
        }
        if (str2 != null) {
            return new InitialRequestTs43(str, str2);
        }
        throw new IllegalArgumentException("imsi_eap is null");
    }

    public String getApp() {
        return this.app;
    }

    public String getEAP_ID() {
        return this.EAP_ID;
    }

    public String getEntitlement_version() {
        return this.entitlement_version;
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
