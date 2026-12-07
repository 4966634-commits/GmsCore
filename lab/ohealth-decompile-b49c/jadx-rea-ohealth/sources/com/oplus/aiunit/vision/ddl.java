package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes7.dex */
public class ddl {
    public static volatile ddl e;
    public yd5 a;
    public m0f b;
    public boolean c = false;
    public boolean d = false;

    public ddl(Context context) {
        this.a = new yd5(context);
        i(hnh.l().h("open_phone_step_counter", true));
    }

    public static synchronized ddl c(Context context) {
        try {
            if (e == null) {
                e = new ddl(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public int a() {
        return (int) pve.b(jf8.a());
    }

    public yd5 b() {
        return this.a;
    }

    public m0f d() {
        return this.b;
    }

    public final int e() {
        if (this.a.G()) {
            return -1;
        }
        m0f m0fVar = this.b;
        if (m0fVar == null) {
            return 0;
        }
        return m0fVar.k();
    }

    public void f(int i, long j) {
        int iE = e();
        if (!this.d) {
            m0f m0fVar = this.b;
            if (m0fVar != null) {
                m0fVar.c(i, iE, j);
                return;
            }
            return;
        }
        m0f m0fVar2 = this.b;
        if (m0fVar2 != null) {
            m0fVar2.c(i, iE, j);
        } else if (this.c) {
            this.a.Y(i);
        } else {
            this.a.U(i, iE);
        }
    }

    public void g() {
        this.a.J();
        m0f m0fVar = this.b;
        if (m0fVar != null) {
            m0fVar.s();
        }
        this.a.U(0, e());
        this.a.Y(0);
    }

    public void h(boolean z) {
        this.c = z;
    }

    public void i(boolean z) {
        this.d = z;
    }

    public void j(m0f m0fVar) {
        this.b = m0fVar;
    }
}
