package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class e4c {
    public static final JsonReader.a a = JsonReader.a.a("nm", "mm", "hd");

    public static MergePaths a(JsonReader jsonReader) throws IOException {
        String strL0 = null;
        boolean zW = false;
        MergePaths.MergePathsMode mergePathsModeForId = null;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
            } else if (iP0 == 1) {
                mergePathsModeForId = MergePaths.MergePathsMode.forId(jsonReader.f0());
            } else if (iP0 != 2) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                zW = jsonReader.W();
            }
        }
        return new MergePaths(strL0, mergePathsModeForId, zW);
    }
}
