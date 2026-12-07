package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class r9i {
    public static final JsonReader.a a = JsonReader.a.a(CmcdData.STREAMING_FORMAT_SS, "e", "o", "nm", CmcdData.OBJECT_TYPE_MANIFEST, "hd");

    public static ShapeTrimPath a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        String strL0 = null;
        ShapeTrimPath.Type typeForId = null;
        id0 id0VarF = null;
        id0 id0VarF2 = null;
        id0 id0VarF3 = null;
        boolean zW = false;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                id0VarF = oe0.f(jsonReader, x3bVar, false);
            } else if (iP0 == 1) {
                id0VarF2 = oe0.f(jsonReader, x3bVar, false);
            } else if (iP0 == 2) {
                id0VarF3 = oe0.f(jsonReader, x3bVar, false);
            } else if (iP0 == 3) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 4) {
                typeForId = ShapeTrimPath.Type.forId(jsonReader.f0());
            } else if (iP0 != 5) {
                jsonReader.r0();
            } else {
                zW = jsonReader.W();
            }
        }
        return new ShapeTrimPath(strL0, typeForId, id0VarF, id0VarF2, id0VarF3, zW);
    }
}
