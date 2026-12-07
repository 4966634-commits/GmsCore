package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import okhttp3.Interceptor;

/* loaded from: classes10.dex */
public class ptc extends td1 {
    @Override // com.oplus.aiunit.vision.td1
    public String b() {
        String strB = oi.b.b();
        f2b.c("NoAccountRsaEncrypted", "getApiPath url " + strB);
        return strB;
    }

    @Override // com.oplus.aiunit.vision.td1
    public List<Interceptor> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new q8h());
        arrayList.add(new otc());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.td1
    public boolean l(String str) {
        return false;
    }
}
