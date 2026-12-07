package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import okhttp3.Interceptor;

/* loaded from: classes10.dex */
public class r5a extends jo.c {
    @Override // com.oplus.aiunit.vision.si3, com.oplus.aiunit.vision.td1
    public List<Interceptor> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new brc());
        arrayList.add(new n8h());
        arrayList.add(new a27());
        arrayList.add(new n3h());
        return arrayList;
    }
}
