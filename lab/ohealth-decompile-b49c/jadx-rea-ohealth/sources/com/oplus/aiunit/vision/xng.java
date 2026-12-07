package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class xng {
    public static final JsonReader.a a = JsonReader.a.a("nm", TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_SS, "r", "hd");

    public static vng a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        String strL0 = null;
        me0<PointF, PointF> me0VarB = null;
        sd0 sd0VarI = null;
        id0 id0VarE = null;
        boolean zW = false;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                me0VarB = qd0.b(jsonReader, x3bVar);
            } else if (iP0 == 2) {
                sd0VarI = oe0.i(jsonReader, x3bVar);
            } else if (iP0 == 3) {
                id0VarE = oe0.e(jsonReader, x3bVar);
            } else if (iP0 != 4) {
                jsonReader.r0();
            } else {
                zW = jsonReader.W();
            }
        }
        return new vng(strL0, me0VarB, sd0VarI, id0VarE, zW);
    }
}
