package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import okhttp3.Interceptor;

/* loaded from: classes10.dex */
public class dz extends td1 {
    @Override // com.oplus.aiunit.vision.td1
    public String b() {
        return oi.b.a();
    }

    @Override // com.oplus.aiunit.vision.td1
    public long c() {
        return 120L;
    }

    @Override // com.oplus.aiunit.vision.td1
    public List<Interceptor> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a3b());
        arrayList.add(new tye());
        arrayList.add(new brc());
        arrayList.add(new kx6());
        arrayList.add(new t85());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.td1
    public long f() {
        return 120L;
    }

    @Override // com.oplus.aiunit.vision.td1
    public long h() {
        return 120L;
    }
}
