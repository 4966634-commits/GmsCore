package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import okhttp3.Interceptor;

/* loaded from: classes10.dex */
public class ntc extends td1 {
    @Override // com.oplus.aiunit.vision.td1
    public String b() {
        return oi.b.b();
    }

    @Override // com.oplus.aiunit.vision.td1
    public List<Interceptor> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new tye());
        arrayList.add(new brc());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.td1
    public boolean k() {
        return false;
    }
}
