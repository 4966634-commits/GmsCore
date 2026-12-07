package com.oplus.accountsdk.base.sdk.teenageauth;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class AcTeenagerVerifyResult {
    private String ticket;

    public AcTeenagerVerifyResult() {
    }

    public String getTicket() {
        return this.ticket;
    }

    public void setTicket(String str) {
        this.ticket = str;
    }

    public String toString() {
        return "AcVerifyResultData{ticket='" + this.ticket + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public AcTeenagerVerifyResult(String str) {
        this.ticket = str;
    }
}
