package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class a73 {
    public static final JsonReader.a a = JsonReader.a.a("nm", TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_SS, "hd", "d");

    public static y63 a(JsonReader jsonReader, et6 et6Var, int i) throws IOException {
        boolean z = i == 3;
        boolean zW = false;
        String strL0 = null;
        le0<PointF, PointF> le0VarB = null;
        rd0 rd0VarI = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                le0VarB = pd0.b(jsonReader, et6Var);
            } else if (iP0 == 2) {
                rd0VarI = ne0.i(jsonReader, et6Var);
            } else if (iP0 == 3) {
                zW = jsonReader.W();
            } else if (iP0 != 4) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                z = jsonReader.f0() == 3;
            }
        }
        return new y63(strL0, le0VarB, rd0VarI, z, zW);
    }
}
