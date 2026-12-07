package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class nda implements cbo<Integer> {
    public static final nda a = new nda();

    @Override // com.oplus.aiunit.vision.cbo
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(zia.g(jsonReader) * f));
    }
}
