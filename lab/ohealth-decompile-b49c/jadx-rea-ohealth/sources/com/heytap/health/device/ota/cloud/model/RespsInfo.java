package com.heytap.health.device.ota.cloud.model;

import androidx.annotation.Keep;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class RespsInfo {
    public List<OTAModule> modules;
    public String msg;
    public int resultCode;

    public String toString() {
        return "RespsInfo{modules=" + this.modules + ", msg='" + this.msg + "', resultCode=" + this.resultCode + AbstractJsonLexerKt.END_OBJ;
    }
}
