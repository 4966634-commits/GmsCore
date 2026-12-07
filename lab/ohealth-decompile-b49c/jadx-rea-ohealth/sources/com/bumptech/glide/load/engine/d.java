package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.engine.DecodeJob;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.en0;
import com.oplus.aiunit.vision.gtn;
import com.oplus.aiunit.vision.mw6;
import com.oplus.aiunit.vision.nka;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.o0h;
import com.oplus.aiunit.vision.ra6;
import com.oplus.aiunit.vision.rcc;
import com.oplus.aiunit.vision.ta6;
import com.oplus.aiunit.vision.y0o;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class d<Transcode> {
    public final List<rcc.a<?>> a = new ArrayList();
    public final List<nka> b = new ArrayList();
    public com.bumptech.glide.c c;
    public Object d;
    public int e;
    public int f;
    public Class<?> g;
    public DecodeJob.e h;
    public npd i;
    public Map<Class<?>, gtn<?>> j;
    public Class<Transcode> k;
    public boolean l;
    public boolean m;
    public nka n;
    public Priority o;
    public ta6 p;
    public boolean q;
    public boolean r;

    public void a() {
        this.c = null;
        this.d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.a.clear();
        this.l = false;
        this.b.clear();
        this.m = false;
    }

    public en0 b() {
        return this.c.b();
    }

    public List<nka> c() {
        if (!this.m) {
            this.m = true;
            this.b.clear();
            List<rcc.a<?>> listG = g();
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                rcc.a<?> aVar = listG.get(i);
                if (!this.b.contains(aVar.a)) {
                    this.b.add(aVar.a);
                }
                for (int i2 = 0; i2 < aVar.b.size(); i2++) {
                    if (!this.b.contains(aVar.b.get(i2))) {
                        this.b.add(aVar.b.get(i2));
                    }
                }
            }
        }
        return this.b;
    }

    public ra6 d() {
        return this.h.a();
    }

    public ta6 e() {
        return this.p;
    }

    public int f() {
        return this.f;
    }

    public List<rcc.a<?>> g() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List listI = this.c.i().i(this.d);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                rcc.a<?> aVarA = ((rcc) listI.get(i)).a(this.d, this.e, this.f, this.i);
                if (aVarA != null) {
                    this.a.add(aVarA);
                }
            }
        }
        return this.a;
    }

    public <Data> i<Data, ?, Transcode> h(Class<Data> cls) {
        return this.c.i().h(cls, this.g, this.k);
    }

    public Class<?> i() {
        return this.d.getClass();
    }

    public List<rcc<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.c.i().i(file);
    }

    public npd k() {
        return this.i;
    }

    public Priority l() {
        return this.o;
    }

    public List<Class<?>> m() {
        return this.c.i().j(this.d.getClass(), this.g, this.k);
    }

    public <Z> o0h<Z> n(d0h<Z> d0hVar) {
        return this.c.i().k(d0hVar);
    }

    public <T> com.bumptech.glide.load.data.a<T> o(T t) {
        return this.c.i().l(t);
    }

    public nka p() {
        return this.n;
    }

    public <X> mw6<X> q(X x) throws Registry.NoSourceEncoderAvailableException {
        return this.c.i().m(x);
    }

    public Class<?> r() {
        return this.k;
    }

    public <Z> gtn<Z> s(Class<Z> cls) {
        gtn<Z> gtnVar = (gtn) this.j.get(cls);
        if (gtnVar == null) {
            Iterator<Map.Entry<Class<?>, gtn<?>>> it = this.j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, gtn<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    gtnVar = (gtn) next.getValue();
                    break;
                }
            }
        }
        if (gtnVar != null) {
            return gtnVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return y0o.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    public int t() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean u(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <R> void v(com.bumptech.glide.c cVar, Object obj, nka nkaVar, int i, int i2, ta6 ta6Var, Class<?> cls, Class<R> cls2, Priority priority, npd npdVar, Map<Class<?>, gtn<?>> map, boolean z, boolean z2, DecodeJob.e eVar) {
        this.c = cVar;
        this.d = obj;
        this.n = nkaVar;
        this.e = i;
        this.f = i2;
        this.p = ta6Var;
        this.g = cls;
        this.h = eVar;
        this.k = cls2;
        this.o = priority;
        this.i = npdVar;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    public boolean w(d0h<?> d0hVar) {
        return this.c.i().n(d0hVar);
    }

    public boolean x() {
        return this.r;
    }

    public boolean y(nka nkaVar) {
        List<rcc.a<?>> listG = g();
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            if (listG.get(i).a.equals(nkaVar)) {
                return true;
            }
        }
        return false;
    }
}
