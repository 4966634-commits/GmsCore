package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class ey1 {
    public static final JsonReader.a a = JsonReader.a.a("ef");
    public static final JsonReader.a b = JsonReader.a.a("ty", "v");

    @Nullable
    public static cy1 a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        jsonReader.B();
        cy1 cy1Var = null;
        while (true) {
            boolean z = false;
            while (jsonReader.T()) {
                int iP0 = jsonReader.p0(b);
                if (iP0 != 0) {
                    if (iP0 != 1) {
                        jsonReader.q0();
                        jsonReader.r0();
                    } else if (z) {
                        cy1Var = new cy1(oe0.e(jsonReader, x3bVar));
                    } else {
                        jsonReader.r0();
                    }
                } else if (jsonReader.f0() == 0) {
                    z = true;
                }
            }
            jsonReader.S();
            return cy1Var;
        }
    }

    @Nullable
    public static cy1 b(JsonReader jsonReader, x3b x3bVar) throws IOException {
        cy1 cy1Var = null;
        while (jsonReader.T()) {
            if (jsonReader.p0(a) != 0) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                jsonReader.v();
                while (jsonReader.T()) {
                    cy1 cy1VarA = a(jsonReader, x3bVar);
                    if (cy1VarA != null) {
                        cy1Var = cy1VarA;
                    }
                }
                jsonReader.C();
            }
        }
        return cy1Var;
    }
}
