package com.heytap.health.main.protocol;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class ProtocolVersionBean {
    private int contentType;
    private int maxAppVersion;
    private int minAppVersion;
    private long version;

    public int getMaxAppVersion() {
        return this.maxAppVersion;
    }

    public int getMinAppVersion() {
        return this.minAppVersion;
    }

    public long getVersion() {
        return this.version;
    }

    public void setVersion(long j) {
        this.version = j;
    }

    public String toString() {
        return "ProtocolVersionBean{contentType=" + this.contentType + ", version=" + this.version + ", minAppVersion=" + this.minAppVersion + ", maxAppVersion=" + this.maxAppVersion + AbstractJsonLexerKt.END_OBJ;
    }
}
