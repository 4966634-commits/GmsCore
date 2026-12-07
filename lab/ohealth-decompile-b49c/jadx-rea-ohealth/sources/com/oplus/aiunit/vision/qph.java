package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class qph implements cbo<oph> {
    public static final qph a = new qph();

    @Override // com.oplus.aiunit.vision.cbo
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public oph a(JsonReader jsonReader, float f) throws IOException {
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
        return new oph((fY / 100.0f) * f, (fY2 / 100.0f) * f);
    }
}
