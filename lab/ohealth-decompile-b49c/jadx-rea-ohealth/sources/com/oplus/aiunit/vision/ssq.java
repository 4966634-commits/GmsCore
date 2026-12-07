package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzbv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class ssq {
    public Map<String, oqq> a = new HashMap();
    public xvq b = new xvq();

    public ssq() {
        b(new aqq());
        b(new msq());
        b(new xsq());
        b(new stq());
        b(new juq());
        b(new lvq());
        b(new lwq());
    }

    public final ioq a(krr krrVar, ioq ioqVar) {
        hlr.b(krrVar);
        if (!(ioqVar instanceof epq)) {
            return ioqVar;
        }
        epq epqVar = (epq) ioqVar;
        ArrayList<ioq> arrayListC = epqVar.c();
        String strB = epqVar.b();
        return (this.a.containsKey(strB) ? this.a.get(strB) : this.b).b(strB, krrVar, arrayListC);
    }

    public final void b(oqq oqqVar) {
        Iterator<zzbv> it = oqqVar.a.iterator();
        while (it.hasNext()) {
            this.a.put(it.next().toString(), oqqVar);
        }
    }
}
