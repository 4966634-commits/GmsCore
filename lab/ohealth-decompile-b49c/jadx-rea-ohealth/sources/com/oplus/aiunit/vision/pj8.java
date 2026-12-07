package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.anim.model.content.GradientType;
import com.oplus.anim.model.content.ShapeStroke;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class pj8 {
    public static final JsonReader.a a = JsonReader.a.a("nm", "g", "o", "t", CmcdData.STREAMING_FORMAT_SS, "e", "w", "lc", "lj", "ml", "hd", "d");
    public static final JsonReader.a b = JsonReader.a.a(TtmlNode.TAG_P, "k");
    public static final JsonReader.a c = JsonReader.a.a("n", "v");

    public static com.oplus.anim.model.content.a a(JsonReader jsonReader, et6 et6Var) throws IOException {
        GradientType gradientType;
        ld0 ld0Var;
        ArrayList arrayList = new ArrayList();
        GradientType gradientType2 = null;
        String strL0 = null;
        jd0 jd0VarG = null;
        rd0 rd0VarI = null;
        rd0 rd0VarI2 = null;
        hd0 hd0VarE = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        hd0 hd0Var = null;
        float fY = 0.0f;
        boolean zW = false;
        ld0 ld0VarH = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    strL0 = jsonReader.l0();
                    break;
                case 1:
                    gradientType = gradientType2;
                    ld0Var = ld0VarH;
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
                    ld0VarH = ld0Var;
                    gradientType2 = gradientType;
                    break;
                case 2:
                    ld0VarH = ne0.h(jsonReader, et6Var);
                    break;
                case 3:
                    ld0 ld0Var2 = ld0VarH;
                    gradientType2 = jsonReader.f0() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    ld0VarH = ld0Var2;
                    break;
                case 4:
                    rd0VarI = ne0.i(jsonReader, et6Var);
                    break;
                case 5:
                    rd0VarI2 = ne0.i(jsonReader, et6Var);
                    break;
                case 6:
                    hd0VarE = ne0.e(jsonReader, et6Var);
                    break;
                case 7:
                    gradientType = gradientType2;
                    ld0Var = ld0VarH;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.f0() - 1];
                    ld0VarH = ld0Var;
                    gradientType2 = gradientType;
                    break;
                case 8:
                    gradientType = gradientType2;
                    ld0Var = ld0VarH;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.f0() - 1];
                    ld0VarH = ld0Var;
                    gradientType2 = gradientType;
                    break;
                case 9:
                    gradientType = gradientType2;
                    ld0Var = ld0VarH;
                    fY = (float) jsonReader.Y();
                    ld0VarH = ld0Var;
                    gradientType2 = gradientType;
                    break;
                case 10:
                    gradientType = gradientType2;
                    zW = jsonReader.W();
                    gradientType2 = gradientType;
                    break;
                case 11:
                    jsonReader.v();
                    while (jsonReader.T()) {
                        jsonReader.B();
                        String strL02 = null;
                        hd0 hd0VarE2 = null;
                        while (jsonReader.T()) {
                            int iP02 = jsonReader.p0(c);
                            if (iP02 != 0) {
                                GradientType gradientType3 = gradientType2;
                                if (iP02 != 1) {
                                    jsonReader.q0();
                                    jsonReader.r0();
                                } else {
                                    hd0VarE2 = ne0.e(jsonReader, et6Var);
                                }
                                gradientType2 = gradientType3;
                            } else {
                                strL02 = jsonReader.l0();
                            }
                        }
                        GradientType gradientType4 = gradientType2;
                        jsonReader.S();
                        if (strL02.equals("o")) {
                            hd0Var = hd0VarE2;
                        } else {
                            if (strL02.equals("d") || strL02.equals("g")) {
                                et6Var.u(true);
                                arrayList.add(hd0VarE2);
                            }
                            gradientType2 = gradientType4;
                        }
                        gradientType2 = gradientType4;
                    }
                    gradientType = gradientType2;
                    jsonReader.C();
                    if (arrayList.size() == 1) {
                        arrayList.add((hd0) arrayList.get(0));
                    }
                    gradientType2 = gradientType;
                    break;
                default:
                    jsonReader.q0();
                    jsonReader.r0();
                    break;
            }
        }
        GradientType gradientType5 = gradientType2;
        ld0 ld0Var3 = ld0VarH;
        if (ld0Var3 == null) {
            ld0Var3 = new ld0(Collections.singletonList(new gla(100)));
        }
        return new com.oplus.anim.model.content.a(strL0, gradientType5, jd0VarG, ld0Var3, rd0VarI, rd0VarI2, hd0VarE, lineCapType, lineJoinType, fY, arrayList, hd0Var, zW);
    }
}
