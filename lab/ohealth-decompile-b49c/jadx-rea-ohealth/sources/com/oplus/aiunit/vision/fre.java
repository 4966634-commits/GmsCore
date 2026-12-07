package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class fre {
    public static final JsonReader.a a = JsonReader.a.a("nm", "sy", "pt", TtmlNode.TAG_P, "r", "or", "os", "ir", "is", "hd", "d");

    public static PolystarShape a(JsonReader jsonReader, x3b x3bVar, int i) throws IOException {
        boolean zW = false;
        boolean z = i == 3;
        String strL0 = null;
        PolystarShape.Type typeForValue = null;
        id0 id0VarF = null;
        me0<PointF, PointF> me0VarB = null;
        id0 id0VarF2 = null;
        id0 id0VarE = null;
        id0 id0VarE2 = null;
        id0 id0VarF3 = null;
        id0 id0VarF4 = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    strL0 = jsonReader.l0();
                    break;
                case 1:
                    typeForValue = PolystarShape.Type.forValue(jsonReader.f0());
                    break;
                case 2:
                    id0VarF = oe0.f(jsonReader, x3bVar, false);
                    break;
                case 3:
                    me0VarB = qd0.b(jsonReader, x3bVar);
                    break;
                case 4:
                    id0VarF2 = oe0.f(jsonReader, x3bVar, false);
                    break;
                case 5:
                    id0VarE2 = oe0.e(jsonReader, x3bVar);
                    break;
                case 6:
                    id0VarF4 = oe0.f(jsonReader, x3bVar, false);
                    break;
                case 7:
                    id0VarE = oe0.e(jsonReader, x3bVar);
                    break;
                case 8:
                    id0VarF3 = oe0.f(jsonReader, x3bVar, false);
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
        return new PolystarShape(strL0, typeForValue, id0VarF, me0VarB, id0VarF2, id0VarE, id0VarE2, id0VarF3, id0VarF4, zW, z);
    }
}
