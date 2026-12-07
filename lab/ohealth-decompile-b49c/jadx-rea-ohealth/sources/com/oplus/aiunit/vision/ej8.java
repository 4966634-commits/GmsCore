package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes9.dex */
public class ej8 {
    public static final JsonReader.a a = JsonReader.a.a("nm", "g", "o", "t", CmcdData.STREAMING_FORMAT_SS, "e", "r", "hd");
    public static final JsonReader.a b = JsonReader.a.a(TtmlNode.TAG_P, "k");

    public static aj8 a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        md0 md0Var = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strL0 = null;
        GradientType gradientType = null;
        kd0 kd0VarG = null;
        sd0 sd0VarI = null;
        sd0 sd0VarI2 = null;
        boolean zW = false;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    strL0 = jsonReader.l0();
                    break;
                case 1:
                    jsonReader.B();
                    int iF0 = -1;
                    while (jsonReader.T()) {
                        int iP0 = jsonReader.p0(b);
                        if (iP0 == 0) {
                            iF0 = jsonReader.f0();
                        } else if (iP0 != 1) {
                            jsonReader.q0();
                            jsonReader.r0();
                        } else {
                            kd0VarG = oe0.g(jsonReader, x3bVar, iF0);
                        }
                    }
                    jsonReader.S();
                    break;
                case 2:
                    md0Var = oe0.h(jsonReader, x3bVar);
                    break;
                case 3:
                    gradientType = jsonReader.f0() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    sd0VarI = oe0.i(jsonReader, x3bVar);
                    break;
                case 5:
                    sd0VarI2 = oe0.i(jsonReader, x3bVar);
                    break;
                case 6:
                    fillType = jsonReader.f0() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zW = jsonReader.W();
                    break;
                default:
                    jsonReader.q0();
                    jsonReader.r0();
                    break;
            }
        }
        if (md0Var == null) {
            md0Var = new md0(Collections.singletonList(new hla(100)));
        }
        return new aj8(strL0, gradientType, fillType, kd0VarG, md0Var, sd0VarI, sd0VarI2, null, null, zW);
    }
}
