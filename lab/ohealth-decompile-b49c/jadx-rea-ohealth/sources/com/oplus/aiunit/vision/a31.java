package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class a31 {
    public m2h a;
    public auj b;
    public final int c = 2;

    public a31(m2h m2hVar, auj aujVar) {
        this.a = m2hVar;
        this.b = aujVar;
    }

    public static List<v2h> e(List<v2h> list, auj aujVar) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<v2h> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(aujVar.f(it.next()));
        }
        return arrayList;
    }

    public BarcodeFormat a() {
        return this.a.b();
    }

    public Bitmap b() {
        return this.b.b(null, 2);
    }

    public byte[] c() {
        return this.a.c();
    }

    public Map<ResultMetadataType, Object> d() {
        return this.a.d();
    }

    public String toString() {
        return this.a.f();
    }
}
