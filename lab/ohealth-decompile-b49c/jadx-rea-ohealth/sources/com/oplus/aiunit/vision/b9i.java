package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class b9i {
    public static final JsonReader.a a = JsonReader.a.a("nm", "hd", "it");

    public static z8i a(JsonReader jsonReader, et6 et6Var) throws IOException {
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
                    q64 q64VarA = s64.a(jsonReader, et6Var);
                    if (q64VarA != null) {
                        arrayList.add(q64VarA);
                    }
                }
                jsonReader.C();
            }
        }
        return new z8i(strL0, arrayList, zW);
    }
}
