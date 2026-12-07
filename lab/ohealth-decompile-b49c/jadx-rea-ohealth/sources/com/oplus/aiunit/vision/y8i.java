package com.oplus.aiunit.vision;

import android.graphics.Path;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes9.dex */
public class y8i {
    public static final JsonReader.a a = JsonReader.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    public static w8i a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        md0 md0Var = null;
        String strL0 = null;
        gd0 gd0VarC = null;
        boolean zW = false;
        boolean zW2 = false;
        int iF0 = 1;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                gd0VarC = oe0.c(jsonReader, x3bVar);
            } else if (iP0 == 2) {
                md0Var = oe0.h(jsonReader, x3bVar);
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
        if (md0Var == null) {
            md0Var = new md0(Collections.singletonList(new hla(100)));
        }
        return new w8i(strL0, zW, iF0 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, gd0VarC, md0Var, zW2);
    }
}
