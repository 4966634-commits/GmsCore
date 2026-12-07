package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class jjq {
    public vjq a;
    public vjq b;
    public List<vjq> c;

    public jjq() {
        this.a = new vjq("", 0L, null);
        this.b = new vjq("", 0L, null);
        this.c = new ArrayList();
    }

    public final vjq a() {
        return this.a;
    }

    public final void b(vjq vjqVar) {
        this.a = vjqVar;
        this.b = (vjq) vjqVar.clone();
        this.c.clear();
    }

    public final void c(String str, long j, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            map2.put(str2, vjq.c(str2, this.a.b(str2), map.get(str2)));
        }
        this.c.add(new vjq(str, j, map2));
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        jjq jjqVar = new jjq((vjq) this.a.clone());
        Iterator<vjq> it = this.c.iterator();
        while (it.hasNext()) {
            jjqVar.c.add((vjq) it.next().clone());
        }
        return jjqVar;
    }

    public final vjq d() {
        return this.b;
    }

    public final void e(vjq vjqVar) {
        this.b = vjqVar;
    }

    public final List<vjq> f() {
        return this.c;
    }

    public jjq(vjq vjqVar) {
        this.a = vjqVar;
        this.b = (vjq) vjqVar.clone();
        this.c = new ArrayList();
    }
}
