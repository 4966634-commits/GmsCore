package com.heytap.health.vo2.para;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class OutputTERT {
    public float aerobicTE;
    public int recoveryTime;

    public String toString() {
        return "Output{aerobicTE=" + this.aerobicTE + ", recoveryTime=" + this.recoveryTime + AbstractJsonLexerKt.END_OBJ;
    }
}
