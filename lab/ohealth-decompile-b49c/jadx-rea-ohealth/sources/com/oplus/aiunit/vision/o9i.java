package com.oplus.aiunit.vision;

import com.oplus.anim.model.content.ShapeStroke;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class o9i {
    public static final JsonReader.a a = JsonReader.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");
    public static final JsonReader.a b = JsonReader.a.a("n", "v");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ShapeStroke a(JsonReader jsonReader, et6 et6Var) throws IOException {
        hd0 hd0VarE;
        ArrayList arrayList = new ArrayList();
        float fY = 0.0f;
        boolean zW = false;
        ld0 ld0Var = null;
        String strL0 = null;
        hd0 hd0Var = null;
        fd0 fd0VarC = null;
        hd0 hd0VarE2 = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    strL0 = jsonReader.l0();
                    break;
                case 1:
                    fd0VarC = ne0.c(jsonReader, et6Var);
                    break;
                case 2:
                    hd0VarE2 = ne0.e(jsonReader, et6Var);
                    break;
                case 3:
                    ld0Var = ne0.h(jsonReader, et6Var);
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
                        hd0VarE = null;
                        while (jsonReader.T()) {
                            int iP0 = jsonReader.p0(b);
                            if (iP0 == 0) {
                                strL02 = jsonReader.l0();
                            } else if (iP0 != 1) {
                                jsonReader.q0();
                                jsonReader.r0();
                            } else {
                                hd0VarE = ne0.e(jsonReader, et6Var);
                            }
                        }
                        jsonReader.S();
                        strL02.getClass();
                        switch (strL02) {
                            case "d":
                            case "g":
                                et6Var.u(true);
                                arrayList.add(hd0VarE);
                                break;
                            case "o":
                                hd0Var = hd0VarE;
                                break;
                        }
                    }
                    jsonReader.C();
                    if (arrayList.size() != 1) {
                        break;
                    } else {
                        arrayList.add((hd0) arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    jsonReader.r0();
                    break;
            }
        }
        if (ld0Var == null) {
            ld0Var = new ld0(Collections.singletonList(new gla(100)));
        }
        return new ShapeStroke(strL0, hd0Var, arrayList, fd0VarC, ld0Var, hd0VarE2, lineCapType, lineJoinType, fY, zW);
    }
}
