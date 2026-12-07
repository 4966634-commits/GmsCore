package com.oplus.aiunit.vision;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class ag3 implements dbo<Integer> {
    public static final ag3 a = new ag3();

    @Override // com.oplus.aiunit.vision.dbo
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.n0() == JsonReader.Token.BEGIN_ARRAY;
        if (z) {
            jsonReader.v();
        }
        double dY = jsonReader.Y();
        double dY2 = jsonReader.Y();
        double dY3 = jsonReader.Y();
        double dY4 = jsonReader.n0() == JsonReader.Token.NUMBER ? jsonReader.Y() : 1.0d;
        if (z) {
            jsonReader.C();
        }
        if (dY <= 1.0d && dY2 <= 1.0d && dY3 <= 1.0d) {
            dY *= 255.0d;
            dY2 *= 255.0d;
            dY3 *= 255.0d;
            if (dY4 <= 1.0d) {
                dY4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dY4, (int) dY, (int) dY2, (int) dY3));
    }
}
