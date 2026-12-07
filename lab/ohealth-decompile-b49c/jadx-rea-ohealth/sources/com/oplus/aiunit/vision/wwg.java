package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class wwg {
    public static final JsonReader.a a = JsonReader.a.a("nm", "c", "o", "tr", "hd");

    public static swg a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        String strL0 = null;
        id0 id0VarF = null;
        id0 id0VarF2 = null;
        ie0 ie0VarG = null;
        boolean zW = false;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                id0VarF = oe0.f(jsonReader, x3bVar, false);
            } else if (iP0 == 2) {
                id0VarF2 = oe0.f(jsonReader, x3bVar, false);
            } else if (iP0 == 3) {
                ie0VarG = ke0.g(jsonReader, x3bVar);
            } else if (iP0 != 4) {
                jsonReader.r0();
            } else {
                zW = jsonReader.W();
            }
        }
        return new swg(strL0, id0VarF, id0VarF2, ie0VarG, zW);
    }
}
