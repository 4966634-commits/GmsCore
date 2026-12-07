package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public class ke0 {
    public static final JsonReader.a a = JsonReader.a.a(CmcdData.OBJECT_TYPE_AUDIO_ONLY, TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_SS, "rz", "r", "o", "so", "eo", "sk", "sa");
    public static final JsonReader.a b = JsonReader.a.a("k");

    public static boolean a(od0 od0Var) {
        if (od0Var != null) {
            return od0Var.c() && od0Var.b().get(0).b.equals(0.0f, 0.0f);
        }
        return true;
    }

    public static boolean b(me0<PointF, PointF> me0Var) {
        if (me0Var != null) {
            return !(me0Var instanceof yd0) && me0Var.c() && me0Var.b().get(0).b.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(id0 id0Var) {
        if (id0Var != null) {
            return id0Var.c() && ((Float) ((hla) id0Var.b().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(ud0 ud0Var) {
        if (ud0Var != null) {
            return ud0Var.c() && ((pph) ((hla) ud0Var.b().get(0)).b).a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e(id0 id0Var) {
        if (id0Var != null) {
            return id0Var.c() && ((Float) ((hla) id0Var.b().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean f(id0 id0Var) {
        if (id0Var != null) {
            return id0Var.c() && ((Float) ((hla) id0Var.b().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ie0 g(JsonReader jsonReader, x3b x3bVar) throws IOException {
        id0 id0VarF;
        x3b x3bVar2 = x3bVar;
        boolean z = jsonReader.n0() == JsonReader.Token.BEGIN_OBJECT;
        if (z) {
            jsonReader.B();
        }
        id0 id0Var = null;
        od0 od0VarA = null;
        me0<PointF, PointF> me0VarB = null;
        ud0 ud0VarJ = null;
        id0 id0VarF2 = null;
        id0 id0VarF3 = null;
        md0 md0VarH = null;
        id0 id0VarF4 = null;
        id0 id0VarF5 = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    jsonReader.B();
                    while (jsonReader.T()) {
                        if (jsonReader.p0(b) != 0) {
                            jsonReader.q0();
                            jsonReader.r0();
                        } else {
                            od0VarA = qd0.a(jsonReader, x3bVar);
                        }
                    }
                    jsonReader.S();
                    x3bVar2 = x3bVar;
                    break;
                case 1:
                    me0VarB = qd0.b(jsonReader, x3bVar);
                    x3bVar2 = x3bVar;
                    break;
                case 2:
                    ud0VarJ = oe0.j(jsonReader, x3bVar);
                    x3bVar2 = x3bVar;
                    break;
                case 3:
                    x3bVar2.a("Lottie doesn't support 3D layers.");
                    id0VarF = oe0.f(jsonReader, x3bVar2, false);
                    if (!id0VarF.b().isEmpty()) {
                        id0VarF.b().add(new hla(x3bVar2, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(x3bVar2.f())));
                    } else if (((hla) id0VarF.b().get(0)).b == 0) {
                        id0VarF.b().set(0, new hla(x3bVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(x3bVar.f())));
                    }
                    x3bVar2 = x3bVar;
                    id0Var = id0VarF;
                    break;
                case 4:
                    id0VarF = oe0.f(jsonReader, x3bVar2, false);
                    if (!id0VarF.b().isEmpty()) {
                    }
                    x3bVar2 = x3bVar;
                    id0Var = id0VarF;
                    break;
                case 5:
                    md0VarH = oe0.h(jsonReader, x3bVar);
                    break;
                case 6:
                    id0VarF4 = oe0.f(jsonReader, x3bVar2, false);
                    break;
                case 7:
                    id0VarF5 = oe0.f(jsonReader, x3bVar2, false);
                    break;
                case 8:
                    id0VarF2 = oe0.f(jsonReader, x3bVar2, false);
                    break;
                case 9:
                    id0VarF3 = oe0.f(jsonReader, x3bVar2, false);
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
        od0 od0Var = a(od0VarA) ? null : od0VarA;
        if (b(me0VarB)) {
            me0VarB = null;
        }
        return new ie0(od0Var, me0VarB, d(ud0VarJ) ? null : ud0VarJ, c(id0Var) ? null : id0Var, md0VarH, id0VarF4, id0VarF5, f(id0VarF2) ? null : id0VarF2, e(id0VarF3) ? null : id0VarF3);
    }
}
