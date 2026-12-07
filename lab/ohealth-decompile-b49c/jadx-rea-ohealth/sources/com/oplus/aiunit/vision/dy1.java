package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class dy1 {
    public static final JsonReader.a a = JsonReader.a.a("ef");
    public static final JsonReader.a b = JsonReader.a.a("ty", "v");

    @Nullable
    public static by1 a(JsonReader jsonReader, et6 et6Var) throws IOException {
        jsonReader.B();
        by1 by1Var = null;
        while (true) {
            boolean z = false;
            while (jsonReader.T()) {
                int iP0 = jsonReader.p0(b);
                if (iP0 != 0) {
                    if (iP0 != 1) {
                        jsonReader.q0();
                        jsonReader.r0();
                    } else if (z) {
                        by1Var = new by1(ne0.e(jsonReader, et6Var));
                    } else {
                        jsonReader.r0();
                    }
                } else if (jsonReader.f0() == 0) {
                    z = true;
                }
            }
            jsonReader.S();
            return by1Var;
        }
    }

    @Nullable
    public static by1 b(JsonReader jsonReader, et6 et6Var) throws IOException {
        by1 by1Var = null;
        while (jsonReader.T()) {
            if (jsonReader.p0(a) != 0) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                jsonReader.v();
                while (jsonReader.T()) {
                    by1 by1VarA = a(jsonReader, et6Var);
                    if (by1VarA != null) {
                        by1Var = by1VarA;
                    }
                }
                jsonReader.C();
            }
        }
        return by1Var;
    }
}
