package io.protostuff.runtime;

import com.oplus.aiunit.vision.ao5;
import com.oplus.aiunit.vision.bre;
import com.oplus.aiunit.vision.f3d;
import com.oplus.aiunit.vision.gn0;
import com.oplus.aiunit.vision.j73;
import com.oplus.aiunit.vision.loe;
import com.oplus.aiunit.vision.rqh;
import com.oplus.aiunit.vision.xqe;
import io.protostuff.runtime.a;
import io.protostuff.runtime.i;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class IdStrategy {
    public static final int d0;
    public final rqh<Object> A;
    public final loe<Object> B;
    public final a.e C;
    public final a.e D;
    public final a.e E;
    public final a.h F;
    public final a.h G;
    public final a.h H;
    public final a.q I;
    public final a.q J;
    public final a.q K;
    public final a.n L;
    public final a.n M;
    public final a.n N;
    public final a.o O;
    public final a.o P;
    public final a.o Q;
    public final a.m R;
    public final a.m S;
    public final a.m T;
    public final a.k U;
    public final a.k V;
    public final a.k W;
    public final a.r X;
    public final a.g Y;
    public final a.f Z;
    public final int a;
    public final a.c a0;
    public final IdStrategy b;
    public final a.d b0;
    public final int c;
    public final a.i c0;
    public final ao5 d;
    public final gn0 e;
    public final f3d f;
    public final j73 g;
    public final xqe h;
    public final bre i;
    public final io.protostuff.runtime.f j;
    public final rqh<Object> k;
    public final loe<Object> l;
    public final rqh<Collection<Object>> m;
    public final loe<Collection<Object>> n;
    public final rqh<Object> o;
    public final loe<Object> p;
    public final rqh<Map<Object, Object>> q;
    public final loe<Map<Object, Object>> r;
    public final rqh<Map.Entry<Object, Object>> s;
    public final loe<Map.Entry<Object, Object>> t;
    public final rqh<Object> u;
    public final loe<Object> v;
    public final rqh<Object> w;
    public final loe<Object> x;
    public final rqh<Object> y;
    public final loe<Object> z;

    public static class UnknownTypeException extends RuntimeException {
        private static final long serialVersionUID = 1;

        public UnknownTypeException(String str) {
            super(str);
        }
    }

    public class a implements rqh<Collection<Object>> {
        public a() {
        }
    }

    public class a0 extends a.g {
        public a0(IdStrategy idStrategy, i.b bVar) {
            super(idStrategy, bVar);
        }
    }

    public class b extends loe<Collection<Object>> {
        public b(rqh rqhVar) {
            super(rqhVar);
        }
    }

    public class b0 extends a.f {
        public b0(IdStrategy idStrategy, i.b bVar) {
            super(idStrategy, bVar);
        }
    }

    public class c implements rqh<Object> {
        public c() {
        }
    }

    public class c0 extends a.c {
        public c0(IdStrategy idStrategy, i.b bVar) {
            super(idStrategy, bVar);
        }
    }

    public class d extends loe<Object> {
        public d(rqh rqhVar) {
            super(rqhVar);
        }
    }

    public class d0 extends a.d {
        public d0(IdStrategy idStrategy, i.b bVar) {
            super(idStrategy, bVar);
        }
    }

    public class e implements rqh<Map<Object, Object>> {
        public e() {
        }
    }

    public class e0 extends a.i {
        public e0(IdStrategy idStrategy, i.b bVar) {
            super(idStrategy, bVar);
        }
    }

    public class f extends loe<Map<Object, Object>> {
        public f(rqh rqhVar) {
            super(rqhVar);
        }
    }

    public class f0 extends f3d {
        public f0(IdStrategy idStrategy) {
            super(idStrategy);
        }
    }

    public class g implements rqh<Map.Entry<Object, Object>> {
        public g() {
        }
    }

    public class g0 extends j73 {
        public g0(IdStrategy idStrategy) {
            super(idStrategy);
        }
    }

    public class h extends loe<Map.Entry<Object, Object>> {
        public h(rqh rqhVar) {
            super(rqhVar);
        }
    }

    public class h0 extends xqe {
        public h0(IdStrategy idStrategy) {
            super(idStrategy);
        }
    }

    public class i implements rqh<Object> {
        public i() {
        }
    }

    public class i0 extends bre {
        public i0(IdStrategy idStrategy) {
            super(idStrategy);
        }
    }

    public class j extends loe<Object> {
        public j(rqh rqhVar) {
            super(rqhVar);
        }
    }

    public class j0 extends io.protostuff.runtime.f {
        public j0(IdStrategy idStrategy) {
            super(idStrategy);
        }
    }

    public class k extends ao5 {
        public k(IdStrategy idStrategy) {
            super(idStrategy);
        }
    }

    public class k0 implements rqh<Object> {
        public k0() {
        }
    }

    public class l implements rqh<Object> {
        public l() {
        }
    }

    public class l0 extends loe<Object> {
        public l0(rqh rqhVar) {
            super(rqhVar);
        }
    }

    public class m extends loe<Object> {
        public m(rqh rqhVar) {
            super(rqhVar);
        }
    }

    public interface m0 {
        void a();

        IdStrategy create();
    }

    public class n implements rqh<Object> {
        public n() {
        }
    }

    public class o extends loe<Object> {
        public o(rqh rqhVar) {
            super(rqhVar);
        }
    }

    public class p implements rqh<Object> {
        public p() {
        }
    }

    public class q extends loe<Object> {
        public q(rqh rqhVar) {
            super(rqhVar);
        }
    }

    public class r extends a.e {
        public r(IdStrategy idStrategy, i.b bVar, boolean z) {
            super(idStrategy, bVar, z);
        }
    }

    public class s extends a.h {
        public s(IdStrategy idStrategy, i.b bVar, boolean z) {
            super(idStrategy, bVar, z);
        }
    }

    public class t extends a.q {
        public t(IdStrategy idStrategy, i.b bVar, boolean z) {
            super(idStrategy, bVar, z);
        }
    }

    public class u extends a.n {
        public u(IdStrategy idStrategy, i.b bVar, boolean z) {
            super(idStrategy, bVar, z);
        }
    }

    public class v extends gn0 {
        public v(IdStrategy idStrategy) {
            super(idStrategy);
        }
    }

    public class w extends a.o {
        public w(IdStrategy idStrategy, i.b bVar, boolean z) {
            super(idStrategy, bVar, z);
        }
    }

    public class x extends a.m {
        public x(IdStrategy idStrategy, i.b bVar, boolean z) {
            super(idStrategy, bVar, z);
        }
    }

    public class y extends a.k {
        public y(IdStrategy idStrategy, i.b bVar, boolean z) {
            super(idStrategy, bVar, z);
        }
    }

    public class z extends a.r {
        public z(IdStrategy idStrategy, i.b bVar) {
            super(idStrategy, bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean z2 = io.protostuff.runtime.j.a;
        boolean z3 = z2;
        if (io.protostuff.runtime.j.b) {
            z3 = (z2 ? 1 : 0) | 2;
        }
        boolean z4 = z3;
        if (io.protostuff.runtime.j.c) {
            z4 = (z3 ? 1 : 0) | 4;
        }
        boolean z5 = z4;
        if (io.protostuff.runtime.j.d) {
            z5 = (z4 ? 1 : 0) | '\b';
        }
        boolean z6 = z5;
        if (io.protostuff.runtime.j.e) {
            z6 = (z5 ? 1 : 0) | 16;
        }
        boolean z7 = z6;
        if (io.protostuff.runtime.j.f) {
            z7 = (z6 ? 1 : 0) | ' ';
        }
        boolean z8 = z7;
        if (io.protostuff.runtime.j.g) {
            z8 = (z7 ? 1 : 0) | '@';
        }
        boolean z9 = z8;
        if (io.protostuff.runtime.j.h) {
            z9 = (z8 ? 1 : 0) | 128;
        }
        int i2 = z9;
        if (io.protostuff.runtime.j.i) {
            i2 = (z9 ? 1 : 0) | 256;
        }
        d0 = i2;
    }

    public IdStrategy(int i2, IdStrategy idStrategy, int i3) {
        if (idStrategy != null) {
            if (i3 <= 0 || ((i3 - 1) & i3) != 0) {
                throw new RuntimeException("The groupId must be a power of two (1,2,4,8,etc).");
            }
        } else if (i3 != 0) {
            throw new RuntimeException("An IdStrategy without a primaryGroup (standalone) must have a groupId of zero.");
        }
        this.a = i2;
        this.b = idStrategy;
        this.c = i3;
        this.d = new k(this);
        this.e = new v(this);
        this.f = new f0(this);
        this.g = new g0(this);
        this.h = new h0(this);
        this.i = new i0(this);
        this.j = new j0(this);
        k0 k0Var = new k0();
        this.k = k0Var;
        this.l = new l0(k0Var);
        a aVar = new a();
        this.m = aVar;
        this.n = new b(aVar);
        c cVar = new c();
        this.o = cVar;
        this.p = new d(cVar);
        e eVar = new e();
        this.q = eVar;
        this.r = new f(eVar);
        g gVar = new g();
        this.s = gVar;
        this.t = new h(gVar);
        i iVar = new i();
        this.u = iVar;
        this.v = new j(iVar);
        l lVar = new l();
        this.w = lVar;
        this.x = new m(lVar);
        n nVar = new n();
        this.y = nVar;
        this.z = new o(nVar);
        p pVar = new p();
        this.A = pVar;
        this.B = new q(pVar);
        this.C = new a.e(this, null, true);
        this.D = new a.e(this, null, false);
        this.E = new r(this, null, false);
        this.F = new a.h(this, null, true);
        this.G = new a.h(this, null, false);
        this.H = new s(this, null, false);
        this.I = new a.q(this, null, true);
        this.J = new a.q(this, null, false);
        this.K = new t(this, null, false);
        this.L = new a.n(this, null, true);
        this.M = new a.n(this, null, false);
        this.N = new u(this, null, false);
        this.O = new a.o(this, null, true);
        this.P = new a.o(this, null, false);
        this.Q = new w(this, null, false);
        this.R = new a.m(this, null, true);
        this.S = new a.m(this, null, false);
        this.T = new x(this, null, false);
        this.U = new a.k(this, null, true);
        this.V = new a.k(this, null, false);
        this.W = new y(this, null, false);
        this.X = new z(this, null);
        this.Y = new a0(this, null);
        this.Z = new b0(this, null);
        this.a0 = new c0(this, null);
        this.b0 = new d0(this, null);
        this.c0 = new e0(this, null);
    }

    public abstract <T> io.protostuff.runtime.d<T> a(Class<? super T> cls);

    public abstract io.protostuff.runtime.c<? extends Enum<?>> b(Class<?> cls);

    public abstract <T> io.protostuff.runtime.e<T> c(Class<T> cls, boolean z2);

    public abstract boolean d(Class<?> cls);

    public abstract boolean e(Class<?> cls);
}
