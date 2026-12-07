package com.oplus.accountsdk.base.common.net.data;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import java.util.Map;

@Keep
/* loaded from: classes11.dex */
public class AcGetInitHostResponse {

    @SerializedName("countryDomainMapping")
    public Map<String, String> hostUrlMap;

    @SerializedName("refreshInterval")
    public long refreshInterval;

    @SerializedName(AcOpenGetTokenExecutor.COUNTRY_KEY)
    public String region;
}
