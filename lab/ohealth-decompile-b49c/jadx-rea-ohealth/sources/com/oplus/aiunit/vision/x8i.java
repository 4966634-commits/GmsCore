package com.oplus.aiunit.vision;

import android.graphics.Path;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes7.dex */
public class x8i {
    public static final JsonReader.a a = JsonReader.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    public static v8i a(JsonReader jsonReader, et6 et6Var) throws IOException {
        ld0 ld0Var = null;
        String strL0 = null;
        fd0 fd0VarC = null;
        boolean zW = false;
        boolean zW2 = false;
        int iF0 = 1;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                fd0VarC = ne0.c(jsonReader, et6Var);
            } else if (iP0 == 2) {
                ld0Var = ne0.h(jsonReader, et6Var);
            } else if (iP0 == 3) {
                zW = jsonReader.W();
            } else if (iP0 == 4) {
                iF0 = jsonReader.f0();
            } else if (iP0 != 5) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                zW2 = jsonReader.W();
            }
        }
        if (ld0Var == null) {
            ld0Var = new ld0(Collections.singletonList(new gla(100)));
        }
        return new v8i(strL0, zW, iF0 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, fd0VarC, ld0Var, zW2);
    }
}
