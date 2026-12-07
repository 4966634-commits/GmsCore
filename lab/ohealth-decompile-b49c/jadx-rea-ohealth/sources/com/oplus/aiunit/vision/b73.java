package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class b73 {
    public static final JsonReader.a a = JsonReader.a.a("nm", TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_SS, "hd", "d");

    public static z63 a(JsonReader jsonReader, x3b x3bVar, int i) throws IOException {
        boolean z = i == 3;
        boolean zW = false;
        String strL0 = null;
        me0<PointF, PointF> me0VarB = null;
        sd0 sd0VarI = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                me0VarB = qd0.b(jsonReader, x3bVar);
            } else if (iP0 == 2) {
                sd0VarI = oe0.i(jsonReader, x3bVar);
            } else if (iP0 == 3) {
                zW = jsonReader.W();
            } else if (iP0 != 4) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                z = jsonReader.f0() == 3;
            }
        }
        return new z63(strL0, me0VarB, sd0VarI, z, zW);
    }
}
