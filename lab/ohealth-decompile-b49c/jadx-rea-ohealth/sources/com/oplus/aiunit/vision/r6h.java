package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class r6h {
    public static final JsonReader.a a = JsonReader.a.a("nm", "r", "hd");

    @Nullable
    public static n6h a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        boolean zW = false;
        String strL0 = null;
        id0 id0VarF = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                id0VarF = oe0.f(jsonReader, x3bVar, true);
            } else if (iP0 != 2) {
                jsonReader.r0();
            } else {
                zW = jsonReader.W();
            }
        }
        if (zW) {
            return null;
        }
        return new n6h(strL0, id0VarF);
    }
}
