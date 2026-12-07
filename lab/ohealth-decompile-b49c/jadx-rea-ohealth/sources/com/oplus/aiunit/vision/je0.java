package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes7.dex */
public class je0 {
    public static final JsonReader.a a = JsonReader.a.a(CmcdData.OBJECT_TYPE_AUDIO_ONLY, TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_SS, "rz", "r", "o", "so", "eo", "sk", "sa");
    public static final JsonReader.a b = JsonReader.a.a("k");

    public static boolean a(nd0 nd0Var) {
        if (nd0Var != null) {
            return nd0Var.c() && nd0Var.b().get(0).b.equals(0.0f, 0.0f);
        }
        return true;
    }

    public static boolean b(le0<PointF, PointF> le0Var) {
        if (le0Var != null) {
            return !(le0Var instanceof xd0) && le0Var.c() && le0Var.b().get(0).b.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(hd0 hd0Var) {
        if (hd0Var != null) {
            return hd0Var.c() && ((Float) ((gla) hd0Var.b().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(td0 td0Var) {
        if (td0Var != null) {
            return td0Var.c() && ((oph) ((gla) td0Var.b().get(0)).b).a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e(hd0 hd0Var) {
        if (hd0Var != null) {
            return hd0Var.c() && ((Float) ((gla) hd0Var.b().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean f(hd0 hd0Var) {
        if (hd0Var != null) {
            return hd0Var.c() && ((Float) ((gla) hd0Var.b().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    public static he0 g(JsonReader jsonReader, et6 et6Var) throws IOException {
        et6 et6Var2 = et6Var;
        boolean z = jsonReader.n0() == JsonReader.Token.BEGIN_OBJECT;
        if (z) {
            jsonReader.B();
        }
        hd0 hd0Var = null;
        nd0 nd0VarA = null;
        le0<PointF, PointF> le0VarB = null;
        td0 td0VarJ = null;
        hd0 hd0VarF = null;
        hd0 hd0VarF2 = null;
        ld0 ld0VarH = null;
        hd0 hd0VarF3 = null;
        hd0 hd0VarF4 = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    jsonReader.B();
                    while (jsonReader.T()) {
                        if (jsonReader.p0(b) != 0) {
                            jsonReader.q0();
                            jsonReader.r0();
                        } else {
                            nd0VarA = pd0.a(jsonReader, et6Var);
                        }
                    }
                    jsonReader.S();
                    break;
                case 1:
                    le0VarB = pd0.b(jsonReader, et6Var);
                    break;
                case 2:
                    td0VarJ = ne0.j(jsonReader, et6Var);
                    break;
                case 3:
                    et6Var2.a("EffectiveAnimation doesn't support 3D layers.");
                    break;
                case 4:
                    hd0 hd0VarF5 = ne0.f(jsonReader, et6Var2, false);
                    if (!hd0VarF5.b().isEmpty()) {
                        if (((gla) hd0VarF5.b().get(0)).b == 0) {
                            et6Var2 = et6Var;
                            hd0VarF5.b().set(0, new gla(et6Var2, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(et6Var.f())));
                        }
                        hd0Var = hd0VarF5;
                        break;
                    } else {
                        hd0VarF5.b().add(new gla(et6Var2, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(et6Var2.f())));
                    }
                    et6Var2 = et6Var;
                    hd0Var = hd0VarF5;
                case 5:
                    ld0VarH = ne0.h(jsonReader, et6Var);
                    break;
                case 6:
                    hd0VarF3 = ne0.f(jsonReader, et6Var2, false);
                    break;
                case 7:
                    hd0VarF4 = ne0.f(jsonReader, et6Var2, false);
                    break;
                case 8:
                    hd0VarF = ne0.f(jsonReader, et6Var2, false);
                    break;
                case 9:
                    hd0VarF2 = ne0.f(jsonReader, et6Var2, false);
                    break;
                default:
                    jsonReader.q0();
                    jsonReader.r0();
                    break;
            }
        }
        if (z) {
            jsonReader.S();
        }
        nd0 nd0Var = a(nd0VarA) ? null : nd0VarA;
        if (b(le0VarB)) {
            le0VarB = null;
        }
        return new he0(nd0Var, le0VarB, d(td0VarJ) ? null : td0VarJ, c(hd0Var) ? null : hd0Var, ld0VarH, hd0VarF3, hd0VarF4, f(hd0VarF) ? null : hd0VarF, e(hd0VarF2) ? null : hd0VarF2);
    }
}
