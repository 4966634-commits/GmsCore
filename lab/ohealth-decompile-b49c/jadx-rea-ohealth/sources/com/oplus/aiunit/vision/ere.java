package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.anim.model.content.PolystarShape;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class ere {
    public static final JsonReader.a a = JsonReader.a.a("nm", "sy", "pt", TtmlNode.TAG_P, "r", "or", "os", "ir", "is", "hd", "d");

    public static PolystarShape a(JsonReader jsonReader, et6 et6Var, int i) throws IOException {
        boolean zW = false;
        boolean z = i == 3;
        String strL0 = null;
        PolystarShape.Type typeForValue = null;
        hd0 hd0VarF = null;
        le0<PointF, PointF> le0VarB = null;
        hd0 hd0VarF2 = null;
        hd0 hd0VarE = null;
        hd0 hd0VarE2 = null;
        hd0 hd0VarF3 = null;
        hd0 hd0VarF4 = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    strL0 = jsonReader.l0();
                    break;
                case 1:
                    typeForValue = PolystarShape.Type.forValue(jsonReader.f0());
                    break;
                case 2:
                    hd0VarF = ne0.f(jsonReader, et6Var, false);
                    break;
                case 3:
                    le0VarB = pd0.b(jsonReader, et6Var);
                    break;
                case 4:
                    hd0VarF2 = ne0.f(jsonReader, et6Var, false);
                    break;
                case 5:
                    hd0VarE2 = ne0.e(jsonReader, et6Var);
                    break;
                case 6:
                    hd0VarF4 = ne0.f(jsonReader, et6Var, false);
                    break;
                case 7:
                    hd0VarE = ne0.e(jsonReader, et6Var);
                    break;
                case 8:
                    hd0VarF3 = ne0.f(jsonReader, et6Var, false);
                    break;
                case 9:
                    zW = jsonReader.W();
                    break;
                case 10:
                    if (jsonReader.f0() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                default:
                    jsonReader.q0();
                    jsonReader.r0();
                    break;
            }
        }
        return new PolystarShape(strL0, typeForValue, hd0VarF, le0VarB, hd0VarF2, hd0VarE, hd0VarE2, hd0VarF3, hd0VarF4, zW, z);
    }
}
