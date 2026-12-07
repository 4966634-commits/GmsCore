package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import android.os.Build;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfkg;
import com.google.android.gms.internal.wear_companion.zzfkj;

/* loaded from: classes4.dex */
public class OpenIdRequest {
    private static final zzfkg esVERSION14 = new zzfkg("1.14");
    private String app;
    private String companion_terminal_id;
    private String entitlement_version;
    private String terminal_id;
    private String terminal_model;
    private String terminal_sw_version;
    private String terminal_vendor;
    private int vers;

    private OpenIdRequest(String str) {
        this.terminal_id = str;
        if (zzfhd.zza().zzJ() == 3) {
            this.app = zzfhd.zza().zzai();
        } else if (zzfhd.zza().zzJ() == 1) {
            this.app = "CompanionDevice";
        }
        if (zzfhd.zza().zzM().compareTo(new zzfkg("5.0")) == 0) {
            this.entitlement_version = zzfjs.zzQ;
        } else if (zzfhd.zza().zzM().compareTo(new zzfkg("6.0")) >= 0) {
            this.entitlement_version = zzfhd.zza().zzM().toString();
        } else {
            this.entitlement_version = null;
        }
        if (zzfhd.zza().zzab() || zzfhd.zza().zzJ() == 3) {
            this.terminal_vendor = zzfkj.zzh(Build.MANUFACTURER, 4);
            this.terminal_model = zzfkj.zzh(Build.MODEL, 10);
            this.terminal_sw_version = zzfkj.zzh(Build.VERSION.RELEASE, 20);
            this.vers = zzfhd.zza().zzaj();
        }
        if (zzfhd.zza().zzak()) {
            this.companion_terminal_id = zzfhd.zza().zzD();
        } else {
            this.companion_terminal_id = null;
        }
    }

    public static OpenIdRequest make(@Nullable String str) throws IllegalArgumentException {
        if (str != null) {
            return new OpenIdRequest(str);
        }
        throw new IllegalArgumentException("terminal_id is null");
    }

    public String getApp() {
        return this.app;
    }

    public String getCompanion_terminal_id() {
        return this.companion_terminal_id;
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

    public int getVers() {
        return this.vers;
    }
}
