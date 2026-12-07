package com.heytap.health.core.provider.auth.struct;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: classes10.dex */
public class PullWhiteCallerListParas {

    @SerializedName("switchType")
    int switchType;

    public PullWhiteCallerListParas(int i) {
        this.switchType = i;
    }
}
