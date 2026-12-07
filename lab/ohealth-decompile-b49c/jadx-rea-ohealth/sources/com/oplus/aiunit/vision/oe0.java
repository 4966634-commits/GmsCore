package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.List;

/* loaded from: classes9.dex */
public class oe0 {
    public static <T> List<hla<T>> a(JsonReader jsonReader, float f, x3b x3bVar, dbo<T> dboVar) throws IOException {
        return nla.a(jsonReader, x3bVar, f, dboVar, false);
    }

    public static <T> List<hla<T>> b(JsonReader jsonReader, x3b x3bVar, dbo<T> dboVar) throws IOException {
        return nla.a(jsonReader, x3bVar, 1.0f, dboVar, false);
    }

    public static gd0 c(JsonReader jsonReader, x3b x3bVar) throws IOException {
        return new gd0(b(jsonReader, x3bVar, ag3.a));
    }

    public static ae0 d(JsonReader jsonReader, x3b x3bVar) throws IOException {
        return new ae0(a(jsonReader, t9o.e(), x3bVar, ah6.a));
    }

    public static id0 e(JsonReader jsonReader, x3b x3bVar) throws IOException {
        return f(jsonReader, x3bVar, true);
    }

    public static id0 f(JsonReader jsonReader, x3b x3bVar, boolean z) throws IOException {
        return new id0(a(jsonReader, z ? t9o.e() : 1.0f, x3bVar, uy7.a));
    }

    public static kd0 g(JsonReader jsonReader, x3b x3bVar, int i) throws IOException {
        return new kd0(b(jsonReader, x3bVar, new yi8(i)));
    }

    public static md0 h(JsonReader jsonReader, x3b x3bVar) throws IOException {
        return new md0(b(jsonReader, x3bVar, oda.a));
    }

    public static sd0 i(JsonReader jsonReader, x3b x3bVar) throws IOException {
        return new sd0(nla.a(jsonReader, x3bVar, t9o.e(), oqe.a, true));
    }

    public static ud0 j(JsonReader jsonReader, x3b x3bVar) throws IOException {
        return new ud0(b(jsonReader, x3bVar, rph.a));
    }

    public static wd0 k(JsonReader jsonReader, x3b x3bVar) throws IOException {
        return new wd0(a(jsonReader, t9o.e(), x3bVar, u8i.a));
    }
}
