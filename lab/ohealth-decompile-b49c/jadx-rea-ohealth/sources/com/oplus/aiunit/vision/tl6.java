package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class tl6 {
    public static final JsonReader.a f = JsonReader.a.a("ef");
    public static final JsonReader.a g = JsonReader.a.a("nm", "v");
    public gd0 a;
    public id0 b;
    public id0 c;
    public id0 d;
    public id0 e;

    public final void a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        jsonReader.B();
        String strL0 = "";
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(g);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                strL0.getClass();
                switch (strL0) {
                    case "Distance":
                        this.d = oe0.e(jsonReader, x3bVar);
                        break;
                    case "Opacity":
                        this.b = oe0.f(jsonReader, x3bVar, false);
                        break;
                    case "Direction":
                        this.c = oe0.f(jsonReader, x3bVar, false);
                        break;
                    case "Shadow Color":
                        this.a = oe0.c(jsonReader, x3bVar);
                        break;
                    case "Softness":
                        this.e = oe0.e(jsonReader, x3bVar);
                        break;
                    default:
                        jsonReader.r0();
                        break;
                }
            } else {
                jsonReader.q0();
                jsonReader.r0();
            }
        }
        jsonReader.S();
    }

    @Nullable
    public rl6 b(JsonReader jsonReader, x3b x3bVar) throws IOException {
        id0 id0Var;
        id0 id0Var2;
        id0 id0Var3;
        id0 id0Var4;
        while (jsonReader.T()) {
            if (jsonReader.p0(f) != 0) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                jsonReader.v();
                while (jsonReader.T()) {
                    a(jsonReader, x3bVar);
                }
                jsonReader.C();
            }
        }
        gd0 gd0Var = this.a;
        if (gd0Var == null || (id0Var = this.b) == null || (id0Var2 = this.c) == null || (id0Var3 = this.d) == null || (id0Var4 = this.e) == null) {
            return null;
        }
        return new rl6(gd0Var, id0Var, id0Var2, id0Var3, id0Var4);
    }
}
