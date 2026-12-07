package com.heytap.health.account.oppo;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes8.dex */
public class LoginBean {
    private String ssoid;

    public String getSsoid() {
        return this.ssoid;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
    }

    public String toString() {
        return "LoginBean{ssoid='" + this.ssoid + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
