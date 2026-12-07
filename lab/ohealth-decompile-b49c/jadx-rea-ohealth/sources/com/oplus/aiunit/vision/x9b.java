package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class x9b {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Mask a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        String strG0;
        jsonReader.B();
        Mask.MaskMode maskMode = null;
        wd0 wd0VarK = null;
        md0 md0VarH = null;
        boolean zW = false;
        while (jsonReader.T()) {
            strG0 = jsonReader.g0();
            strG0.getClass();
            switch (strG0) {
                case "o":
                    md0VarH = oe0.h(jsonReader, x3bVar);
                    break;
                case "pt":
                    wd0VarK = oe0.k(jsonReader, x3bVar);
                    break;
                case "inv":
                    zW = jsonReader.W();
                    break;
                case "mode":
                    String strL0 = jsonReader.l0();
                    strL0.getClass();
                    switch (strL0) {
                        case "a":
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                        case "i":
                            x3bVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                            break;
                        case "s":
                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            t2b.c("Unknown mask mode " + strG0 + ". Defaulting to Add.");
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                    }
                default:
                    jsonReader.r0();
                    break;
            }
        }
        jsonReader.S();
        return new Mask(maskMode, wd0VarK, md0VarH, zW);
    }
}
