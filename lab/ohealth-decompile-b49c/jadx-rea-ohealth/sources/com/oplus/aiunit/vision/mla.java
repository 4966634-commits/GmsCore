package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class mla {
    public static JsonReader.a a = JsonReader.a.a("k");

    public static <T> List<gla<T>> a(JsonReader jsonReader, et6 et6Var, float f, cbo<T> cboVar, boolean z) throws IOException {
        JsonReader jsonReader2;
        et6 et6Var2;
        float f2;
        cbo<T> cboVar2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.n0() == JsonReader.Token.STRING) {
            et6Var.a("Effective doesn't support expressions.");
            return arrayList;
        }
        jsonReader.B();
        while (jsonReader.T()) {
            if (jsonReader.p0(a) != 0) {
                jsonReader.r0();
            } else if (jsonReader.n0() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.v();
                if (jsonReader.n0() == JsonReader.Token.NUMBER) {
                    JsonReader jsonReader3 = jsonReader;
                    et6 et6Var3 = et6Var;
                    float f3 = f;
                    cbo<T> cboVar3 = cboVar;
                    boolean z3 = z;
                    gla glaVarC = kla.c(jsonReader3, et6Var3, f3, cboVar3, false, z3);
                    jsonReader2 = jsonReader3;
                    et6Var2 = et6Var3;
                    f2 = f3;
                    cboVar2 = cboVar3;
                    z2 = z3;
                    arrayList.add(glaVarC);
                } else {
                    jsonReader2 = jsonReader;
                    et6Var2 = et6Var;
                    f2 = f;
                    cboVar2 = cboVar;
                    z2 = z;
                    while (jsonReader2.T()) {
                        arrayList.add(kla.c(jsonReader2, et6Var2, f2, cboVar2, true, z2));
                    }
                }
                jsonReader2.C();
                jsonReader = jsonReader2;
                et6Var = et6Var2;
                f = f2;
                cboVar = cboVar2;
                z = z2;
            } else {
                JsonReader jsonReader4 = jsonReader;
                arrayList.add(kla.c(jsonReader4, et6Var, f, cboVar, false, z));
                jsonReader = jsonReader4;
            }
        }
        jsonReader.S();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends gla<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            gla<T> glaVar = list.get(i2);
            i2++;
            gla<T> glaVar2 = list.get(i2);
            glaVar.h = Float.valueOf(glaVar2.g);
            if (glaVar.c == null && (t = glaVar2.b) != null) {
                glaVar.c = t;
                if (glaVar instanceof oae) {
                    ((oae) glaVar).j();
                }
            }
        }
        gla<T> glaVar3 = list.get(i);
        if ((glaVar3.b == null || glaVar3.c == null) && list.size() > 1) {
            list.remove(glaVar3);
        }
    }
}
