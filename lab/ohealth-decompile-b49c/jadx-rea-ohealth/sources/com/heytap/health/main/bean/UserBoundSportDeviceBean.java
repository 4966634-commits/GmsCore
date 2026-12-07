package com.heytap.health.main.bean;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class UserBoundSportDeviceBean {
    private boolean checkStatus;

    public boolean isCheckStatus() {
        return this.checkStatus;
    }

    public void setCheckStatus(boolean z) {
        this.checkStatus = z;
    }

    public String toString() {
        return "UserBoundSportDeviceBean{checkStatus=" + this.checkStatus + AbstractJsonLexerKt.END_OBJ;
    }
}
