package com.oplus.aiunit.vision;

import com.heytap.log.core.LoganModel;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class q0b implements ss9 {
    public us9 a;
    public final com.heytap.log.a b;
    public final AtomicBoolean c = new AtomicBoolean(false);

    public q0b(com.heytap.log.a aVar) {
        this.b = aVar;
        this.a = new dpc(aVar);
    }

    @Override // com.oplus.aiunit.vision.ss9
    public void a(String str, String str2, byte b, int i) {
        e();
        us9 us9Var = this.a;
        if (us9Var != null) {
            us9Var.a(str, str2, b, i);
        }
    }

    @Override // com.oplus.aiunit.vision.ss9
    public void b() {
        e();
        us9 us9Var = this.a;
        if (us9Var != null) {
            us9Var.b();
        }
    }

    @Override // com.oplus.aiunit.vision.ss9
    public void c(b92 b92Var) {
        if (b92Var == null) {
            return;
        }
        e();
        us9 us9Var = this.a;
        if (us9Var != null) {
            us9Var.c(b92Var);
        }
    }

    @Override // com.oplus.aiunit.vision.ss9
    public long d() {
        e();
        us9 us9Var = this.a;
        if (us9Var != null) {
            return us9Var.d();
        }
        return 0L;
    }

    public void e() {
        if (this.c.get()) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.c.get()) {
                    this.a.e(this.b.l());
                    this.c.set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        flush(null);
    }

    @Override // com.oplus.aiunit.vision.ss9
    public void flush(LoganModel.a aVar) {
        e();
        us9 us9Var = this.a;
        if (us9Var != null) {
            us9Var.flush(aVar);
        }
    }
}
