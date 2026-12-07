package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class qd0 {
    public static final JsonReader.a a = JsonReader.a.a("k", "x", "y");

    public static od0 a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.n0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.v();
            while (jsonReader.T()) {
                arrayList.add(tae.a(jsonReader, x3bVar));
            }
            jsonReader.C();
            nla.b(arrayList);
        } else {
            arrayList.add(new hla(xia.e(jsonReader, t9o.e())));
        }
        return new od0(arrayList);
    }

    public static me0<PointF, PointF> b(JsonReader jsonReader, x3b x3bVar) throws IOException {
        jsonReader.B();
        od0 od0VarA = null;
        id0 id0VarE = null;
        boolean z = false;
        id0 id0VarE2 = null;
        while (jsonReader.n0() != JsonReader.Token.END_OBJECT) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                od0VarA = a(jsonReader, x3bVar);
            } else if (iP0 != 1) {
                if (iP0 != 2) {
                    jsonReader.q0();
                    jsonReader.r0();
                } else if (jsonReader.n0() == JsonReader.Token.STRING) {
                    jsonReader.r0();
                    z = true;
                } else {
                    id0VarE = oe0.e(jsonReader, x3bVar);
                }
            } else if (jsonReader.n0() == JsonReader.Token.STRING) {
                jsonReader.r0();
                z = true;
            } else {
                id0VarE2 = oe0.e(jsonReader, x3bVar);
            }
        }
        jsonReader.S();
        if (z) {
            x3bVar.a("Lottie doesn't support expressions.");
        }
        return od0VarA != null ? od0VarA : new yd0(id0VarE2, id0VarE);
    }
}
