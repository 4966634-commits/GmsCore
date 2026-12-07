package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.processors.PublishProcessor;
import io.reactivex.rxjava3.subjects.PublishSubject;

/* loaded from: classes2.dex */
public class geh {
    public etl<Object> a;
    public r28<Object> b;

    public class a implements a04<Throwable> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            f2b.v("RxBus", "[register] throwable " + th.getMessage());
        }
    }

    public class b implements a04<Throwable> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            f2b.v("RxBus", "[register] scheduler throwable " + th.getMessage());
        }
    }

    public static class c {
        public static final geh a = new geh();
    }

    public static geh a() {
        return c.a;
    }

    public void b(Object obj) {
        this.a.onNext(obj);
        this.b.onNext(obj);
    }

    public io.reactivex.rxjava3.disposables.a c(Class cls, a04 a04Var) {
        return e(cls).b(a04Var, new a());
    }

    public io.reactivex.rxjava3.disposables.a d(Class cls, a04 a04Var, fqh fqhVar) {
        return e(cls).h0(fqhVar).b(a04Var, new b());
    }

    public final ocd e(Class cls) {
        return this.a.j0(cls);
    }

    public void f(io.reactivex.rxjava3.disposables.a aVar) {
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        aVar.dispose();
    }

    public geh() {
        this.a = PublishSubject.h1().f1();
        this.b = PublishProcessor.D().B();
    }
}
