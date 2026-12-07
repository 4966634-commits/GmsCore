package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class nla {
    public static JsonReader.a a = JsonReader.a.a("k");

    public static <T> List<hla<T>> a(JsonReader jsonReader, x3b x3bVar, float f, dbo<T> dboVar, boolean z) throws IOException {
        JsonReader jsonReader2;
        x3b x3bVar2;
        float f2;
        dbo<T> dboVar2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.n0() == JsonReader.Token.STRING) {
            x3bVar.a("Lottie doesn't support expressions.");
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
                    x3b x3bVar3 = x3bVar;
                    float f3 = f;
                    dbo<T> dboVar3 = dboVar;
                    boolean z3 = z;
                    hla hlaVarC = lla.c(jsonReader3, x3bVar3, f3, dboVar3, false, z3);
                    jsonReader2 = jsonReader3;
                    x3bVar2 = x3bVar3;
                    f2 = f3;
                    dboVar2 = dboVar3;
                    z2 = z3;
                    arrayList.add(hlaVarC);
                } else {
                    jsonReader2 = jsonReader;
                    x3bVar2 = x3bVar;
                    f2 = f;
                    dboVar2 = dboVar;
                    z2 = z;
                    while (jsonReader2.T()) {
                        arrayList.add(lla.c(jsonReader2, x3bVar2, f2, dboVar2, true, z2));
                    }
                }
                jsonReader2.C();
                jsonReader = jsonReader2;
                x3bVar = x3bVar2;
                f = f2;
                dboVar = dboVar2;
                z = z2;
            } else {
                JsonReader jsonReader4 = jsonReader;
                arrayList.add(lla.c(jsonReader4, x3bVar, f, dboVar, false, z));
                jsonReader = jsonReader4;
            }
        }
        jsonReader.S();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends hla<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            hla<T> hlaVar = list.get(i2);
            i2++;
            hla<T> hlaVar2 = list.get(i2);
            hlaVar.h = Float.valueOf(hlaVar2.g);
            if (hlaVar.c == null && (t = hlaVar2.b) != null) {
                hlaVar.c = t;
                if (hlaVar instanceof pae) {
                    ((pae) hlaVar).j();
                }
            }
        }
        hla<T> hlaVar3 = list.get(i);
        if ((hlaVar3.b == null || hlaVar3.c == null) && list.size() > 1) {
            list.remove(hlaVar3);
        }
    }
}
