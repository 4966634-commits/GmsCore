package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.processors.PublishProcessor;
import io.reactivex.rxjava3.subjects.PublishSubject;

/* loaded from: classes2.dex */
public class ieh {
    public etl<Object> a;
    public r28<Object> b;

    public class a implements a04<Throwable> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            hnp.g("RxBus", "[register] scheduler throwable " + th.getMessage());
        }
    }

    public static class b {
        public static final ieh a = new ieh();
    }

    public static ieh a() {
        return b.a;
    }

    public void b(Object obj) {
        this.a.onNext(obj);
        this.b.onNext(obj);
    }

    public io.reactivex.rxjava3.disposables.a c(Class cls, a04 a04Var, fqh fqhVar) {
        return d(cls).h0(fqhVar).b(a04Var, new a());
    }

    public final ocd d(Class cls) {
        return this.a.j0(cls);
    }

    public void e(io.reactivex.rxjava3.disposables.a aVar) {
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        aVar.dispose();
    }

    public ieh() {
        this.a = PublishSubject.h1().f1();
        this.b = PublishProcessor.D().B();
    }
}
