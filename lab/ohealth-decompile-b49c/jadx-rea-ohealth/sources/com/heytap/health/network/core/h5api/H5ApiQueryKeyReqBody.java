package com.heytap.health.network.core.h5api;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: classes10.dex */
public class H5ApiQueryKeyReqBody {

    @SerializedName("appId")
    private String appId;

    @SerializedName("version")
    private Long version;

    public H5ApiQueryKeyReqBody(String str, Long l) {
        this.appId = str;
        this.version = l;
    }
}
