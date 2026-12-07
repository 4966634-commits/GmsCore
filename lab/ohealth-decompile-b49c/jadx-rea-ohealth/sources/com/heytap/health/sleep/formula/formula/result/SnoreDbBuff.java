package com.heytap.health.sleep.formula.formula.result;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class SnoreDbBuff {
    public long snoreDbStartUnix;
    public float snoreMaxDb;
    public float snoreMeanDb;
    public float snoreMinDb;
    public byte snoreNum;

    public String toString() {
        return "SnoreDbBuff{, snoreDbStartUnix=" + this.snoreDbStartUnix + ", snoreMaxDb=" + this.snoreMaxDb + ", snoreMinDb=" + this.snoreMinDb + ", snoreMeanDb=" + this.snoreMeanDb + ", snoreNum=" + ((int) this.snoreNum) + AbstractJsonLexerKt.END_OBJ;
    }
}
