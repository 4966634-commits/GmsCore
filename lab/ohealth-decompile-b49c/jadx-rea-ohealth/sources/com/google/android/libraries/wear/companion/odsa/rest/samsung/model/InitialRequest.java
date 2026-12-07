package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import androidx.annotation.Nullable;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
public class InitialRequest extends RequestBase {

    @zzh(zza = "1.13")
    private String app = "CompanionDevice";

    @zzj(zza = "IMSI_EAP")
    private String imsi_eap;
    private String terminal_id;

    private InitialRequest(String str, String str2) {
        this.terminal_id = str;
        this.imsi_eap = str2;
        OdsaLog.d("SAMSUNG - EAP Identity response : ".concat(String.valueOf(str2)));
    }

    public static InitialRequest make(@Nullable String str, @Nullable String str2) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("terminal_id is null");
        }
        if (str2 != null) {
            return new InitialRequest(str, str2);
        }
        throw new IllegalArgumentException("imsi_eap is null");
    }

    public String getApp() {
        return this.app;
    }

    public String getImsi_eap() {
        return this.imsi_eap;
    }

    public String getTerminal_id() {
        return this.terminal_id;
    }
}
