package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;

/* loaded from: classes10.dex */
public class n7o {

    @SerializedName("userId")
    private String a;

    @SerializedName("userName")
    private String b;

    @SerializedName(AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY)
    private String c;

    @SerializedName("userNameNeedModify")
    private boolean d;

    @SerializedName("status")
    private String e;

    @SerializedName(AcOpenGetTokenExecutor.COUNTRY_KEY)
    private String f;

    public String a() {
        return this.c;
    }
}
