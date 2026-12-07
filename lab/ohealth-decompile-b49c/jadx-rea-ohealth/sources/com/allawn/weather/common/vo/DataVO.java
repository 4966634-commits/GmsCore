package com.allawn.weather.common.vo;

import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class DataVO implements Serializable {
    private Long expireTime;

    public Long getExpireTime() {
        return this.expireTime;
    }

    public void setExpireTime(Long l) {
        this.expireTime = l;
    }

    public String toString() {
        return "DataVO{expireTime=" + this.expireTime + AbstractJsonLexerKt.END_OBJ;
    }
}
