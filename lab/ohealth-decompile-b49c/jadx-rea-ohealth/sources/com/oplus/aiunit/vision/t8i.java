package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.anim.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class t8i implements cbo<r8i> {
    public static final t8i a = new t8i();
    public static final JsonReader.a b = JsonReader.a.a("c", "v", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "o");

    @Override // com.oplus.aiunit.vision.cbo
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r8i a(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.n0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.v();
        }
        jsonReader.B();
        List<PointF> listF = null;
        List<PointF> listF2 = null;
        List<PointF> listF3 = null;
        boolean zW = false;
        while (jsonReader.T()) {
            int iP0 = jsonReader.p0(b);
            if (iP0 == 0) {
                zW = jsonReader.W();
            } else if (iP0 == 1) {
                listF = zia.f(jsonReader, f);
            } else if (iP0 == 2) {
                listF2 = zia.f(jsonReader, f);
            } else if (iP0 != 3) {
                jsonReader.q0();
                jsonReader.r0();
            } else {
                listF3 = zia.f(jsonReader, f);
            }
        }
        jsonReader.S();
        if (jsonReader.n0() == JsonReader.Token.END_ARRAY) {
            jsonReader.C();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new r8i(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listF.size();
        PointF pointF = listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = listF.get(i);
            int i2 = i - 1;
            arrayList.add(new xc4(eac.a(listF.get(i2), listF3.get(i2)), eac.a(pointF2, listF2.get(i)), pointF2));
        }
        if (zW) {
            PointF pointF3 = listF.get(0);
            int i3 = size - 1;
            arrayList.add(new xc4(eac.a(listF.get(i3), listF3.get(i3)), eac.a(pointF3, listF2.get(0)), pointF3));
        }
        return new r8i(pointF, zW, arrayList);
    }
}
