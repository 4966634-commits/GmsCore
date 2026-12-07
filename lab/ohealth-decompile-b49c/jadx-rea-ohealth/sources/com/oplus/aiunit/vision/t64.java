package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class t64 {
    public static final JsonReader.a a = JsonReader.a.a("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static r64 a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        r64 r64VarA;
        String strL0;
        char c = 1;
        jsonReader.B();
        int iF0 = 2;
        while (true) {
            r64VarA = null;
            if (!jsonReader.T()) {
                strL0 = null;
                break;
            }
            int iP0 = jsonReader.p0(a);
            if (iP0 == 0) {
                strL0 = jsonReader.l0();
                break;
            }
            if (iP0 != 1) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                iF0 = jsonReader.f0();
            }
        }
        if (strL0 == null) {
            return null;
        }
        switch (strL0.hashCode()) {
            case 3239:
                if (!strL0.equals("el")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case 3270:
                if (!strL0.equals("fl")) {
                }
                break;
            case 3295:
                if (strL0.equals("gf")) {
                    c = 2;
                    break;
                }
                break;
            case 3307:
                if (strL0.equals("gr")) {
                    c = 3;
                    break;
                }
                break;
            case 3308:
                if (strL0.equals("gs")) {
                    c = 4;
                    break;
                }
                break;
            case 3488:
                if (strL0.equals("mm")) {
                    c = 5;
                    break;
                }
                break;
            case 3633:
                if (strL0.equals("rc")) {
                    c = 6;
                    break;
                }
                break;
            case 3634:
                if (strL0.equals("rd")) {
                    c = 7;
                    break;
                }
                break;
            case 3646:
                if (strL0.equals("rp")) {
                    c = '\b';
                    break;
                }
                break;
            case 3669:
                if (strL0.equals("sh")) {
                    c = '\t';
                    break;
                }
                break;
            case 3679:
                if (strL0.equals("sr")) {
                    c = '\n';
                    break;
                }
                break;
            case 3681:
                if (strL0.equals(CmcdConfiguration.KEY_STREAM_TYPE)) {
                    c = 11;
                    break;
                }
                break;
            case 3705:
                if (strL0.equals("tm")) {
                    c = '\f';
                    break;
                }
                break;
            case 3710:
                if (strL0.equals("tr")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                r64VarA = b73.a(jsonReader, x3bVar, iF0);
                break;
            case 1:
                r64VarA = y8i.a(jsonReader, x3bVar);
                break;
            case 2:
                r64VarA = ej8.a(jsonReader, x3bVar);
                break;
            case 3:
                r64VarA = c9i.a(jsonReader, x3bVar);
                break;
            case 4:
                r64VarA = qj8.a(jsonReader, x3bVar);
                break;
            case 5:
                r64VarA = e4c.a(jsonReader);
                x3bVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                r64VarA = xng.a(jsonReader, x3bVar);
                break;
            case 7:
                r64VarA = r6h.a(jsonReader, x3bVar);
                break;
            case '\b':
                r64VarA = wwg.a(jsonReader, x3bVar);
                break;
            case '\t':
                r64VarA = n9i.a(jsonReader, x3bVar);
                break;
            case '\n':
                r64VarA = fre.a(jsonReader, x3bVar, iF0);
                break;
            case 11:
                r64VarA = p9i.a(jsonReader, x3bVar);
                break;
            case '\f':
                r64VarA = r9i.a(jsonReader, x3bVar);
                break;
            case '\r':
                r64VarA = ke0.g(jsonReader, x3bVar);
                break;
            default:
                t2b.c("Unknown shape type " + strL0);
                break;
        }
        while (jsonReader.T()) {
            jsonReader.r0();
        }
        jsonReader.S();
        return r64VarA;
    }
}
