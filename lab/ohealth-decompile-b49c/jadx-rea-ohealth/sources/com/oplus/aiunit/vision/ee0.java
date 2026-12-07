package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes9.dex */
public class ee0 {
    public static final JsonReader.a a = JsonReader.a.a(CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY);
    public static final JsonReader.a b = JsonReader.a.a(CmcdData.STREAMING_FORMAT_SS, "e", "o", "r");
    public static final JsonReader.a c = JsonReader.a.a("fc", "sc", "sw", "t", "o");

    public static ce0 a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        jsonReader.B();
        ge0 ge0VarC = null;
        fe0 fe0VarB = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                fe0VarB = b(jsonReader, x3bVar);
            } else if (iP0 != 1) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                ge0VarC = c(jsonReader, x3bVar);
            }
        }
        jsonReader.S();
        return new ce0(ge0VarC, fe0VarB);
    }

    public static fe0 b(JsonReader jsonReader, x3b x3bVar) throws IOException {
        jsonReader.B();
        md0 md0Var = null;
        md0 md0VarH = null;
        md0 md0VarH2 = null;
        TextRangeUnits textRangeUnits = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(b);
            if (iP0 == 0) {
                md0Var = oe0.h(jsonReader, x3bVar);
            } else if (iP0 == 1) {
                md0VarH = oe0.h(jsonReader, x3bVar);
            } else if (iP0 == 2) {
                md0VarH2 = oe0.h(jsonReader, x3bVar);
            } else if (iP0 != 3) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                int iF0 = jsonReader.f0();
                if (iF0 == 1 || iF0 == 2) {
                    textRangeUnits = iF0 == 1 ? TextRangeUnits.PERCENT : TextRangeUnits.INDEX;
                } else {
                    x3bVar.a("Unsupported text range units: " + iF0);
                    textRangeUnits = TextRangeUnits.INDEX;
                }
            }
        }
        jsonReader.S();
        if (md0Var == null && md0VarH != null) {
            md0Var = new md0(Collections.singletonList(new hla(0)));
        }
        return new fe0(md0Var, md0VarH, md0VarH2, textRangeUnits);
    }

    public static ge0 c(JsonReader jsonReader, x3b x3bVar) throws IOException {
        jsonReader.B();
        gd0 gd0VarC = null;
        gd0 gd0VarC2 = null;
        id0 id0VarE = null;
        id0 id0VarE2 = null;
        md0 md0VarH = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(c);
            if (iP0 == 0) {
                gd0VarC = oe0.c(jsonReader, x3bVar);
            } else if (iP0 == 1) {
                gd0VarC2 = oe0.c(jsonReader, x3bVar);
            } else if (iP0 == 2) {
                id0VarE = oe0.e(jsonReader, x3bVar);
            } else if (iP0 == 3) {
                id0VarE2 = oe0.e(jsonReader, x3bVar);
            } else if (iP0 != 4) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                md0VarH = oe0.h(jsonReader, x3bVar);
            }
        }
        jsonReader.S();
        return new ge0(gd0VarC, gd0VarC2, id0VarE, id0VarE2, md0VarH);
    }
}
