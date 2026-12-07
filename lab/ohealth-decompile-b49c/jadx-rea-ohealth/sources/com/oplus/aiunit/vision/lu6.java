package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.httpdns.IpInfo;

/* loaded from: classes7.dex */
public class lu6 {
    public static final JsonReader.a a = JsonReader.a.a("w", CmcdData.STREAMING_FORMAT_HLS, IpInfo.COLUMN_IP, "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static JsonReader.a b = JsonReader.a.a("id", "layers", "w", CmcdData.STREAMING_FORMAT_HLS, TtmlNode.TAG_P, "u");
    public static final JsonReader.a c = JsonReader.a.a("list");
    public static final JsonReader.a d = JsonReader.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    public static et6 a(JsonReader jsonReader) throws IOException {
        float f;
        JsonReader jsonReader2 = jsonReader;
        float fE = fao.e();
        LongSparseArray<Layer> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArrayCompat<u38> sparseArrayCompat = new SparseArrayCompat<>();
        et6 et6Var = new et6();
        jsonReader2.B();
        float fY = 0.0f;
        float fY2 = 0.0f;
        float fY3 = 0.0f;
        int iF0 = 0;
        int iF02 = 0;
        while (jsonReader2.T()) {
            switch (jsonReader2.p0(a)) {
                case 0:
                    iF0 = jsonReader.f0();
                    jsonReader2 = jsonReader;
                    break;
                case 1:
                    iF02 = jsonReader.f0();
                    jsonReader2 = jsonReader;
                    break;
                case 2:
                    f = fE;
                    fY = (float) jsonReader.Y();
                    jsonReader2 = jsonReader;
                    fE = f;
                    break;
                case 3:
                    f = fE;
                    fY2 = ((float) jsonReader.Y()) - 0.01f;
                    jsonReader2 = jsonReader;
                    fE = f;
                    break;
                case 4:
                    f = fE;
                    fY3 = (float) jsonReader.Y();
                    jsonReader2 = jsonReader;
                    fE = f;
                    break;
                case 5:
                    String[] strArrSplit = jsonReader2.l0().split("\\.");
                    if (!fao.k(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        et6Var.a("EffectiveAnimation only supports bodymovin >= 4.4.0");
                    }
                    jsonReader2 = jsonReader;
                    break;
                case 6:
                    e(jsonReader2, et6Var, arrayList, longSparseArray);
                    jsonReader2 = jsonReader;
                    break;
                case 7:
                    b(jsonReader2, et6Var, map, map2);
                    jsonReader2 = jsonReader;
                    break;
                case 8:
                    d(jsonReader2, map3);
                    jsonReader2 = jsonReader;
                    break;
                case 9:
                    c(jsonReader2, et6Var, sparseArrayCompat);
                    jsonReader2 = jsonReader;
                    break;
                case 10:
                    f(jsonReader2, arrayList2);
                    jsonReader2 = jsonReader;
                    break;
                default:
                    jsonReader2.q0();
                    jsonReader2.r0();
                    jsonReader2 = jsonReader;
                    break;
            }
        }
        float f2 = fE;
        et6Var.s(new Rect(0, 0, (int) (iF0 * f2), (int) (iF02 * f2)), fY, fY2, fY3, arrayList, longSparseArray, map, map2, sparseArrayCompat, map3, arrayList2);
        return et6Var;
    }

    public static void b(JsonReader jsonReader, et6 et6Var, Map<String, List<Layer>> map, Map<String, ou6> map2) throws IOException {
        jsonReader.v();
        while (jsonReader.T()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.B();
            int iF0 = 0;
            int iF02 = 0;
            String strL0 = null;
            String strL02 = null;
            String strL03 = null;
            while (jsonReader.T()) {
                int iP0 = jsonReader.p0(b);
                if (iP0 == 0) {
                    strL0 = jsonReader.l0();
                } else if (iP0 == 1) {
                    jsonReader.v();
                    while (jsonReader.T()) {
                        Layer layerB = lsa.b(jsonReader, et6Var);
                        longSparseArray.put(layerB.d(), layerB);
                        arrayList.add(layerB);
                    }
                    jsonReader.C();
                } else if (iP0 == 2) {
                    iF0 = jsonReader.f0();
                } else if (iP0 == 3) {
                    iF02 = jsonReader.f0();
                } else if (iP0 == 4) {
                    strL02 = jsonReader.l0();
                } else if (iP0 != 5) {
                    jsonReader.q0();
                    jsonReader.r0();
                } else {
                    strL03 = jsonReader.l0();
                }
            }
            jsonReader.S();
            if (strL02 != null) {
                ou6 ou6Var = new ou6(iF0, iF02, strL0, strL02, strL03);
                map2.put(ou6Var.d(), ou6Var);
            } else {
                map.put(strL0, arrayList);
            }
        }
        jsonReader.C();
    }

    public static void c(JsonReader jsonReader, et6 et6Var, SparseArrayCompat<u38> sparseArrayCompat) throws IOException {
        jsonReader.v();
        while (jsonReader.T()) {
            u38 u38VarA = w38.a(jsonReader, et6Var);
            sparseArrayCompat.put(u38VarA.hashCode(), u38VarA);
        }
        jsonReader.C();
    }

    public static void d(JsonReader jsonReader, Map<String, o38> map) throws IOException {
        jsonReader.B();
        while (jsonReader.T()) {
            if (jsonReader.p0(c) != 0) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                jsonReader.v();
                while (jsonReader.T()) {
                    o38 o38VarA = z38.a(jsonReader);
                    map.put(o38VarA.b(), o38VarA);
                }
                jsonReader.C();
            }
        }
        jsonReader.S();
    }

    public static void e(JsonReader jsonReader, et6 et6Var, List<Layer> list, LongSparseArray<Layer> longSparseArray) throws IOException {
        jsonReader.v();
        int i = 0;
        while (jsonReader.T()) {
            Layer layerB = lsa.b(jsonReader, et6Var);
            if (layerB.f() == Layer.LayerType.IMAGE) {
                i++;
            }
            list.add(layerB);
            longSparseArray.put(layerB.d(), layerB);
            if (i > 4) {
                p2b.c("You have " + i + " images. EffectiveAnimation should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.C();
    }

    public static void f(JsonReader jsonReader, List<o9b> list) throws IOException {
        jsonReader.v();
        while (jsonReader.T()) {
            jsonReader.B();
            float fY = 0.0f;
            String strL0 = null;
            float fY2 = 0.0f;
            while (jsonReader.T()) {
                int iP0 = jsonReader.p0(d);
                if (iP0 == 0) {
                    strL0 = jsonReader.l0();
                } else if (iP0 == 1) {
                    fY = (float) jsonReader.Y();
                } else if (iP0 != 2) {
                    jsonReader.q0();
                    jsonReader.r0();
                } else {
                    fY2 = (float) jsonReader.Y();
                }
            }
            jsonReader.S();
            list.add(new o9b(strL0, fY, fY2));
        }
        jsonReader.C();
    }
}
