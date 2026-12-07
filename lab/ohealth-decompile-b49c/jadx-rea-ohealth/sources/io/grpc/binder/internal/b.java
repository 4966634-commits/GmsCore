package io.grpc.binder.internal;

import android.content.Context;
import android.os.UserHandle;
import androidx.core.content.ContextCompat;
import com.oplus.aiunit.vision.avh;
import com.oplus.aiunit.vision.bl1;
import com.oplus.aiunit.vision.hcd;
import com.oplus.aiunit.vision.jl1;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.w5a;
import com.oplus.aiunit.vision.zuh;
import io.grpc.ChannelLogger;
import io.grpc.binder.AndroidComponentAddress;
import io.grpc.binder.internal.BinderTransport;
import io.grpc.binder.internal.e;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.c0;
import io.grpc.internal.f;
import io.grpc.internal.q;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes12.dex */
public final class b implements io.grpc.internal.f {
    public final Context i;
    public final jl1 j;
    public final Executor k;
    public final hcd<ScheduledExecutorService> l;
    public final hcd<? extends Executor> m;
    public final avh n;
    public final UserHandle o;
    public final bl1 p;
    public final w5a q;
    public final e.a r;
    public final long s;
    public ScheduledExecutorService t;
    public Executor u;
    public boolean v;

    /* renamed from: io.grpc.binder.internal.b$b, reason: collision with other inner class name */
    public static final class C0610b implements q.c {
        public Context a;
        public hcd<? extends Executor> b;
        public Executor d;
        public UserHandle g;
        public jl1 c = jl1.a();
        public hcd<ScheduledExecutorService> e = c0.c(GrpcUtil.v);
        public avh f = zuh.b();
        public bl1 h = bl1.b;
        public w5a i = w5a.d;
        public e.a j = e.c;
        public long k = 60000;

        @Override // io.grpc.internal.q.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public C0610b c(jl1 jl1Var) {
            this.c = (jl1) jse.t(jl1Var, "channelCredentials");
            return this;
        }

        public C0610b d(hcd<? extends Executor> hcdVar) {
            this.b = (hcd) jse.t(hcdVar, "offloadExecutorPool");
            return this;
        }

        public C0610b e(avh avhVar) {
            this.f = (avh) jse.t(avhVar, "securityPolicy");
            return this;
        }

        public C0610b f(Context context) {
            this.a = (Context) jse.s(context);
            return this;
        }
    }

    @Override // io.grpc.internal.f
    public Collection<Class<? extends SocketAddress>> H() {
        return Collections.singleton(AndroidComponentAddress.class);
    }

    @Override // io.grpc.internal.f, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.v = true;
        this.t = this.l.b(this.t);
        this.u = this.m.b(this.u);
    }

    @Override // io.grpc.internal.f
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public BinderTransport.b y(SocketAddress socketAddress, f.a aVar, ChannelLogger channelLogger) {
        if (this.v) {
            throw new IllegalStateException("The transport factory is closed.");
        }
        return new BinderTransport.b(this, (AndroidComponentAddress) socketAddress, aVar);
    }

    @Override // io.grpc.internal.f
    public ScheduledExecutorService o() {
        return this.t;
    }

    public b(C0610b c0610b) {
        Context context = (Context) jse.s(c0610b.a);
        this.i = context;
        this.j = (jl1) jse.s(c0610b.c);
        Executor executor = c0610b.d;
        this.k = executor == null ? ContextCompat.getMainExecutor(context) : executor;
        hcd<ScheduledExecutorService> hcdVar = (hcd) jse.s(c0610b.e);
        this.l = hcdVar;
        hcd<? extends Executor> hcdVar2 = (hcd) jse.s(c0610b.b);
        this.m = hcdVar2;
        this.n = (avh) jse.s(c0610b.f);
        this.o = c0610b.g;
        this.p = (bl1) jse.s(c0610b.h);
        this.q = (w5a) jse.s(c0610b.i);
        this.r = (e.a) jse.s(c0610b.j);
        this.s = c0610b.k;
        this.t = hcdVar.a();
        this.u = hcdVar2.a();
    }
}
