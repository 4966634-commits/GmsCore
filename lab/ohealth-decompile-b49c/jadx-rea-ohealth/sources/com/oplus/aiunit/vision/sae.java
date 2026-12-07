package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class sae {
    public static oae a(JsonReader jsonReader, et6 et6Var) throws IOException {
        return new oae(et6Var, kla.c(jsonReader, et6Var, fao.e(), uae.a, jsonReader.n0() == JsonReader.Token.BEGIN_OBJECT, false));
    }
}
