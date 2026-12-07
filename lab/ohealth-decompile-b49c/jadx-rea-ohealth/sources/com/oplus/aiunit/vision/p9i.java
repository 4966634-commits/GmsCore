package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class p9i {
    public static final JsonReader.a a = JsonReader.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");
    public static final JsonReader.a b = JsonReader.a.a("n", "v");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ShapeStroke a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        id0 id0VarE;
        ArrayList arrayList = new ArrayList();
        float fY = 0.0f;
        boolean zW = false;
        md0 md0Var = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        String strL0 = null;
        id0 id0Var = null;
        gd0 gd0VarC = null;
        id0 id0VarE2 = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    strL0 = jsonReader.l0();
                    break;
                case 1:
                    gd0VarC = oe0.c(jsonReader, x3bVar);
                    break;
                case 2:
                    id0VarE2 = oe0.e(jsonReader, x3bVar);
                    break;
                case 3:
                    md0Var = oe0.h(jsonReader, x3bVar);
                    break;
                case 4:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.f0() - 1];
                    break;
                case 5:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.f0() - 1];
                    break;
                case 6:
                    fY = (float) jsonReader.Y();
                    break;
                case 7:
                    zW = jsonReader.W();
                    break;
                case 8:
                    jsonReader.v();
                    while (jsonReader.T()) {
                        jsonReader.B();
                        String strL02 = null;
                        id0VarE = null;
                        while (jsonReader.T()) {
                            int iP0 = jsonReader.p0(b);
                            if (iP0 == 0) {
                                strL02 = jsonReader.l0();
                            } else if (iP0 != 1) {
                                jsonReader.q0();
                                jsonReader.r0();
                            } else {
                                id0VarE = oe0.e(jsonReader, x3bVar);
                            }
                        }
                        jsonReader.S();
                        strL02.getClass();
                        switch (strL02) {
                            case "d":
                            case "g":
                                x3bVar.v(true);
                                arrayList.add(id0VarE);
                                break;
                            case "o":
                                id0Var = id0VarE;
                                break;
                        }
                    }
                    jsonReader.C();
                    if (arrayList.size() != 1) {
                        break;
                    } else {
                        arrayList.add((id0) arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    jsonReader.r0();
                    break;
            }
        }
        if (md0Var == null) {
            md0Var = new md0(Collections.singletonList(new hla(100)));
        }
        if (lineCapType == null) {
            lineCapType = ShapeStroke.LineCapType.BUTT;
        }
        if (lineJoinType == null) {
            lineJoinType = ShapeStroke.LineJoinType.MITER;
        }
        id0 id0Var2 = id0Var;
        ShapeStroke.LineCapType lineCapType2 = lineCapType;
        return new ShapeStroke(strL0, id0Var2, arrayList, gd0VarC, md0Var, id0VarE2, lineCapType2, lineJoinType, fY, zW);
    }
}
