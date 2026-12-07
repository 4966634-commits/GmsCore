package io.grpc.internal;

import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.oo2;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.t93;
import io.grpc.Context;
import io.grpc.MethodDescriptor;
import io.grpc.Status;

/* loaded from: classes12.dex */
public final class t extends oo2.a {
    public final t93 a;
    public final MethodDescriptor<?, ?> b;
    public final io.grpc.g c;
    public final ro2 d;
    public final a f;
    public final p93[] g;
    public o93 i;
    public boolean j;
    public h k;
    public final Object h = new Object();
    public final Context e = Context.e();

    public interface a {
        void onComplete();
    }

    public t(t93 t93Var, MethodDescriptor<?, ?> methodDescriptor, io.grpc.g gVar, ro2 ro2Var, a aVar, p93[] p93VarArr) {
        this.a = t93Var;
        this.b = methodDescriptor;
        this.c = gVar;
        this.d = ro2Var;
        this.f = aVar;
        this.g = p93VarArr;
    }

    public void a(Status status) {
        jse.e(!status.p(), "Cannot fail with OK status");
        jse.z(!this.j, "apply() or fail() already called");
        b(new k(GrpcUtil.h(status), this.g));
    }

    public final void b(o93 o93Var) {
        boolean z;
        jse.z(!this.j, "already finalized");
        this.j = true;
        synchronized (this.h) {
            try {
                if (this.i == null) {
                    this.i = o93Var;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.f.onComplete();
            return;
        }
        jse.z(this.k != null, "delayedStream is null");
        Runnable runnableV = this.k.v(o93Var);
        if (runnableV != null) {
            runnableV.run();
        }
        this.f.onComplete();
    }

    public o93 c() {
        synchronized (this.h) {
            try {
                o93 o93Var = this.i;
                if (o93Var != null) {
                    return o93Var;
                }
                h hVar = new h();
                this.k = hVar;
                this.i = hVar;
                return hVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
