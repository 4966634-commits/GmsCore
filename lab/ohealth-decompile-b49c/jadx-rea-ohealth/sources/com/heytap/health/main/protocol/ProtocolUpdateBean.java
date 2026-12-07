package com.heytap.health.main.protocol;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class ProtocolUpdateBean {
    private ProtocolVersionBean chargeServiceVersion;
    private ProtocolVersionBean numberIdentificationVersion;
    private ProtocolVersionBean privacyVersion;
    private ProtocolVersionBean protocolVersion;

    public ProtocolVersionBean getPrivacyVersion() {
        return this.privacyVersion;
    }

    public ProtocolVersionBean getProtocolVersion() {
        return this.protocolVersion;
    }

    public String toString() {
        return "ProtocolUpdateBean{protocolVersion=" + this.protocolVersion + ", privacyVersion=" + this.privacyVersion + ", numberIdentificationVersion=" + this.numberIdentificationVersion + ", chargeServiceVersion=" + this.chargeServiceVersion + AbstractJsonLexerKt.END_OBJ;
    }
}
