package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.List;

/* loaded from: classes7.dex */
public class ne0 {
    public static <T> List<gla<T>> a(JsonReader jsonReader, float f, et6 et6Var, cbo<T> cboVar) throws IOException {
        return mla.a(jsonReader, et6Var, f, cboVar, false);
    }

    public static <T> List<gla<T>> b(JsonReader jsonReader, et6 et6Var, cbo<T> cboVar) throws IOException {
        return mla.a(jsonReader, et6Var, 1.0f, cboVar, false);
    }

    public static fd0 c(JsonReader jsonReader, et6 et6Var) throws IOException {
        return new fd0(b(jsonReader, et6Var, zf3.a));
    }

    public static zd0 d(JsonReader jsonReader, et6 et6Var) throws IOException {
        return new zd0(a(jsonReader, fao.e(), et6Var, zg6.a));
    }

    public static hd0 e(JsonReader jsonReader, et6 et6Var) throws IOException {
        return f(jsonReader, et6Var, true);
    }

    public static hd0 f(JsonReader jsonReader, et6 et6Var, boolean z) throws IOException {
        return new hd0(a(jsonReader, z ? fao.e() : 1.0f, et6Var, ty7.a));
    }

    public static jd0 g(JsonReader jsonReader, et6 et6Var, int i) throws IOException {
        return new jd0(b(jsonReader, et6Var, new xi8(i)));
    }

    public static ld0 h(JsonReader jsonReader, et6 et6Var) throws IOException {
        return new ld0(b(jsonReader, et6Var, nda.a));
    }

    public static rd0 i(JsonReader jsonReader, et6 et6Var) throws IOException {
        return new rd0(mla.a(jsonReader, et6Var, fao.e(), nqe.a, true));
    }

    public static td0 j(JsonReader jsonReader, et6 et6Var) throws IOException {
        return new td0(b(jsonReader, et6Var, qph.a));
    }

    public static vd0 k(JsonReader jsonReader, et6 et6Var) throws IOException {
        return new vd0(a(jsonReader, fao.e(), et6Var, t8i.a));
    }
}
