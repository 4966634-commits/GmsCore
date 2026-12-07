package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class de0 {
    public static final JsonReader.a a = JsonReader.a.a(CmcdData.OBJECT_TYPE_AUDIO_ONLY);
    public static final JsonReader.a b = JsonReader.a.a("fc", "sc", "sw", "t");

    public static be0 a(JsonReader jsonReader, et6 et6Var) throws IOException {
        jsonReader.B();
        be0 be0VarB = null;
        while (jsonReader.T()) {
            if (jsonReader.p0(a) != 0) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                be0VarB = b(jsonReader, et6Var);
            }
        }
        jsonReader.S();
        return be0VarB == null ? new be0(null, null, null, null) : be0VarB;
    }

    public static be0 b(JsonReader jsonReader, et6 et6Var) throws IOException {
        jsonReader.B();
        fd0 fd0VarC = null;
        fd0 fd0VarC2 = null;
        hd0 hd0VarE = null;
        hd0 hd0VarE2 = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(b);
            if (iP0 == 0) {
                fd0VarC = ne0.c(jsonReader, et6Var);
            } else if (iP0 == 1) {
                fd0VarC2 = ne0.c(jsonReader, et6Var);
            } else if (iP0 == 2) {
                hd0VarE = ne0.e(jsonReader, et6Var);
            } else if (iP0 != 3) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                hd0VarE2 = ne0.e(jsonReader, et6Var);
            }
        }
        jsonReader.S();
        return new be0(fd0VarC, fd0VarC2, hd0VarE, hd0VarE2);
    }
}
