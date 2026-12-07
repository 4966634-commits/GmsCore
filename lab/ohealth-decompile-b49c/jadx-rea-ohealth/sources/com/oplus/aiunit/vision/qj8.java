package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class qj8 {
    public static final JsonReader.a a = JsonReader.a.a("nm", "g", "o", "t", CmcdData.STREAMING_FORMAT_SS, "e", "w", "lc", "lj", "ml", "hd", "d");
    public static final JsonReader.a b = JsonReader.a.a(TtmlNode.TAG_P, "k");
    public static final JsonReader.a c = JsonReader.a.a("n", "v");

    public static com.airbnb.lottie.model.content.a a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        GradientType gradientType;
        md0 md0Var;
        ArrayList arrayList = new ArrayList();
        GradientType gradientType2 = null;
        String strL0 = null;
        kd0 kd0VarG = null;
        sd0 sd0VarI = null;
        sd0 sd0VarI2 = null;
        id0 id0VarE = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        id0 id0Var = null;
        float fY = 0.0f;
        boolean zW = false;
        md0 md0VarH = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    strL0 = jsonReader.l0();
                    break;
                case 1:
                    gradientType = gradientType2;
                    md0Var = md0VarH;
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
                    md0VarH = md0Var;
                    gradientType2 = gradientType;
                    break;
                case 2:
                    md0VarH = oe0.h(jsonReader, x3bVar);
                    break;
                case 3:
                    md0 md0Var2 = md0VarH;
                    gradientType2 = jsonReader.f0() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    md0VarH = md0Var2;
                    break;
                case 4:
                    sd0VarI = oe0.i(jsonReader, x3bVar);
                    break;
                case 5:
                    sd0VarI2 = oe0.i(jsonReader, x3bVar);
                    break;
                case 6:
                    id0VarE = oe0.e(jsonReader, x3bVar);
                    break;
                case 7:
                    gradientType = gradientType2;
                    md0Var = md0VarH;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.f0() - 1];
                    md0VarH = md0Var;
                    gradientType2 = gradientType;
                    break;
                case 8:
                    gradientType = gradientType2;
                    md0Var = md0VarH;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.f0() - 1];
                    md0VarH = md0Var;
                    gradientType2 = gradientType;
                    break;
                case 9:
                    gradientType = gradientType2;
                    md0Var = md0VarH;
                    fY = (float) jsonReader.Y();
                    md0VarH = md0Var;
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
                        id0 id0VarE2 = null;
                        while (jsonReader.T()) {
                            int iP02 = jsonReader.p0(c);
                            if (iP02 != 0) {
                                GradientType gradientType3 = gradientType2;
                                if (iP02 != 1) {
                                    jsonReader.q0();
                                    jsonReader.r0();
                                } else {
                                    id0VarE2 = oe0.e(jsonReader, x3bVar);
                                }
                                gradientType2 = gradientType3;
                            } else {
                                strL02 = jsonReader.l0();
                            }
                        }
                        GradientType gradientType4 = gradientType2;
                        jsonReader.S();
                        if (strL02.equals("o")) {
                            id0Var = id0VarE2;
                        } else {
                            if (strL02.equals("d") || strL02.equals("g")) {
                                x3bVar.v(true);
                                arrayList.add(id0VarE2);
                            }
                            gradientType2 = gradientType4;
                        }
                        gradientType2 = gradientType4;
                    }
                    gradientType = gradientType2;
                    jsonReader.C();
                    if (arrayList.size() == 1) {
                        arrayList.add((id0) arrayList.get(0));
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
        md0 md0Var3 = md0VarH;
        if (md0Var3 == null) {
            md0Var3 = new md0(Collections.singletonList(new hla(100)));
        }
        return new com.airbnb.lottie.model.content.a(strL0, gradientType5, kd0VarG, md0Var3, sd0VarI, sd0VarI2, id0VarE, lineCapType, lineJoinType, fY, arrayList, id0Var, zW);
    }
}
