package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class a48 {
    public static final JsonReader.a a = JsonReader.a.a("fFamily", "fName", "fStyle", "ascent");

    public static p38 a(JsonReader jsonReader) throws IOException {
        jsonReader.B();
        String strL0 = null;
        String strL02 = null;
        float fY = 0.0f;
        String strL03 = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                strL03 = jsonReader.l0();
            } else if (iP0 == 2) {
                strL02 = jsonReader.l0();
            } else if (iP0 != 3) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                fY = (float) jsonReader.Y();
            }
        }
        jsonReader.S();
        return new p38(strL0, strL03, strL02, fY);
    }
}
