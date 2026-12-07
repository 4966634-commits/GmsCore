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
public final class d implements o93 {
    public final Inbound.b a;
    public final Outbound.b b;
    public final fr0 c;

    public d(Inbound.b bVar, Outbound.b bVar2, fr0 fr0Var) {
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
        try {
            synchronized (this.b) {
                this.b.a(inputStream);
                this.b.l();
            }
        } catch (StatusException e) {
            synchronized (this.a) {
                this.a.d(e.getStatus());
            }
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
                this.b.q();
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
        synchronized (this.b) {
            this.b.s(k75Var);
        }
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
        try {
            synchronized (this.b) {
                this.b.h();
                this.b.l();
            }
        } catch (StatusException e) {
            synchronized (this.a) {
                this.a.d(e.getStatus());
            }
        }
    }

    public final String toString() {
        return "MultiMessageClientStream[" + this.a + "/" + this.b + "]";
    }
}
