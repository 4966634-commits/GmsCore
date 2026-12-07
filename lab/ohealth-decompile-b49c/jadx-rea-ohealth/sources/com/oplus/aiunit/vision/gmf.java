package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes12.dex */
public class gmf {
    public List<p17> a;

    public gmf(List<p17> list) {
        this.a = list;
    }

    public List<i17> a(Thread thread, Throwable th) {
        HashMap map = new HashMap();
        for (p17 p17Var : this.a) {
            if (p17Var.b(thread, th)) {
                i17 i17VarD = p17Var.d();
                long j = i17VarD.moduleId;
                if (!map.containsKey(Long.valueOf(j))) {
                    map.put(Long.valueOf(j), i17VarD);
                }
            }
        }
        return new ArrayList(map.values());
    }
}
