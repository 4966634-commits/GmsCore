package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.GdxRuntimeException;
import java.lang.reflect.GenericDeclaration;

/* loaded from: classes9.dex */
public class so0 implements tp0<Void> {
    public to0 a;
    public final oo0 b;
    public final qo0 c;
    public final ip0 d;
    public final long e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile bn0<oo0> h;
    public volatile qp0<Void> i;
    public volatile qp0<Void> j;
    public volatile Object k;
    public volatile boolean l;

    public so0(to0 to0Var, oo0 oo0Var, qo0 qo0Var, ip0 ip0Var) {
        this.a = to0Var;
        this.b = oo0Var;
        this.c = qo0Var;
        this.d = ip0Var;
        this.e = to0Var.u.d() == 3 ? cgn.b() : 0L;
    }

    @Override // com.oplus.aiunit.vision.tp0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void call() throws Exception {
        if (this.l) {
            return null;
        }
        vp0 vp0Var = (vp0) this.c;
        if (this.g) {
            to0 to0Var = this.a;
            oo0 oo0Var = this.b;
            vp0Var.c(to0Var, oo0Var.a, e(this.c, oo0Var), this.b.c);
            this.f = true;
        } else {
            oo0 oo0Var2 = this.b;
            this.h = vp0Var.a(oo0Var2.a, e(this.c, oo0Var2), this.b.c);
            if (this.h != null) {
                d(this.h);
                this.a.z(this.b.a, this.h);
            } else {
                to0 to0Var2 = this.a;
                oo0 oo0Var3 = this.b;
                vp0Var.c(to0Var2, oo0Var3.a, e(this.c, oo0Var3), this.b.c);
                this.f = true;
            }
        }
        return null;
    }

    public final void b() {
        vp0 vp0Var = (vp0) this.c;
        if (!this.g) {
            if (this.i == null) {
                this.i = this.d.b(this);
                return;
            }
            if (this.i.b()) {
                try {
                    this.i.a();
                    this.g = true;
                    if (this.f) {
                        to0 to0Var = this.a;
                        oo0 oo0Var = this.b;
                        this.k = vp0Var.d(to0Var, oo0Var.a, e(this.c, oo0Var), this.b.c);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    throw new GdxRuntimeException("Couldn't load dependencies of asset: " + this.b.a, e);
                }
            }
            return;
        }
        if (this.j == null && !this.f) {
            this.j = this.d.b(this);
            return;
        }
        if (this.f) {
            to0 to0Var2 = this.a;
            oo0 oo0Var2 = this.b;
            this.k = vp0Var.d(to0Var2, oo0Var2.a, e(this.c, oo0Var2), this.b.c);
        } else if (this.j.b()) {
            try {
                this.j.a();
                to0 to0Var3 = this.a;
                oo0 oo0Var3 = this.b;
                this.k = vp0Var.d(to0Var3, oo0Var3.a, e(this.c, oo0Var3), this.b.c);
            } catch (Exception e2) {
                throw new GdxRuntimeException("Couldn't load asset: " + this.b.a, e2);
            }
        }
    }

    public final void c() {
        aim aimVar = (aim) this.c;
        if (this.g) {
            to0 to0Var = this.a;
            oo0 oo0Var = this.b;
            this.k = aimVar.c(to0Var, oo0Var.a, e(this.c, oo0Var), this.b.c);
            return;
        }
        this.g = true;
        oo0 oo0Var2 = this.b;
        this.h = aimVar.a(oo0Var2.a, e(this.c, oo0Var2), this.b.c);
        if (this.h != null) {
            d(this.h);
            this.a.z(this.b.a, this.h);
        } else {
            to0 to0Var2 = this.a;
            oo0 oo0Var3 = this.b;
            this.k = aimVar.c(to0Var2, oo0Var3.a, e(this.c, oo0Var3), this.b.c);
        }
    }

    public final void d(bn0<oo0> bn0Var) {
        boolean z = bn0Var.k;
        bn0Var.k = true;
        for (int i = 0; i < bn0Var.j; i++) {
            String str = bn0Var.get(i).a;
            GenericDeclaration genericDeclaration = bn0Var.get(i).b;
            for (int i2 = bn0Var.j - 1; i2 > i; i2--) {
                if (genericDeclaration == bn0Var.get(i2).b && str.equals(bn0Var.get(i2).a)) {
                    bn0Var.i(i2);
                }
            }
        }
        bn0Var.k = z;
    }

    public final rm7 e(qo0 qo0Var, oo0 oo0Var) {
        if (oo0Var.d == null) {
            oo0Var.d = qo0Var.b(oo0Var.a);
        }
        return oo0Var.d;
    }

    public void f() {
        qo0 qo0Var = this.c;
        if (qo0Var instanceof vp0) {
            to0 to0Var = this.a;
            oo0 oo0Var = this.b;
            ((vp0) qo0Var).e(to0Var, oo0Var.a, e(qo0Var, oo0Var), this.b.c);
        }
    }

    public boolean g() {
        if (this.c instanceof aim) {
            c();
        } else {
            b();
        }
        return this.k != null;
    }
}
