package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class x38 {
    public static final JsonReader.a a = JsonReader.a.a("ch", "size", "w", "style", "fFamily", "data");
    public static final JsonReader.a b = JsonReader.a.a("shapes");

    public static v38 a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.B();
        double dY = 0.0d;
        String strL0 = null;
        String strL02 = null;
        char cCharAt = 0;
        double dY2 = 0.0d;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                cCharAt = jsonReader.l0().charAt(0);
            } else if (iP0 == 1) {
                dY2 = jsonReader.Y();
            } else if (iP0 == 2) {
                dY = jsonReader.Y();
            } else if (iP0 == 3) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 4) {
                strL02 = jsonReader.l0();
            } else if (iP0 != 5) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                jsonReader.B();
                while (jsonReader.T()) {
                    if (jsonReader.p0(b) != 0) {
                        jsonReader.q0();
                        jsonReader.r0();
                    } else {
                        jsonReader.v();
                        while (jsonReader.T()) {
                            arrayList.add((a9i) t64.a(jsonReader, x3bVar));
                        }
                        jsonReader.C();
                    }
                }
                jsonReader.S();
            }
        }
        jsonReader.S();
        return new v38(arrayList, cCharAt, dY2, dY, strL0, strL02);
    }
}
