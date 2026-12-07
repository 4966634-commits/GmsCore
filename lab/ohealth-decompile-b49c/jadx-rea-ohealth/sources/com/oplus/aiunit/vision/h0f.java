package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.zsn;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;

/* loaded from: classes12.dex */
public class h0f {
    public final ModuleInfo a;
    public c45 b;
    public c45 c;
    public xq9 d;
    public zsn.a e = new a();
    public pq9 f = new b();
    public uq9 g = new c();

    public class a implements zsn.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zsn.a
        public void a(@NonNull ModuleInfo moduleInfo, ysn ysnVar) {
            if (h0f.this.a.equals(moduleInfo)) {
                h0f.this.j(ysnVar);
            }
        }
    }

    public class b implements pq9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.pq9
        public void a(int i, kz0 kz0Var) {
            if (h0f.this.d == null) {
                r6p.b("Processor", "onDataPacked: mDataWrapperCallback is null");
            } else if (i == 1) {
                h0f.this.d.b(h0f.this.a, kz0Var);
            } else if (i == 2) {
                h0f.this.d.d(h0f.this.a, kz0Var);
            }
        }
    }

    public class c implements uq9 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.uq9
        public void a(int i, byte[] bArr, wo2<Void> wo2Var) {
            if (h0f.this.d == null) {
                r6p.b("Processor", "onDataUnPacked: mDataWrapperCallback is null");
            } else if (i == 1) {
                h0f.this.d.a(h0f.this.a, bArr, wo2Var);
            } else if (i == 2) {
                h0f.this.d.c(h0f.this.a, bArr, wo2Var);
            }
        }
    }

    public h0f(@NonNull ModuleInfo moduleInfo) {
        this.a = moduleInfo;
        d();
        e();
        j(zsn.e().b(moduleInfo));
        zsn.e().g(moduleInfo, this.e);
    }

    public final void d() {
        c45 c45Var = new c45(1);
        this.c = c45Var;
        c45Var.v(this.g);
        this.c.u(this.f);
    }

    public final void e() {
        c45 c45Var = new c45(2);
        this.b = c45Var;
        c45Var.v(this.g);
        this.b.u(this.f);
    }

    public void f(int i, byte[] bArr) {
        if (i == 1) {
            this.c.q(bArr);
        } else {
            if (i != 2) {
                return;
            }
            this.b.q(bArr);
        }
    }

    public void g() {
        r6p.a("Processor", "release");
        this.b.r();
        this.c.r();
        zsn.e().j(this.a);
    }

    public void h(xq9 xq9Var) {
        this.d = xq9Var;
    }

    public boolean i(int i, kz0 kz0Var) {
        if (i == 1) {
            this.c.x(kz0Var);
            return true;
        }
        if (i != 2) {
            return false;
        }
        this.b.x(kz0Var);
        return true;
    }

    public final void j(ysn ysnVar) {
        c45 c45Var = this.b;
        if (c45Var != null) {
            c45Var.y(ysnVar);
        }
        c45 c45Var2 = this.c;
        if (c45Var2 != null) {
            c45Var2.y(ysnVar);
        }
    }
}
