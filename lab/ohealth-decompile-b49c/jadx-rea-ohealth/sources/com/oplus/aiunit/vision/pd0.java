package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class pd0 {
    public static final JsonReader.a a = JsonReader.a.a("k", "x", "y");

    public static nd0 a(JsonReader jsonReader, et6 et6Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.n0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.v();
            while (jsonReader.T()) {
                arrayList.add(sae.a(jsonReader, et6Var));
            }
            jsonReader.C();
            mla.b(arrayList);
        } else {
            arrayList.add(new gla(zia.e(jsonReader, fao.e())));
        }
        return new nd0(arrayList);
    }

    public static le0<PointF, PointF> b(JsonReader jsonReader, et6 et6Var) throws IOException {
        jsonReader.B();
        nd0 nd0VarA = null;
        hd0 hd0VarE = null;
        boolean z = false;
        hd0 hd0VarE2 = null;
        while (jsonReader.n0() != JsonReader.Token.END_OBJECT) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                nd0VarA = a(jsonReader, et6Var);
            } else if (iP0 != 1) {
                if (iP0 != 2) {
                    jsonReader.q0();
                    jsonReader.r0();
                } else if (jsonReader.n0() == JsonReader.Token.STRING) {
                    jsonReader.r0();
                    z = true;
                } else {
                    hd0VarE = ne0.e(jsonReader, et6Var);
                }
            } else if (jsonReader.n0() == JsonReader.Token.STRING) {
                jsonReader.r0();
                z = true;
            } else {
                hd0VarE2 = ne0.e(jsonReader, et6Var);
            }
        }
        jsonReader.S();
        if (z) {
            et6Var.a("EffectiveAnimation doesn't support expressions.");
        }
        return nd0VarA != null ? nd0VarA : new xd0(hd0VarE2, hd0VarE);
    }
}
