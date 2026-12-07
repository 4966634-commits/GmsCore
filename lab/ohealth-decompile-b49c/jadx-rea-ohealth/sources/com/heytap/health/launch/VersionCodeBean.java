package com.heytap.health.launch;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class VersionCodeBean {
    private long privacyVersion;
    private long protocolVersion;

    public long getPrivacyVersion() {
        return this.privacyVersion;
    }

    public long getProtocolVersion() {
        return this.protocolVersion;
    }

    public void setPrivacyVersion(long j) {
        this.privacyVersion = j;
    }

    public void setProtocolVersion(long j) {
        this.protocolVersion = j;
    }

    public String toString() {
        return "VersionCodeBean{protocolVersion=" + this.protocolVersion + ", privacyVersion=" + this.privacyVersion + AbstractJsonLexerKt.END_OBJ;
    }
}
