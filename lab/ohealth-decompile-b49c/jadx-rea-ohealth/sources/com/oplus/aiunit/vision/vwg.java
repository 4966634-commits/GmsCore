package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class vwg {
    public static final JsonReader.a a = JsonReader.a.a("nm", "c", "o", "tr", "hd");

    public static rwg a(JsonReader jsonReader, et6 et6Var) throws IOException {
        String strL0 = null;
        hd0 hd0VarF = null;
        hd0 hd0VarF2 = null;
        he0 he0VarG = null;
        boolean zW = false;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                hd0VarF = ne0.f(jsonReader, et6Var, false);
            } else if (iP0 == 2) {
                hd0VarF2 = ne0.f(jsonReader, et6Var, false);
            } else if (iP0 == 3) {
                he0VarG = je0.g(jsonReader, et6Var);
            } else if (iP0 != 4) {
                jsonReader.r0();
            } else {
                zW = jsonReader.W();
            }
        }
        return new rwg(strL0, hd0VarF, hd0VarF2, he0VarG, zW);
    }
}
