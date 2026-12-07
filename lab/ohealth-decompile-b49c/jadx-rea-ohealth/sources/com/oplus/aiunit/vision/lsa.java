package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.graphics.Rect;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.httpdns.IpInfo;

/* loaded from: classes7.dex */
public class lsa {
    public static final JsonReader.a a = JsonReader.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", "t", "ef", "sr", CmcdConfiguration.KEY_STREAM_TYPE, "w", CmcdData.STREAMING_FORMAT_HLS, IpInfo.COLUMN_IP, "op", "tm", "cl", "hd");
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

    public static Layer a(et6 et6Var) {
        Rect rectB = et6Var.b();
        List list = Collections.EMPTY_LIST;
        return new Layer(list, et6Var, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list, new he0(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, list, Layer.MatteType.NONE, null, false, null, null);
    }

    public static Layer b(JsonReader jsonReader, et6 et6Var) throws IOException {
        Float f;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.B();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        zd0 zd0VarD = null;
        be0 be0VarA = null;
        hd0 hd0VarF = null;
        by1 by1VarB = null;
        ql6 ql6VarB = null;
        long jF0 = 0;
        int iF0 = 0;
        int iF02 = 0;
        int color = 0;
        boolean zW = false;
        float fY = 0.0f;
        float f2 = 0.0f;
        float fY2 = 0.0f;
        float fY3 = 0.0f;
        float fY4 = 0.0f;
        Layer.MatteType matteType2 = matteType;
        long jF02 = -1;
        String strL0 = "UNSET";
        String strL02 = null;
        String strL03 = null;
        Layer.LayerType layerType = null;
        float fY5 = 1.0f;
        he0 he0VarG = null;
        while (jsonReader.T()) {
            switch (jsonReader.p0(a)) {
                case 0:
                    strL0 = jsonReader.l0();
                    break;
                case 1:
                    jF0 = jsonReader.f0();
                    break;
                case 2:
                    strL02 = jsonReader.l0();
                    break;
                case 3:
                    int iF03 = jsonReader.f0();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (iF03 >= layerType.ordinal()) {
                        break;
                    } else {
                        layerType = Layer.LayerType.values()[iF03];
                        break;
                    }
                case 4:
                    jF02 = jsonReader.f0();
                    break;
                case 5:
                    iF0 = (int) (jsonReader.f0() * fao.e());
                    break;
                case 6:
                    iF02 = (int) (jsonReader.f0() * fao.e());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.l0());
                    break;
                case 8:
                    he0VarG = je0.g(jsonReader, et6Var);
                    break;
                case 9:
                    int iF04 = jsonReader.f0();
                    if (iF04 < Layer.MatteType.values().length) {
                        matteType2 = Layer.MatteType.values()[iF04];
                        int i = a.a[matteType2.ordinal()];
                        if (i == 1) {
                            et6Var.a("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            et6Var.a("Unsupported matte type: Luma Inverted");
                        }
                        et6Var.r(1);
                        break;
                    } else {
                        et6Var.a("Unsupported matte type: " + iF04);
                        break;
                    }
                case 10:
                    jsonReader.v();
                    while (jsonReader.T()) {
                        arrayList.add(w9b.a(jsonReader, et6Var));
                    }
                    et6Var.r(arrayList.size());
                    jsonReader.C();
                    break;
                case 11:
                    jsonReader.v();
                    while (jsonReader.T()) {
                        q64 q64VarA = s64.a(jsonReader, et6Var);
                        if (q64VarA != null) {
                            arrayList2.add(q64VarA);
                        }
                    }
                    jsonReader.C();
                    break;
                case 12:
                    jsonReader.B();
                    while (jsonReader.T()) {
                        int iP0 = jsonReader.p0(b);
                        if (iP0 == 0) {
                            zd0VarD = ne0.d(jsonReader, et6Var);
                        } else if (iP0 != 1) {
                            jsonReader.q0();
                            jsonReader.r0();
                        } else {
                            jsonReader.v();
                            if (jsonReader.T()) {
                                be0VarA = de0.a(jsonReader, et6Var);
                            }
                            while (jsonReader.T()) {
                                jsonReader.r0();
                            }
                            jsonReader.C();
                        }
                    }
                    jsonReader.S();
                    break;
                case 13:
                    jsonReader.v();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.T()) {
                        jsonReader.B();
                        while (jsonReader.T()) {
                            int iP02 = jsonReader.p0(c);
                            if (iP02 == 0) {
                                int iF05 = jsonReader.f0();
                                if (iF05 == 29) {
                                    by1VarB = dy1.b(jsonReader, et6Var);
                                } else if (iF05 == 25) {
                                    ql6VarB = new sl6().b(jsonReader, et6Var);
                                }
                            } else if (iP02 != 1) {
                                jsonReader.q0();
                                jsonReader.r0();
                            } else {
                                arrayList3.add(jsonReader.l0());
                            }
                        }
                        jsonReader.S();
                    }
                    jsonReader.C();
                    et6Var.a("Effective doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    break;
                case 14:
                    fY5 = (float) jsonReader.Y();
                    break;
                case 15:
                    fY4 = (float) jsonReader.Y();
                    break;
                case 16:
                    fY2 = (float) (jsonReader.Y() * fao.e());
                    break;
                case 17:
                    fY3 = (float) (jsonReader.Y() * fao.e());
                    break;
                case 18:
                    fY = (float) jsonReader.Y();
                    break;
                case 19:
                    f2 = (float) jsonReader.Y();
                    break;
                case 20:
                    hd0VarF = ne0.f(jsonReader, et6Var, false);
                    break;
                case 21:
                    strL03 = jsonReader.l0();
                    break;
                case 22:
                    zW = jsonReader.W();
                    break;
                default:
                    jsonReader.q0();
                    jsonReader.r0();
                    break;
            }
        }
        jsonReader.S();
        ArrayList arrayList4 = new ArrayList();
        if (fY > 0.0f) {
            f = fValueOf;
            arrayList4.add(new gla(et6Var, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fY)));
        } else {
            f = fValueOf;
        }
        if (f2 <= 0.0f) {
            f2 = et6Var.f();
        }
        arrayList4.add(new gla(et6Var, fValueOf2, fValueOf2, null, fY, Float.valueOf(f2)));
        arrayList4.add(new gla(et6Var, f, f, null, f2, Float.valueOf(Float.MAX_VALUE)));
        if (fao.n(strL0, ".ai") || DBSnoreOsaSummarize.AI.equals(strL03)) {
            et6Var.a("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList2, et6Var, strL0, jF0, layerType, jF02, strL02, arrayList, he0VarG, iF0, iF02, color, fY5, fY4, fY2, fY3, zd0VarD, be0VarA, arrayList4, matteType2, hd0VarF, zW, by1VarB, ql6VarB);
    }
}
