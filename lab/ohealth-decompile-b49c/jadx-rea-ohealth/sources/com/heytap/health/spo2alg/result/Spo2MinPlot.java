package com.heytap.health.spo2alg.result;

import androidx.annotation.Keep;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes11.dex */
public class Spo2MinPlot {
    public byte[] spo21MinBuff;
    public int spo21MinBuffLen;
    public long spo2PlotStartUnix;

    public String toString() {
        return "Spo2MinPlot{spo2PlotStartUnix=" + this.spo2PlotStartUnix + ", spo21MinBuffLen=" + this.spo21MinBuffLen + ", spo21MinBuff=" + Arrays.toString(this.spo21MinBuff) + AbstractJsonLexerKt.END_OBJ;
    }
}
