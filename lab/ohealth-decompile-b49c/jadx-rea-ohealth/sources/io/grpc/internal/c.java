package io.grpc.internal;

import androidx.media3.common.C;
import com.oplus.aiunit.vision.jq3;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.lx3;
import com.oplus.aiunit.vision.mfa;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.oo2;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.ro2;
import io.grpc.ChannelLogger;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.f;
import io.grpc.internal.t;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class c implements f {
    public final f i;
    public final oo2 j;
    public final Executor k;

    public class a extends n {
        public final lx3 a;
        public final String b;
        public volatile Status d;
        public Status e;
        public Status f;
        public final AtomicInteger c = new AtomicInteger(C.RATE_UNSET_INT);
        public final t.a g = new C0613a();

        /* renamed from: io.grpc.internal.c$a$a, reason: collision with other inner class name */
        public class C0613a implements t.a {
            public C0613a() {
            }

            @Override // io.grpc.internal.t.a
            public void onComplete() {
                if (a.this.c.decrementAndGet() == 0) {
                    a.this.i();
                }
            }
        }

        public class b extends oo2.b {
            public final /* synthetic */ MethodDescriptor a;
            public final /* synthetic */ ro2 b;

            public b(MethodDescriptor methodDescriptor, ro2 ro2Var) {
                this.a = methodDescriptor;
                this.b = ro2Var;
            }
        }

        public a(lx3 lx3Var, String str) {
            this.a = (lx3) jse.t(lx3Var, "delegate");
            this.b = (String) jse.t(str, "authority");
        }

        @Override // io.grpc.internal.n
        public lx3 a() {
            return this.a;
        }

        @Override // io.grpc.internal.n, io.grpc.internal.s
        public void e(Status status) {
            jse.t(status, "status");
            synchronized (this) {
                try {
                    if (this.c.get() < 0) {
                        this.d = status;
                        this.c.addAndGet(Integer.MAX_VALUE);
                    } else if (this.f != null) {
                        return;
                    }
                    if (this.c.get() != 0) {
                        this.f = status;
                    } else {
                        super.e(status);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.aiunit.vision.oo2] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        @Override // io.grpc.internal.n, com.oplus.aiunit.vision.t93
        public o93 f(MethodDescriptor<?, ?> methodDescriptor, io.grpc.g gVar, ro2 ro2Var, p93[] p93VarArr) {
            mfa jq3Var;
            oo2 oo2VarC = ro2Var.c();
            if (oo2VarC == null) {
                jq3Var = c.this.j;
            } else {
                jq3Var = oo2VarC;
                if (c.this.j != null) {
                    jq3Var = new jq3(c.this.j, oo2VarC);
                }
            }
            if (jq3Var == 0) {
                return this.c.get() >= 0 ? new k(this.d, p93VarArr) : this.a.f(methodDescriptor, gVar, ro2Var, p93VarArr);
            }
            t tVar = new t(this.a, methodDescriptor, gVar, ro2Var, this.g, p93VarArr);
            if (this.c.incrementAndGet() > 0) {
                this.g.onComplete();
                return new k(this.d, p93VarArr);
            }
            try {
                jq3Var.a(new b(methodDescriptor, ro2Var), ((jq3Var instanceof mfa) && jq3Var.a() && ro2Var.e() != null) ? ro2Var.e() : c.this.k, tVar);
            } catch (Throwable th) {
                tVar.a(Status.m.r("Credentials should use fail() instead of throwing exceptions").q(th));
            }
            return tVar.c();
        }

        @Override // io.grpc.internal.n, io.grpc.internal.s
        public void g(Status status) {
            jse.t(status, "status");
            synchronized (this) {
                try {
                    if (this.c.get() < 0) {
                        this.d = status;
                        this.c.addAndGet(Integer.MAX_VALUE);
                        if (this.c.get() != 0) {
                            this.e = status;
                        } else {
                            super.g(status);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void i() {
            synchronized (this) {
                try {
                    if (this.c.get() != 0) {
                        return;
                    }
                    Status status = this.e;
                    Status status2 = this.f;
                    this.e = null;
                    this.f = null;
                    if (status != null) {
                        super.g(status);
                    }
                    if (status2 != null) {
                        super.e(status2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public c(f fVar, oo2 oo2Var, Executor executor) {
        this.i = (f) jse.t(fVar, "delegate");
        this.j = oo2Var;
        this.k = (Executor) jse.t(executor, "appExecutor");
    }

    @Override // io.grpc.internal.f
    public Collection<Class<? extends SocketAddress>> H() {
        return this.i.H();
    }

    @Override // io.grpc.internal.f, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.i.close();
    }

    @Override // io.grpc.internal.f
    public ScheduledExecutorService o() {
        return this.i.o();
    }

    @Override // io.grpc.internal.f
    public lx3 y(SocketAddress socketAddress, f.a aVar, ChannelLogger channelLogger) {
        return new a(this.i.y(socketAddress, aVar, channelLogger), aVar.a());
    }
}
