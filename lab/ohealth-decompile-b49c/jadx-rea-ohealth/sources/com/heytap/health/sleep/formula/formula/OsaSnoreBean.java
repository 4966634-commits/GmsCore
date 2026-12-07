package com.heytap.health.sleep.formula.formula;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class OsaSnoreBean {
    public int recordFileLen;
    public long recordStartUnix;
    public int snoreDataLen;
    public OsaSnoreModelSummaryBean snoreModelSummary;
    public int snoreOsaModelLen;
    public OsaSnoreInfoBean[] snoreDataBuf = {new OsaSnoreInfoBean()};
    public OsaSnoreModelInfoBean[] snoreOsaModelBuf = {new OsaSnoreModelInfoBean()};

    public String toString() {
        return "OsaSnoreBean{recordStartUnix=" + this.recordStartUnix + ", recordFileLen=" + this.recordFileLen + ", snoreDataLen=" + this.snoreDataLen + AbstractJsonLexerKt.END_OBJ;
    }
}
