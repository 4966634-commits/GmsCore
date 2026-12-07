package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public class ai5 implements e5o {
    public final String a;
    public final tf8 b;

    public ai5(Set<hta> set, tf8 tf8Var) {
        this.a = d(set);
        this.b = tf8Var;
    }

    public static /* synthetic */ e5o b(cm3 cm3Var) {
        return new ai5(cm3Var.d(hta.class), tf8.a());
    }

    public static tl3<e5o> c() {
        return tl3.e(e5o.class).b(nj5.o(hta.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.zh5
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return ai5.b(cm3Var);
            }
        }).d();
    }

    public static String d(Set<hta> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<hta> it = set.iterator();
        while (it.hasNext()) {
            hta next = it.next();
            sb.append(next.b());
            sb.append('/');
            sb.append(next.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.e5o
    public String a() {
        if (this.b.b().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + d(this.b.b());
    }
}
