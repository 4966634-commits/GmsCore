package io.grpc.binder.internal;

import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.k75;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.p8a;
import com.oplus.aiunit.vision.qq3;
import com.oplus.aiunit.vision.s85;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.binder.internal.Inbound;
import io.grpc.binder.internal.Outbound;
import io.grpc.internal.ClientStreamListener;
import java.io.InputStream;

/* loaded from: classes12.dex */
public final class g implements o93 {
    public final Inbound.b a;
    public final Outbound.b b;
    public final fr0 c;
    public InputStream d;
    public k75 e;

    public g(Inbound.b bVar, Outbound.b bVar2, fr0 fr0Var) {
        this.a = bVar;
        this.b = bVar2;
        this.c = fr0Var;
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void a(int i) {
        synchronized (this.a) {
            this.a.A(i);
        }
    }

    @Override // com.oplus.aiunit.vision.o93
    public void b(int i) {
    }

    @Override // com.oplus.aiunit.vision.o93
    public void c(int i) {
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void d(InputStream inputStream) {
        if (this.d == null) {
            this.d = inputStream;
            return;
        }
        synchronized (this.a) {
            this.a.d(Status.s.r("too many messages"));
        }
    }

    @Override // com.oplus.aiunit.vision.ogl
    public final void e(qq3 qq3Var) {
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void f() {
    }

    @Override // com.oplus.aiunit.vision.ogl
    public final void flush() {
    }

    @Override // com.oplus.aiunit.vision.o93
    public void g(boolean z) {
    }

    @Override // com.oplus.aiunit.vision.o93
    public void h(p8a p8aVar) {
    }

    @Override // com.oplus.aiunit.vision.o93
    public void i(Status status) {
        synchronized (this.a) {
            this.a.f(status);
        }
    }

    @Override // com.oplus.aiunit.vision.ogl
    public boolean isReady() {
        return this.b.e();
    }

    @Override // com.oplus.aiunit.vision.o93
    public void j() {
        try {
            synchronized (this.b) {
                try {
                    k75 k75Var = this.e;
                    if (k75Var != null) {
                        this.b.s(k75Var);
                    }
                    this.b.h();
                    this.b.r(this.d);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (StatusException e) {
            synchronized (this.a) {
                this.a.d(e.getStatus());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o93
    public void k(s85 s85Var) {
    }

    @Override // com.oplus.aiunit.vision.o93
    public void l(k75 k75Var) {
        this.e = k75Var;
    }

    @Override // com.oplus.aiunit.vision.o93
    public void m(String str) {
    }

    @Override // com.oplus.aiunit.vision.o93
    public void n(ClientStreamListener clientStreamListener) {
        synchronized (this.a) {
            this.a.r(this.b, clientStreamListener);
        }
        if (this.b.e()) {
            clientStreamListener.c();
        }
    }

    public final String toString() {
        return "SingleMessageClientStream[" + this.a + "/" + this.b + "]";
    }
}
