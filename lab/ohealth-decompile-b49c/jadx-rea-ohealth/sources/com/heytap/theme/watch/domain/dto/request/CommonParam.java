package com.heytap.theme.watch.domain.dto.request;

import com.oplus.aiunit.vision.tjm;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class CommonParam {

    @tjm(1)
    private String token;

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String toString() {
        return "CommonParam{token='" + this.token + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
