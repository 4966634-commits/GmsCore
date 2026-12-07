package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class n9i {
    public static JsonReader.a a = JsonReader.a.a("nm", "ind", "ks", "hd");

    public static l9i a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        String strL0 = null;
        int iF0 = 0;
        boolean zW = false;
        wd0 wd0VarK = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                iF0 = jsonReader.f0();
            } else if (iP0 == 2) {
                wd0VarK = oe0.k(jsonReader, x3bVar);
            } else if (iP0 != 3) {
                jsonReader.r0();
            } else {
                zW = jsonReader.W();
            }
        }
        return new l9i(strL0, iF0, wd0VarK, zW);
    }
}
