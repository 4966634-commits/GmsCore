package com.oplus.accountsdk.open.core.beans;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes11.dex */
public class AcRefreshTokenRequest {
    private String envInfo;
    private String[] packages;
    private String ssoid;

    public AcRefreshTokenRequest(String str, String[] strArr, String str2) {
        this.envInfo = str2;
        this.ssoid = str;
        this.packages = strArr;
    }

    public String getEnvInfo() {
        return this.envInfo;
    }

    public void setEnvInfo(String str) {
        this.envInfo = str;
    }
}
