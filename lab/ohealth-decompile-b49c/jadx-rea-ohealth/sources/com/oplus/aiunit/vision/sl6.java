package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class sl6 {
    public static final JsonReader.a f = JsonReader.a.a("ef");
    public static final JsonReader.a g = JsonReader.a.a("nm", "v");
    public fd0 a;
    public hd0 b;
    public hd0 c;
    public hd0 d;
    public hd0 e;

    public final void a(JsonReader jsonReader, et6 et6Var) throws IOException {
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
                        this.d = ne0.e(jsonReader, et6Var);
                        break;
                    case "Opacity":
                        this.b = ne0.f(jsonReader, et6Var, false);
                        break;
                    case "Direction":
                        this.c = ne0.f(jsonReader, et6Var, false);
                        break;
                    case "Shadow Color":
                        this.a = ne0.c(jsonReader, et6Var);
                        break;
                    case "Softness":
                        this.e = ne0.e(jsonReader, et6Var);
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
    public ql6 b(JsonReader jsonReader, et6 et6Var) throws IOException {
        hd0 hd0Var;
        hd0 hd0Var2;
        hd0 hd0Var3;
        hd0 hd0Var4;
        while (jsonReader.T()) {
            if (jsonReader.p0(f) != 0) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                jsonReader.v();
                while (jsonReader.T()) {
                    a(jsonReader, et6Var);
                }
                jsonReader.C();
            }
        }
        fd0 fd0Var = this.a;
        if (fd0Var == null || (hd0Var = this.b) == null || (hd0Var2 = this.c) == null || (hd0Var3 = this.d) == null || (hd0Var4 = this.e) == null) {
            return null;
        }
        return new ql6(fd0Var, hd0Var, hd0Var2, hd0Var3, hd0Var4);
    }
}
