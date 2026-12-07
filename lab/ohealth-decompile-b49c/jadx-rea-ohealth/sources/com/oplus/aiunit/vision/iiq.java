package com.oplus.aiunit.vision;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public final class iiq {
    public final TreeMap<Integer, poq> a = new TreeMap<>();
    public final TreeMap<Integer, poq> b = new TreeMap<>();

    public static int a(krr krrVar, poq poqVar, ioq ioqVar) {
        ioq ioqVarC = poqVar.c(krrVar, Collections.singletonList(ioqVar));
        if (ioqVarC instanceof dmq) {
            return hlr.i(ioqVarC.zze().doubleValue());
        }
        return -1;
    }

    public final void b(krr krrVar, jjq jjqVar) {
        dls dlsVar = new dls(jjqVar);
        for (Integer num : this.a.keySet()) {
            vjq vjqVar = (vjq) jjqVar.d().clone();
            int iA = a(krrVar, this.a.get(num), dlsVar);
            if (iA == 2 || iA == -1) {
                jjqVar.e(vjqVar);
            }
        }
        Iterator<Integer> it = this.b.keySet().iterator();
        while (it.hasNext()) {
            a(krrVar, this.b.get(it.next()), dlsVar);
        }
    }

    public final void c(String str, int i, poq poqVar, String str2) {
        TreeMap<Integer, poq> treeMap;
        if ("create".equals(str2)) {
            treeMap = this.b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: " + str2);
            }
            treeMap = this.a;
        }
        if (treeMap.containsKey(Integer.valueOf(i))) {
            i = treeMap.lastKey().intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i), poqVar);
    }
}
