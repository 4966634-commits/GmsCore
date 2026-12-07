package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.anim.model.content.ShapeTrimPath;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class q9i {
    public static final JsonReader.a a = JsonReader.a.a(CmcdData.STREAMING_FORMAT_SS, "e", "o", "nm", CmcdData.OBJECT_TYPE_MANIFEST, "hd");

    public static ShapeTrimPath a(JsonReader jsonReader, et6 et6Var) throws IOException {
        String strL0 = null;
        ShapeTrimPath.Type typeForId = null;
        hd0 hd0VarF = null;
        hd0 hd0VarF2 = null;
        hd0 hd0VarF3 = null;
        boolean zW = false;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                hd0VarF = ne0.f(jsonReader, et6Var, false);
            } else if (iP0 == 1) {
                hd0VarF2 = ne0.f(jsonReader, et6Var, false);
            } else if (iP0 == 2) {
                hd0VarF3 = ne0.f(jsonReader, et6Var, false);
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
        return new ShapeTrimPath(strL0, typeForId, hd0VarF, hd0VarF2, hd0VarF3, zW);
    }
}
