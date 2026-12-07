package com.oplus.aiunit.vision;

import io.grpc.Status;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class z6l {
    public static final z6l c = new z6l(new wgl[0]);
    public final wgl[] a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public z6l(wgl[] wglVarArr) {
        this.a = wglVarArr;
    }

    public static z6l h(p93[] p93VarArr, fr0 fr0Var, io.grpc.g gVar) {
        z6l z6lVar = new z6l(p93VarArr);
        for (p93 p93Var : p93VarArr) {
            p93Var.o(fr0Var, gVar);
        }
        return z6lVar;
    }

    public void a(io.grpc.g gVar) {
        for (wgl wglVar : this.a) {
            ((p93) wglVar).l(gVar);
        }
    }

    public void b(io.grpc.g gVar) {
        for (wgl wglVar : this.a) {
            ((p93) wglVar).m(gVar);
        }
    }

    public void c() {
        for (wgl wglVar : this.a) {
            ((p93) wglVar).n();
        }
    }

    public void d(int i) {
        for (wgl wglVar : this.a) {
            wglVar.a(i);
        }
    }

    public void e(int i, long j, long j2) {
        for (wgl wglVar : this.a) {
            wglVar.b(i, j, j2);
        }
    }

    public void f(long j) {
        for (wgl wglVar : this.a) {
            wglVar.c(j);
        }
    }

    public void g(long j) {
        for (wgl wglVar : this.a) {
            wglVar.d(j);
        }
    }

    public void i(int i) {
        for (wgl wglVar : this.a) {
            wglVar.e(i);
        }
    }

    public void j(int i, long j, long j2) {
        for (wgl wglVar : this.a) {
            wglVar.f(i, j, j2);
        }
    }

    public void k(long j) {
        for (wgl wglVar : this.a) {
            wglVar.g(j);
        }
    }

    public void l(long j) {
        for (wgl wglVar : this.a) {
            wglVar.h(j);
        }
    }

    public void m(Status status) {
        if (this.b.compareAndSet(false, true)) {
            for (wgl wglVar : this.a) {
                wglVar.i(status);
            }
        }
    }
}
