package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.anim.model.content.GradientType;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes7.dex */
public class dj8 {
    public static final JsonReader.a a = JsonReader.a.a("nm", "g", "o", "t", CmcdData.STREAMING_FORMAT_SS, "e", "r", "hd");
    public static final JsonReader.a b = JsonReader.a.a(TtmlNode.TAG_P, "k");

    public static zi8 a(JsonReader jsonReader, et6 et6Var) throws IOException {
        ld0 ld0Var = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strL0 = null;
        GradientType gradientType = null;
        jd0 jd0VarG = null;
        rd0 rd0VarI = null;
        rd0 rd0VarI2 = null;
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
                            jd0VarG = ne0.g(jsonReader, et6Var, iF0);
                        }
                    }
                    jsonReader.S();
                    break;
                case 2:
                    ld0Var = ne0.h(jsonReader, et6Var);
                    break;
                case 3:
                    gradientType = jsonReader.f0() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    rd0VarI = ne0.i(jsonReader, et6Var);
                    break;
                case 5:
                    rd0VarI2 = ne0.i(jsonReader, et6Var);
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
        if (ld0Var == null) {
            ld0Var = new ld0(Collections.singletonList(new gla(100)));
        }
        return new zi8(strL0, gradientType, fillType, jd0VarG, ld0Var, rd0VarI, rd0VarI2, null, null, zW);
    }
}
