package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class q6h {
    public static final JsonReader.a a = JsonReader.a.a("nm", "r", "hd");

    @Nullable
    public static m6h a(JsonReader jsonReader, et6 et6Var) throws IOException {
        boolean zW = false;
        String strL0 = null;
        hd0 hd0VarF = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                hd0VarF = ne0.f(jsonReader, et6Var, true);
            } else if (iP0 != 2) {
                jsonReader.r0();
            } else {
                zW = jsonReader.W();
            }
        }
        if (zW) {
            return null;
        }
        return new m6h(strL0, hd0VarF);
    }
}
