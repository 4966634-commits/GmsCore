package io.grpc.binder.internal;

import android.os.Parcel;
import com.oplus.aiunit.vision.a8e;
import com.oplus.aiunit.vision.b8e;
import com.oplus.aiunit.vision.ho1;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.k75;
import com.oplus.aiunit.vision.rsn;
import com.oplus.aiunit.vision.w7c;
import com.oplus.aiunit.vision.z6l;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.g;
import io.grpc.internal.GrpcUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public abstract class Outbound {
    public final BinderTransport a;
    public final int b;
    public final z6l c;
    public State d;
    public boolean e;
    public InputStream f;
    public Queue<InputStream> g;
    public boolean h;
    public int i;
    public int j;
    public int k;

    public enum State {
        INITIAL,
        PREFIX_SENT,
        ALL_MESSAGES_SENT,
        SUFFIX_SENT,
        CLOSED
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.values().length];
            a = iArr;
            try {
                iArr[State.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[State.PREFIX_SENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[State.ALL_MESSAGES_SENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[State.SUFFIX_SENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[State.CLOSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class b extends Outbound {
        public final MethodDescriptor<?, ?> l;
        public final io.grpc.g m;
        public final z6l n;

        public b(BinderTransport binderTransport, int i, MethodDescriptor<?, ?> methodDescriptor, io.grpc.g gVar, z6l z6lVar) {
            super(binderTransport, i, z6lVar, null);
            this.l = methodDescriptor;
            this.m = gVar;
            this.n = z6lVar;
        }

        @Override // io.grpc.binder.internal.Outbound
        public int o(Parcel parcel) throws StatusException, IOException {
            parcel.writeString(this.l.c());
            w7c.c(parcel, this.m);
            this.n.c();
            return this.l.e().serverSendsOneMessage() ? 16 : 0;
        }

        @Override // io.grpc.binder.internal.Outbound
        public int p(Parcel parcel) throws IOException {
            return 0;
        }

        public void q() throws StatusException {
            i();
            l();
        }

        public void r(InputStream inputStream) throws StatusException {
            if (inputStream != null) {
                a(inputStream);
            }
            i();
            l();
        }

        public void s(k75 k75Var) {
            io.grpc.g gVar = this.m;
            g.AbstractC0611g<Long> abstractC0611g = GrpcUtil.d;
            gVar.e(abstractC0611g);
            this.m.o(abstractC0611g, Long.valueOf(Math.max(0L, k75Var.n(TimeUnit.NANOSECONDS))));
        }
    }

    public /* synthetic */ Outbound(BinderTransport binderTransport, int i, z6l z6lVar, a aVar) {
        this(binderTransport, i, z6lVar);
    }

    public static void c(State state, State state2) {
        int i = a.a[state2.ordinal()];
        if (i == 2) {
            jse.y(state == State.INITIAL);
            return;
        }
        if (i == 3) {
            jse.y(state == State.PREFIX_SENT);
        } else if (i == 4) {
            jse.y(state == State.ALL_MESSAGES_SENT);
        } else if (i != 5) {
            throw new AssertionError();
        }
    }

    public final void a(InputStream inputStream) throws StatusException {
        h();
        Queue<InputStream> queue = this.g;
        if (queue != null) {
            queue.add(inputStream);
        } else {
            if (this.f == null) {
                this.f = inputStream;
                return;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
            this.g = concurrentLinkedQueue;
            concurrentLinkedQueue.add(inputStream);
        }
    }

    public final boolean b() {
        int i = a.a[this.d.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 || !this.h) {
                    return false;
                }
            } else if (!f() && !this.h) {
                return false;
            }
        } else if (!this.e) {
            return false;
        }
        return e();
    }

    public final z6l d() {
        return this.c;
    }

    public final boolean e() {
        return this.a.t();
    }

    public final boolean f() {
        return this.g != null ? !r0.isEmpty() : this.f != null && this.j == 0;
    }

    public final void g(State state) {
        c(this.d, state);
        this.d = state;
    }

    public final void h() {
        this.e = true;
    }

    public final void i() {
        this.h = true;
    }

    public final void j() throws StatusException {
        l();
    }

    public final InputStream k() {
        if (this.j == 0) {
            return this.f;
        }
        Queue<InputStream> queue = this.g;
        if (queue != null) {
            return queue.peek();
        }
        return null;
    }

    public final void l() throws StatusException {
        while (b()) {
            try {
                m();
            } catch (StatusException e) {
                g(State.CLOSED);
                throw e;
            }
        }
    }

    public final void m() throws StatusException {
        try {
            a8e a8eVarV = a8e.v();
            try {
                int iO = 0;
                a8eVarV.h().writeInt(0);
                Parcel parcelH = a8eVarV.h();
                int i = this.i;
                this.i = i + 1;
                parcelH.writeInt(i);
                int i2 = a.a[this.d.ordinal()];
                if (i2 == 1) {
                    iO = 1 | o(a8eVarV.h());
                    g(State.PREFIX_SENT);
                    if (f() || this.h) {
                    }
                    rsn.a(a8eVarV.h(), iO);
                    int iDataSize = a8eVarV.h().dataSize();
                    this.a.C(this.b, a8eVarV);
                    long j = iDataSize;
                    this.c.l(j);
                    this.c.k(j);
                    a8eVarV.close();
                }
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new AssertionError();
                    }
                }
                iO = p(a8eVarV.h()) | iO | 4;
                g(State.SUFFIX_SENT);
                rsn.a(a8eVarV.h(), iO);
                int iDataSize2 = a8eVarV.h().dataSize();
                this.a.C(this.b, a8eVarV);
                long j2 = iDataSize2;
                this.c.l(j2);
                this.c.k(j2);
                a8eVarV.close();
                InputStream inputStreamK = k();
                if (inputStreamK != null) {
                    iO = n(a8eVarV.h(), inputStreamK) | iO | 2;
                } else {
                    jse.y(this.h);
                }
                if (this.h && !f()) {
                    g(State.ALL_MESSAGES_SENT);
                    iO = p(a8eVarV.h()) | iO | 4;
                    g(State.SUFFIX_SENT);
                }
                rsn.a(a8eVarV.h(), iO);
                int iDataSize22 = a8eVarV.h().dataSize();
                this.a.C(this.b, a8eVarV);
                long j22 = iDataSize22;
                this.c.l(j22);
                this.c.k(j22);
                a8eVarV.close();
            } finally {
            }
        } catch (IOException e) {
            throw Status.s.q(e).c();
        }
    }

    public final int n(Parcel parcel, InputStream inputStream) throws IOException {
        boolean z;
        int i;
        if (inputStream instanceof b8e) {
            this.k = ((b8e) inputStream).S(parcel);
            i = 64;
            z = false;
        } else {
            byte[] bArrA = ho1.a();
            try {
                int i2 = inputStream.read(bArrA);
                if (i2 <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(i2);
                    parcel.writeByteArray(bArrA, 0, i2);
                    this.k += i2;
                    if (i2 == bArrA.length) {
                        z = true;
                        i = 128;
                    }
                    ho1.c(bArrA);
                }
                i = 0;
                z = false;
                ho1.c(bArrA);
            } catch (Throwable th) {
                ho1.c(bArrA);
                throw th;
            }
        }
        if (!z) {
            inputStream.close();
            int i3 = this.j;
            this.j = i3 + 1;
            if (i3 > 0) {
                ((Queue) jse.s(this.g)).poll();
            }
            this.c.i(i3);
            z6l z6lVar = this.c;
            int i4 = this.k;
            z6lVar.j(i3, i4, i4);
            this.k = 0;
        }
        return i;
    }

    public abstract int o(Parcel parcel) throws StatusException, IOException;

    public abstract int p(Parcel parcel) throws StatusException, IOException;

    public synchronized String toString() {
        return getClass().getSimpleName() + "[S=" + this.d + "/NDM=" + this.j + "]";
    }

    public Outbound(BinderTransport binderTransport, int i, z6l z6lVar) {
        this.d = State.INITIAL;
        this.a = binderTransport;
        this.b = i;
        this.c = z6lVar;
    }
}
