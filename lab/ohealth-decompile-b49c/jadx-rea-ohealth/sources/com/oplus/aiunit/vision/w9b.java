package com.oplus.aiunit.vision;

import com.oplus.anim.model.content.Mask;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class w9b {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Mask a(JsonReader jsonReader, et6 et6Var) throws IOException {
        String strG0;
        jsonReader.B();
        Mask.MaskMode maskMode = null;
        vd0 vd0VarK = null;
        ld0 ld0VarH = null;
        boolean zW = false;
        while (jsonReader.T()) {
            strG0 = jsonReader.g0();
            strG0.getClass();
            switch (strG0) {
                case "o":
                    ld0VarH = ne0.h(jsonReader, et6Var);
                    break;
                case "pt":
                    vd0VarK = ne0.k(jsonReader, et6Var);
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
                            et6Var.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                            break;
                        case "s":
                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            p2b.c("Unknown mask mode " + strG0 + ". Defaulting to Add.");
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                    }
                default:
                    jsonReader.r0();
                    break;
            }
        }
        jsonReader.S();
        return new Mask(maskMode, vd0VarK, ld0VarH, zW);
    }
}
