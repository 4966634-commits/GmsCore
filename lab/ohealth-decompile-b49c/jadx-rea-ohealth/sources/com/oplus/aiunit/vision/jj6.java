package com.oplus.aiunit.vision;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class jj6 {

    public static class a {
        public static final jj6 a = new jj6();
    }

    public static /* synthetic */ udd a(Integer num) {
        hnp.a("DownloadHelper", "[retry] retry =" + num);
        return num.intValue() == 3 ? ocd.q(new odd() { // from class: com.oplus.aiunit.vision.dj6
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                addVar.onError(new Throwable("Retry failed"));
            }
        }) : ocd.N0(2L, TimeUnit.SECONDS);
    }

    public static /* synthetic */ Integer c(ocd ocdVar, Throwable th, Integer num) {
        hnp.b("DownloadHelper", "[retry] retry -> " + ocdVar.toString());
        return num;
    }

    public static jj6 g() {
        return a.a;
    }

    public ocd<Float> e(String str, String str2, String str3) {
        return gya.e().d(str, str2, str3).u0(new g98() { // from class: com.oplus.aiunit.vision.xi6
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.h((ocd) obj);
            }
        });
    }

    public io.reactivex.rxjava3.disposables.a f(String str, String str2, String str3, a04<? super Float> a04Var, a04<? super Throwable> a04Var2) {
        return e(str, str2, str3).b(a04Var, a04Var2);
    }

    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final udd<?> h(final ocd<Throwable> ocdVar) {
        return ocdVar.e1(ocd.q0(1, 3), new mk1() { // from class: com.oplus.aiunit.vision.zi6
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return jj6.c(ocdVar, (Throwable) obj, (Integer) obj2);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.bj6
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return jj6.a((Integer) obj);
            }
        });
    }

    public jj6() {
    }
}
