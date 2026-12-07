package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class w38 {
    public static final JsonReader.a a = JsonReader.a.a("ch", "size", "w", "style", "fFamily", "data");
    public static final JsonReader.a b = JsonReader.a.a("shapes");

    public static u38 a(JsonReader jsonReader, et6 et6Var) throws IOException {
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
                            arrayList.add((z8i) s64.a(jsonReader, et6Var));
                        }
                        jsonReader.C();
                    }
                }
                jsonReader.S();
            }
        }
        jsonReader.S();
        return new u38(arrayList, cCharAt, dY2, dY, strL0, strL02);
    }
}
