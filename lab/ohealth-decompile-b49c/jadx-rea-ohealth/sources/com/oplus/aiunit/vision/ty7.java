package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class ty7 implements cbo<Float> {
    public static final ty7 a = new ty7();

    @Override // com.oplus.aiunit.vision.cbo
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float a(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(zia.g(jsonReader) * f);
    }
}
