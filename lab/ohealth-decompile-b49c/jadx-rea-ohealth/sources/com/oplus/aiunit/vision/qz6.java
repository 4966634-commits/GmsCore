package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import okhttp3.Interceptor;

/* loaded from: classes10.dex */
public class qz6 extends si3 {
    @Override // com.oplus.aiunit.vision.si3, com.oplus.aiunit.vision.td1
    public List<Interceptor> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.d());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.si3
    public String m() {
        return "https://eu-sport.health.heytapmobile.com/health/";
    }
}
