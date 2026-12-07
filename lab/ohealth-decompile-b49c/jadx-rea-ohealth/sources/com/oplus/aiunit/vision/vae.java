package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class vae implements dbo<PointF> {
    public static final vae a = new vae();

    @Override // com.oplus.aiunit.vision.dbo
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(JsonReader jsonReader, float f) throws IOException {
        return xia.e(jsonReader, f);
    }
}
