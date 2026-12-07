package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class rph implements dbo<pph> {
    public static final rph a = new rph();

    @Override // com.oplus.aiunit.vision.dbo
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pph a(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.n0() == JsonReader.Token.BEGIN_ARRAY;
        if (z) {
            jsonReader.v();
        }
        float fY = (float) jsonReader.Y();
        float fY2 = (float) jsonReader.Y();
        while (jsonReader.T()) {
            jsonReader.r0();
        }
        if (z) {
            jsonReader.C();
        }
        return new pph((fY / 100.0f) * f, (fY2 / 100.0f) * f);
    }
}
