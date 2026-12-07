package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;

/* loaded from: classes12.dex */
public final class mqh {
    public static final fqh a = gfh.i(new h());
    public static final fqh b = gfh.f(new b());
    public static final fqh c = gfh.g(new c());
    public static final fqh d = psn.a();
    public static final fqh e = gfh.h(new f());

    public static final class a {
        public static final fqh a = new uq3();
    }

    public static final class b implements gxl<fqh> {
        @Override // com.oplus.aiunit.vision.gxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public fqh get() {
            return a.a;
        }
    }

    public static final class c implements gxl<fqh> {
        @Override // com.oplus.aiunit.vision.gxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public fqh get() {
            return d.a;
        }
    }

    public static final class d {
        public static final fqh a = new gga();
    }

    public static final class e {
        public static final fqh a = new osc();
    }

    public static final class f implements gxl<fqh> {
        @Override // com.oplus.aiunit.vision.gxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public fqh get() {
            return e.a;
        }
    }

    public static final class g {
        public static final fqh a = new io.reactivex.rxjava3.internal.schedulers.b();
    }

    public static final class h implements gxl<fqh> {
        @Override // com.oplus.aiunit.vision.gxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public fqh get() {
            return g.a;
        }
    }

    public mqh() {
        throw new IllegalStateException("No instances!");
    }

    public static fqh a() {
        return gfh.t(b);
    }

    public static fqh b(Executor executor) {
        return c(executor, false, false);
    }

    public static fqh c(Executor executor, boolean z, boolean z2) {
        return gfh.e(executor, z, z2);
    }

    public static fqh d() {
        return gfh.v(c);
    }

    public static fqh e() {
        return gfh.w(e);
    }

    public static fqh f() {
        return gfh.y(a);
    }
}
