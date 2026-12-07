package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.graphics.Rect;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.httpdns.IpInfo;

/* loaded from: classes9.dex */
public class ksa {
    public static final JsonReader.a a = JsonReader.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", "t", "ef", "sr", CmcdConfiguration.KEY_STREAM_TYPE, "w", CmcdData.STREAMING_FORMAT_HLS, IpInfo.COLUMN_IP, "op", "tm", "cl", "hd", "ao", "bm");
    public static final JsonReader.a b = JsonReader.a.a("d", CmcdData.OBJECT_TYPE_AUDIO_ONLY);
    public static final JsonReader.a c = JsonReader.a.a("ty", "nm");

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            a = iArr;
            try {
                iArr[Layer.MatteType.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Layer.MatteType.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static Layer a(JsonReader jsonReader, x3b x3bVar) throws IOException {
        Float f;
        ArrayList arrayList;
        boolean z;
        float f2;
        ArrayList arrayList2;
        float f3;
        float f4;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        LBlendMode lBlendMode = LBlendMode.NORMAL;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        jsonReader.B();
        boolean z2 = false;
        float f5 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        float fY = 1.0f;
        Float fValueOf2 = Float.valueOf(1.0f);
        LBlendMode lBlendMode2 = lBlendMode;
        ae0 ae0VarD = null;
        ce0 ce0VarA = null;
        id0 id0VarF = null;
        cy1 cy1VarB = null;
        rl6 rl6VarB = null;
        boolean z3 = false;
        int iF0 = 0;
        int iF02 = 0;
        int color = 0;
        boolean zW = false;
        long jF0 = 0;
        float fY2 = 0.0f;
        float f6 = 0.0f;
        float fY3 = 0.0f;
        float fY4 = 0.0f;
        Layer.MatteType matteType2 = matteType;
        long jF02 = -1;
        String strL0 = "UNSET";
        String strL02 = null;
        ie0 ie0Var = null;
        Layer.LayerType layerType = null;
        String strL03 = null;
        float fY5 = 0.0f;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    strL0 = jsonReader.l0();
                    z2 = false;
                    break;
                case 1:
                    jF0 = jsonReader.f0();
                    z2 = false;
                    break;
                case 2:
                    strL03 = jsonReader.l0();
                    z2 = false;
                    break;
                case 3:
                    f2 = f5;
                    int iF03 = jsonReader.f0();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (iF03 < layerType.ordinal()) {
                        layerType = Layer.LayerType.values()[iF03];
                    }
                    f5 = f2;
                    z2 = false;
                    break;
                case 4:
                    jF02 = jsonReader.f0();
                    z2 = false;
                    break;
                case 5:
                    iF0 = (int) (jsonReader.f0() * t9o.e());
                    z2 = false;
                    break;
                case 6:
                    iF02 = (int) (jsonReader.f0() * t9o.e());
                    z2 = false;
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.l0());
                    z2 = false;
                    break;
                case 8:
                    ie0Var = ke0.g(jsonReader, x3bVar);
                    z2 = false;
                    break;
                case 9:
                    f2 = f5;
                    int iF04 = jsonReader.f0();
                    if (iF04 >= Layer.MatteType.values().length) {
                        x3bVar.a("Unsupported matte type: " + iF04);
                    } else {
                        matteType2 = Layer.MatteType.values()[iF04];
                        int i = a.a[matteType2.ordinal()];
                        if (i == 1) {
                            x3bVar.a("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            x3bVar.a("Unsupported matte type: Luma Inverted");
                        }
                        x3bVar.s(1);
                    }
                    f5 = f2;
                    z2 = false;
                    break;
                case 10:
                    f2 = f5;
                    jsonReader.v();
                    while (jsonReader.T()) {
                        arrayList3.add(x9b.a(jsonReader, x3bVar));
                    }
                    x3bVar.s(arrayList3.size());
                    jsonReader.C();
                    f5 = f2;
                    z2 = false;
                    break;
                case 11:
                    ArrayList arrayList5 = arrayList4;
                    f2 = f5;
                    jsonReader.v();
                    while (jsonReader.T()) {
                        r64 r64VarA = t64.a(jsonReader, x3bVar);
                        ArrayList arrayList6 = arrayList5;
                        if (r64VarA != null) {
                            arrayList6.add(r64VarA);
                        }
                        arrayList5 = arrayList6;
                    }
                    arrayList4 = arrayList5;
                    jsonReader.C();
                    f5 = f2;
                    z2 = false;
                    break;
                case 12:
                    arrayList2 = arrayList4;
                    f3 = f5;
                    jsonReader.B();
                    while (jsonReader.T()) {
                        int iP0 = jsonReader.p0(b);
                        if (iP0 == 0) {
                            ae0VarD = oe0.d(jsonReader, x3bVar);
                        } else if (iP0 != 1) {
                            jsonReader.q0();
                            jsonReader.r0();
                        } else {
                            jsonReader.v();
                            if (jsonReader.T()) {
                                ce0VarA = ee0.a(jsonReader, x3bVar);
                            }
                            while (jsonReader.T()) {
                                jsonReader.r0();
                            }
                            jsonReader.C();
                        }
                    }
                    jsonReader.S();
                    f5 = f3;
                    arrayList4 = arrayList2;
                    z2 = false;
                    break;
                case 13:
                    arrayList2 = arrayList4;
                    f3 = f5;
                    jsonReader.v();
                    ArrayList arrayList7 = new ArrayList();
                    while (jsonReader.T()) {
                        jsonReader.B();
                        while (jsonReader.T()) {
                            int iP02 = jsonReader.p0(c);
                            if (iP02 == 0) {
                                int iF05 = jsonReader.f0();
                                if (iF05 == 29) {
                                    cy1VarB = ey1.b(jsonReader, x3bVar);
                                } else if (iF05 == 25) {
                                    rl6VarB = new tl6().b(jsonReader, x3bVar);
                                }
                            } else if (iP02 != 1) {
                                jsonReader.q0();
                                jsonReader.r0();
                            } else {
                                arrayList7.add(jsonReader.l0());
                            }
                        }
                        jsonReader.S();
                    }
                    jsonReader.C();
                    x3bVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList7);
                    f5 = f3;
                    arrayList4 = arrayList2;
                    z2 = false;
                    break;
                case 14:
                    fY = (float) jsonReader.Y();
                    z2 = false;
                    break;
                case 15:
                    fY5 = (float) jsonReader.Y();
                    z2 = false;
                    break;
                case 16:
                    arrayList2 = arrayList4;
                    fY3 = (float) (jsonReader.Y() * t9o.e());
                    arrayList4 = arrayList2;
                    z2 = false;
                    break;
                case 17:
                    f3 = f5;
                    arrayList2 = arrayList4;
                    fY4 = (float) (jsonReader.Y() * t9o.e());
                    f5 = f3;
                    arrayList4 = arrayList2;
                    z2 = false;
                    break;
                case 18:
                    fY2 = (float) jsonReader.Y();
                    break;
                case 19:
                    f6 = (float) jsonReader.Y();
                    break;
                case 20:
                    id0VarF = oe0.f(jsonReader, x3bVar, z2);
                    break;
                case 21:
                    strL02 = jsonReader.l0();
                    break;
                case 22:
                    zW = jsonReader.W();
                    break;
                case 23:
                    f4 = f5;
                    z3 = jsonReader.f0() == 1 ? true : z2;
                    f5 = f4;
                    break;
                case 24:
                    int iF06 = jsonReader.f0();
                    if (iF06 < LBlendMode.values().length) {
                        lBlendMode2 = LBlendMode.values()[iF06];
                        break;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        f4 = f5;
                        sb.append("Unsupported Blend Mode: ");
                        sb.append(iF06);
                        x3bVar.a(sb.toString());
                        lBlendMode2 = LBlendMode.NORMAL;
                        f5 = f4;
                        break;
                    }
                default:
                    jsonReader.q0();
                    jsonReader.r0();
                    f2 = f5;
                    f5 = f2;
                    z2 = false;
                    break;
            }
        }
        float f7 = f5;
        jsonReader.S();
        ArrayList arrayList8 = new ArrayList();
        if (fY2 > f7) {
            arrayList = arrayList4;
            z = z3;
            f = fValueOf;
            arrayList8.add(new hla(x3bVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fY2)));
        } else {
            f = fValueOf;
            arrayList = arrayList4;
            z = z3;
        }
        if (f6 <= f7) {
            f6 = x3bVar.f();
        }
        arrayList8.add(new hla(x3bVar, fValueOf2, fValueOf2, null, fY2, Float.valueOf(f6)));
        arrayList8.add(new hla(x3bVar, f, f, null, f6, Float.valueOf(Float.MAX_VALUE)));
        if (strL0.endsWith(".ai") || DBSnoreOsaSummarize.AI.equals(strL02)) {
            x3bVar.a("Convert your Illustrator layers to shape layers.");
        }
        if (z) {
            if (ie0Var == null) {
                ie0Var = new ie0();
            }
            ie0Var.m(z);
        }
        return new Layer(arrayList, x3bVar, strL0, jF0, layerType, jF02, strL03, arrayList3, ie0Var, iF0, iF02, color, fY, fY5, fY3, fY4, ae0VarD, ce0VarA, arrayList8, matteType2, id0VarF, zW, cy1VarB, rl6VarB, lBlendMode2);
    }

    public static Layer b(x3b x3bVar) {
        Rect rectB = x3bVar.b();
        List list = Collections.EMPTY_LIST;
        return new Layer(list, x3bVar, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list, new ie0(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, list, Layer.MatteType.NONE, null, false, null, null, LBlendMode.NORMAL);
    }
}
