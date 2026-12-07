package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class m9i {
    public static JsonReader.a a = JsonReader.a.a("nm", "ind", "ks", "hd");

    public static k9i a(JsonReader jsonReader, et6 et6Var) throws IOException {
        String strL0 = null;
        int iF0 = 0;
        boolean zW = false;
        vd0 vd0VarK = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                iF0 = jsonReader.f0();
            } else if (iP0 == 2) {
                vd0VarK = ne0.k(jsonReader, et6Var);
            } else if (iP0 != 3) {
                jsonReader.r0();
            } else {
                zW = jsonReader.W();
            }
        }
        return new k9i(strL0, iF0, vd0VarK, zW);
    }
}
