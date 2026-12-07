package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class hmf {
    public List<q17> a;

    public hmf(List<q17> list) {
        this.a = list;
    }

    public List<j17> a(Thread thread, Throwable th) {
        HashMap map = new HashMap();
        for (q17 q17Var : this.a) {
            if (q17Var.b(thread, th)) {
                j17 j17VarC = q17Var.c();
                long j = j17VarC.b;
                if (!map.containsKey(Long.valueOf(j))) {
                    map.put(Long.valueOf(j), j17VarC);
                }
            }
        }
        return new ArrayList(map.values());
    }
}
