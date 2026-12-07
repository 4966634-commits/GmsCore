package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes4.dex */
public class kta {

    public interface a<T> {
        String a(T t);
    }

    public static tl3<?> b(String str, String str2) {
        return tl3.l(hta.a(str, str2), hta.class);
    }

    public static tl3<?> c(final String str, final a<Context> aVar) {
        return tl3.m(hta.class).b(nj5.l(Context.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.jta
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return hta.a(str, aVar.a((Context) cm3Var.a(Context.class)));
            }
        }).d();
    }
}
