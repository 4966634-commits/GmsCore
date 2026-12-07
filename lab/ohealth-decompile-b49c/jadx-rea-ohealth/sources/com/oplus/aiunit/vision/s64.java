package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class s64 {
    public static final JsonReader.a a = JsonReader.a.a("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q64 a(JsonReader jsonReader, et6 et6Var) throws IOException {
        q64 q64VarA;
        String strL0;
        char c = 1;
        jsonReader.B();
        int iF0 = 2;
        while (true) {
            q64VarA = null;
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
                q64VarA = a73.a(jsonReader, et6Var, iF0);
                break;
            case 1:
                q64VarA = x8i.a(jsonReader, et6Var);
                break;
            case 2:
                q64VarA = dj8.a(jsonReader, et6Var);
                break;
            case 3:
                q64VarA = b9i.a(jsonReader, et6Var);
                break;
            case 4:
                q64VarA = pj8.a(jsonReader, et6Var);
                break;
            case 5:
                q64VarA = d4c.a(jsonReader);
                et6Var.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                q64VarA = wng.a(jsonReader, et6Var);
                break;
            case 7:
                q64VarA = q6h.a(jsonReader, et6Var);
                break;
            case '\b':
                q64VarA = vwg.a(jsonReader, et6Var);
                break;
            case '\t':
                q64VarA = m9i.a(jsonReader, et6Var);
                break;
            case '\n':
                q64VarA = ere.a(jsonReader, et6Var, iF0);
                break;
            case 11:
                q64VarA = o9i.a(jsonReader, et6Var);
                break;
            case '\f':
                q64VarA = q9i.a(jsonReader, et6Var);
                break;
            case '\r':
                q64VarA = je0.g(jsonReader, et6Var);
                break;
            default:
                p2b.c("Unknown shape type " + strL0);
                break;
        }
        while (jsonReader.T()) {
            jsonReader.r0();
        }
        jsonReader.S();
        return q64VarA;
    }
}
