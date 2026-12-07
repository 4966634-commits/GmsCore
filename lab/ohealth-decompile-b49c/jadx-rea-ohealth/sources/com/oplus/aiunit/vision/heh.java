package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.subjects.PublishSubject;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Deprecated
/* loaded from: classes8.dex */
public class heh {
    public final etl<Object> a;
    public final etl<Object> b;
    public ConcurrentMap<String, Object> c;

    public class a implements g98<meh, Object> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(meh mehVar) throws Exception {
            return mehVar.a();
        }
    }

    public class b implements vse<meh> {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.vse
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(meh mehVar) throws Exception {
            return mehVar.b().equals(this.i);
        }
    }

    public class c implements g98<Object, meh> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public meh apply(Object obj) throws Exception {
            return (meh) obj;
        }
    }

    public static final class d {
        public static final heh a = new heh();
    }

    public static heh b() {
        return d.a;
    }

    public void a(String str) {
        this.c.remove(str);
    }

    public boolean c(String str) {
        return this.c.get(str) != null;
    }

    public io.reactivex.rxjava3.disposables.a d(String str, neh nehVar) {
        return (io.reactivex.rxjava3.disposables.a) b().h(this.a, str).E0(nehVar);
    }

    public io.reactivex.rxjava3.disposables.a e(String str, neh<Object> nehVar) {
        io.reactivex.rxjava3.disposables.a aVar = (io.reactivex.rxjava3.disposables.a) b().h(this.b, str).E0(nehVar);
        Object obj = this.c.get(str);
        if (obj != null) {
            this.b.onNext(obj);
        }
        return aVar;
    }

    public void f(meh mehVar) {
        this.a.onNext(mehVar);
    }

    public void g(meh mehVar) {
        if (mehVar == null || mehVar.a() == null || mehVar.a() == null) {
            return;
        }
        this.c.put(mehVar.b(), mehVar);
    }

    public final ocd<Object> h(etl<Object> etlVar, String str) {
        return etlVar.e0(new c()).L(new b(str)).e0(new a());
    }

    public heh() {
        this.c = new ConcurrentHashMap();
        this.a = PublishSubject.h1().f1();
        this.b = PublishSubject.h1().f1();
    }
}
