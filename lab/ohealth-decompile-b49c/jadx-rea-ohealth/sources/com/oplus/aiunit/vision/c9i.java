package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class c9i {
    public static final JsonReader.a a = JsonReader.a.a("nm", "hd", "it");

    public static a9i a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strL0 = null;
        boolean zW = false;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                zW = jsonReader.W();
            } else if (iP0 != 2) {
                jsonReader.r0();
            } else {
                jsonReader.v();
                while (jsonReader.T()) {
                    r64 r64VarA = t64.a(jsonReader, x3bVar);
                    if (r64VarA != null) {
                        arrayList.add(r64VarA);
                    }
                }
                jsonReader.C();
            }
        }
        return new a9i(strL0, arrayList, zW);
    }
}
