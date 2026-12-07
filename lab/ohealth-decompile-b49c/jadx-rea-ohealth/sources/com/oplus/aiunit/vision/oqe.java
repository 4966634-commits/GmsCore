package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class oqe implements dbo<PointF> {
    public static final oqe a = new oqe();

    @Override // com.oplus.aiunit.vision.dbo
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(JsonReader jsonReader, float f) throws IOException {
        JsonReader.Token tokenN0 = jsonReader.n0();
        if (tokenN0 != JsonReader.Token.BEGIN_ARRAY && tokenN0 != JsonReader.Token.BEGIN_OBJECT) {
            if (tokenN0 == JsonReader.Token.NUMBER) {
                PointF pointF = new PointF(((float) jsonReader.Y()) * f, ((float) jsonReader.Y()) * f);
                while (jsonReader.T()) {
                    jsonReader.r0();
                }
                return pointF;
            }
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + tokenN0);
        }
        return xia.e(jsonReader, f);
    }
}
