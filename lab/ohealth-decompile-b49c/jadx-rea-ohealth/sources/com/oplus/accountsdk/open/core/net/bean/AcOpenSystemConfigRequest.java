package com.oplus.accountsdk.open.core.net.bean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes11.dex */
public class AcOpenSystemConfigRequest {
    public String configType;
    public int version;

    public AcOpenSystemConfigRequest(String str, int i) {
        this.configType = str;
        this.version = i;
    }
}
