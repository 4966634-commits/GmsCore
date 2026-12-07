package com.google.mlkit.vision.common.internal;

import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.w2f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class a {
    public final Map a = new HashMap();

    /* renamed from: com.google.mlkit.vision.common.internal.a$a, reason: collision with other inner class name */
    public static class C0258a {
        public final Class a;
        public final w2f b;
        public final int c;

        public final int a() {
            return this.c;
        }

        public final w2f b() {
            return this.b;
        }

        public final Class c() {
            return this.a;
        }
    }

    public a(Set set) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0258a c0258a = (C0258a) it.next();
            Class clsC = c0258a.c();
            if (!this.a.containsKey(clsC) || c0258a.a() >= ((Integer) ise.l((Integer) map.get(clsC))).intValue()) {
                this.a.put(clsC, c0258a.b());
                map.put(clsC, Integer.valueOf(c0258a.a()));
            }
        }
    }
}
