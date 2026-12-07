package com.oplus.accountsdk.base.account.refresh.api.bean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes11.dex */
public class AcRefreshTokenRequest {
    private String envInfo;

    public AcRefreshTokenRequest(String str) {
        this.envInfo = str;
    }

    public String getEnvInfo() {
        return this.envInfo;
    }

    public void setEnvInfo(String str) {
        this.envInfo = str;
    }
}
