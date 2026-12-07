package io.grpc.binder.internal;

import android.content.Context;
import android.os.Binder;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import com.oplus.aiunit.vision.a8e;
import com.oplus.aiunit.vision.avh;
import com.oplus.aiunit.vision.b28;
import com.oplus.aiunit.vision.ba8;
import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.hcd;
import com.oplus.aiunit.vision.hk8;
import com.oplus.aiunit.vision.ik8;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.lfa;
import com.oplus.aiunit.vision.lx3;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.obo;
import com.oplus.aiunit.vision.ocn;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.rsn;
import com.oplus.aiunit.vision.sp0;
import com.oplus.aiunit.vision.w5a;
import com.oplus.aiunit.vision.z6l;
import io.grpc.MethodDescriptor;
import io.grpc.SecurityLevel;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.binder.AndroidComponentAddress;
import io.grpc.binder.internal.BinderTransport;
import io.grpc.binder.internal.Inbound;
import io.grpc.binder.internal.Outbound;
import io.grpc.binder.internal.a;
import io.grpc.binder.internal.c;
import io.grpc.binder.internal.e;
import io.grpc.binder.internal.f;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.f;
import io.grpc.internal.k;
import io.grpc.internal.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public abstract class BinderTransport implements c.a, IBinder.DeathRecipient {
    public static final Logger o = Logger.getLogger(BinderTransport.class.getName());
    public static final fr0.c<Integer> p = fr0.c.a("internal:remote-uid");
    public static final fr0.c<String> q = fr0.c.a("internal:server-authority");
    public static final fr0.c<w5a> r = fr0.c.a("internal:inbound-parcelable-policy");
    public final hcd<ScheduledExecutorService> a;
    public final ScheduledExecutorService b;
    public final lfa c;
    public final c d;
    public final ConcurrentHashMap<Integer, Inbound<?>> e;
    public final e.a f;
    public final LinkedHashSet<Integer> g;
    public fr0 h;
    public TransportState i;
    public Status j;
    public e k;
    public final b28 l;
    public final AtomicLong m;
    public long n;

    public enum TransportState {
        NOT_STARTED,
        SETUP,
        READY,
        SHUTDOWN,
        SHUTDOWN_TERMINATED
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TransportState.values().length];
            a = iArr;
            try {
                iArr[TransportState.SETUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TransportState.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TransportState.SHUTDOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TransportState.SHUTDOWN_TERMINATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b extends BinderTransport implements lx3, a.InterfaceC0609a {
        public int A;
        public ScheduledFuture<?> B;
        public final hcd<? extends Executor> s;
        public final Executor t;
        public final avh u;
        public final io.grpc.binder.internal.a v;
        public final AtomicInteger w;
        public final long x;
        public final f y;
        public s.a z;

        public class a implements ba8<Status> {
            public final /* synthetic */ IBinder a;

            public a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.oplus.aiunit.vision.ba8
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Status status) {
                b.this.Q(this.a, status);
            }

            @Override // com.oplus.aiunit.vision.ba8
            public void onFailure(Throwable th) {
                b.this.R(th);
            }
        }

        public b(io.grpc.binder.internal.b bVar, AndroidComponentAddress androidComponentAddress, f.a aVar) {
            super(bVar.l, O(aVar.b(), bVar.i, androidComponentAddress, bVar.q), bVar.r, P(bVar.i, androidComponentAddress), null);
            this.A = 1001;
            hcd<? extends Executor> hcdVar = bVar.m;
            this.s = hcdVar;
            this.u = bVar.n;
            this.t = hcdVar.a();
            this.x = bVar.s;
            this.w = new AtomicInteger();
            this.y = new f(ocn.b(), new f.a() { // from class: com.oplus.aiunit.vision.rl1
            });
            this.v = new ServiceBinding(bVar.k, bVar.i, bVar.j, androidComponentAddress.asBindIntent(), androidComponentAddress.getTargetUser() != null ? androidComponentAddress.getTargetUser() : bVar.o, bVar.p.b(), this);
        }

        public static /* synthetic */ void K(final b bVar) {
            synchronized (bVar) {
                try {
                    if (bVar.s(TransportState.NOT_STARTED)) {
                        bVar.E(TransportState.SETUP);
                        bVar.v.bind();
                        if (bVar.x >= 0) {
                            bVar.B = bVar.m().schedule(new Runnable() { // from class: com.oplus.aiunit.vision.sl1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.i.T();
                                }
                            }, bVar.x, TimeUnit.MILLISECONDS);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public static fr0 O(fr0 fr0Var, Context context, AndroidComponentAddress androidComponentAddress, w5a w5aVar) {
            return fr0.c().d(ik8.a, SecurityLevel.NONE).d(ik8.b, fr0Var).d(hk8.b, AndroidComponentAddress.forContext(context)).d(hk8.a, androidComponentAddress).d(BinderTransport.r, w5aVar).a();
        }

        public static lfa P(Context context, AndroidComponentAddress androidComponentAddress) {
            return lfa.a(b.class, context.getClass().getSimpleName() + "->" + androidComponentAddress);
        }

        public static o93 S(Status status, fr0 fr0Var, io.grpc.g gVar, p93[] p93VarArr) {
            z6l.h(p93VarArr, fr0Var, gVar).c();
            return new k(status, p93VarArr);
        }

        public static fr0 U(fr0 fr0Var, int i) {
            return fr0Var.d().d(BinderTransport.p, Integer.valueOf(i)).d(ik8.a, i == Process.myUid() ? SecurityLevel.PRIVACY_AND_INTEGRITY : SecurityLevel.INTEGRITY).a();
        }

        @Override // io.grpc.binder.internal.BinderTransport
        public void I(Inbound<?> inbound) {
            if (inbound.h() && this.w.decrementAndGet() == 0) {
                this.z.e(false);
            }
            super.I(inbound);
        }

        public final synchronized void Q(IBinder iBinder, Status status) {
            try {
                if (s(TransportState.SETUP)) {
                    if (!status.p()) {
                        F(status, true);
                    } else if (!D(e.f(iBinder, this.t))) {
                        F(Status.t.r("Failed to observe outgoing binder"), true);
                    } else if (!u()) {
                        E(TransportState.READY);
                        this.h = this.z.c(this.h);
                        this.z.b();
                        ScheduledFuture<?> scheduledFuture = this.B;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                            this.B = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public final synchronized void R(Throwable th) {
            F(Status.s.r("Could not evaluate SecurityPolicy").q(th), true);
        }

        public final synchronized void T() {
            if (s(TransportState.SETUP)) {
                this.B = null;
                F(Status.i.r("Connect timeout " + this.x + "ms lapsed"), true);
            }
        }

        @Override // io.grpc.binder.internal.a.InterfaceC0609a
        public synchronized void a(Status status) {
            F(status, true);
        }

        @Override // io.grpc.binder.internal.a.InterfaceC0609a
        public synchronized void c(IBinder iBinder) {
            A(this.f.a(e.f(iBinder, this.t)));
        }

        @Override // io.grpc.internal.s
        public synchronized Runnable d(s.a aVar) {
            this.z = (s.a) jse.s(aVar);
            return new Runnable() { // from class: com.oplus.aiunit.vision.ql1
                @Override // java.lang.Runnable
                public final void run() {
                    BinderTransport.b.K(this.i);
                }
            };
        }

        @Override // io.grpc.internal.s
        public synchronized void e(Status status) {
            jse.t(status, "reason");
            F(status, true);
        }

        @Override // com.oplus.aiunit.vision.t93
        public synchronized o93 f(MethodDescriptor<?, ?> methodDescriptor, io.grpc.g gVar, ro2 ro2Var, p93[] p93VarArr) throws Throwable {
            Throwable th;
            b bVar;
            try {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    bVar = this;
                    th = th;
                    throw th;
                }
                try {
                    if (!s(TransportState.READY)) {
                        return S(u() ? this.j : Status.s.r("newStream() before transportReady()"), this.h, gVar, p93VarArr);
                    }
                    int i = this.A;
                    int i2 = i + 1;
                    this.A = i2;
                    if (i2 == 16777215) {
                        this.A = 1001;
                    }
                    z6l z6lVarH = z6l.h(p93VarArr, this.h, gVar);
                    Inbound.b bVar2 = new Inbound.b(this, this.h, i, GrpcUtil.i(ro2Var));
                    if (this.e.putIfAbsent(Integer.valueOf(i), bVar2) != null) {
                        Status statusR = Status.s.r("Clashing call IDs");
                        F(statusR, true);
                        return S(statusR, this.h, gVar, p93VarArr);
                    }
                    if (bVar2.h() && this.w.getAndIncrement() == 0) {
                        this.z.e(true);
                    }
                    Outbound.b bVar3 = new Outbound.b(this, i, methodDescriptor, gVar, z6lVarH);
                    if (methodDescriptor.e().clientSendsOneMessage()) {
                        return new g(bVar2, bVar3, this.h);
                    }
                    return new d(bVar2, bVar3, this.h);
                } catch (Throwable th3) {
                    th = th3;
                    bVar = this;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }

        @Override // io.grpc.internal.s
        public synchronized void g(Status status) {
            jse.t(status, "reason");
            F(status, false);
        }

        @Override // io.grpc.binder.internal.BinderTransport
        public void p(Parcel parcel) {
            this.y.a(parcel.readInt());
        }

        @Override // io.grpc.binder.internal.BinderTransport
        public void q(Parcel parcel) {
            final int callingUid = Binder.getCallingUid();
            this.h = U(this.h, callingUid);
            if (s(TransportState.SETUP)) {
                int i = parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                if (i != 1) {
                    F(Status.t.r("Wire format version mismatch"), true);
                } else if (strongBinder == null) {
                    F(Status.t.r("Malformed SETUP_TRANSPORT data"), true);
                } else {
                    avh avhVar = this.u;
                    com.google.common.util.concurrent.f.a(avhVar instanceof sp0 ? ((sp0) avhVar).a(callingUid) : com.google.common.util.concurrent.f.f(new Callable() { // from class: com.oplus.aiunit.vision.tl1
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return this.i.u.checkAuthorization(callingUid);
                        }
                    }, this.t), new a(strongBinder), this.t);
                }
            }
        }

        @Override // io.grpc.binder.internal.BinderTransport
        public void v(Status status) {
            this.z.a(status);
        }

        @Override // io.grpc.binder.internal.BinderTransport
        public void w() {
            if (this.w.getAndSet(0) > 0) {
                this.z.e(false);
            }
            ScheduledFuture<?> scheduledFuture = this.B;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.B = null;
            }
            this.v.unbind();
            this.z.d();
        }

        @Override // io.grpc.binder.internal.BinderTransport
        public void x() {
            super.x();
            this.s.b(this.t);
        }
    }

    public /* synthetic */ BinderTransport(hcd hcdVar, fr0 fr0Var, e.a aVar, lfa lfaVar, a aVar2) {
        this(hcdVar, fr0Var, aVar, lfaVar);
    }

    public static Status G(RemoteException remoteException) {
        return ((remoteException instanceof DeadObjectException) || (remoteException instanceof TransactionTooLargeException)) ? Status.t.q(remoteException) : Status.s.q(remoteException);
    }

    public static /* synthetic */ void i(BinderTransport binderTransport, ArrayList arrayList, Status status) {
        binderTransport.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Inbound inbound = (Inbound) it.next();
            synchronized (inbound) {
                inbound.d(status);
            }
        }
        synchronized (binderTransport) {
            binderTransport.w();
        }
        binderTransport.x();
    }

    public static /* synthetic */ void j(BinderTransport binderTransport) {
        synchronized (binderTransport) {
            try {
                if (binderTransport.s(TransportState.SHUTDOWN)) {
                    binderTransport.F(binderTransport.j, true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void k(TransportState transportState, TransportState transportState2) {
        int i = a.a[transportState2.ordinal()];
        if (i == 1) {
            jse.y(transportState == TransportState.NOT_STARTED);
            return;
        }
        if (i == 2) {
            jse.y(transportState == TransportState.NOT_STARTED || transportState == TransportState.SETUP);
        } else if (i == 3) {
            jse.y(transportState == TransportState.NOT_STARTED || transportState == TransportState.SETUP || transportState == TransportState.READY);
        } else {
            if (i != 4) {
                throw new AssertionError();
            }
            jse.y(transportState == TransportState.SHUTDOWN);
        }
    }

    public final void A(e eVar) {
        try {
            a8e a8eVarV = a8e.v();
            try {
                a8eVarV.h().writeInt(1);
                a8eVarV.h().writeStrongBinder(this.d);
                eVar.d(1, a8eVarV);
                a8eVarV.close();
            } finally {
            }
        } catch (RemoteException e) {
            F(G(e), true);
        }
    }

    public final void B() {
        e eVar = this.k;
        if (eVar != null) {
            try {
                eVar.c().unlinkToDeath(this, 0);
            } catch (NoSuchElementException unused) {
            }
            try {
                a8e a8eVarV = a8e.v();
                try {
                    a8eVarV.h().writeInt(0);
                    this.k.d(2, a8eVarV);
                    a8eVarV.close();
                } finally {
                }
            } catch (RemoteException unused2) {
            }
        }
    }

    public final void C(int i, a8e a8eVar) throws StatusException {
        int iDataSize = a8eVar.h().dataSize();
        try {
            this.k.d(i, a8eVar);
            if (this.l.c(iDataSize)) {
                o.log(Level.FINE, "transmit window now full " + this);
            }
        } catch (RemoteException e) {
            throw G(e).c();
        }
    }

    public boolean D(e eVar) throws RemoteException {
        e eVarA = this.f.a(eVar);
        this.k = eVarA;
        try {
            eVarA.c().linkToDeath(this, 0);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    public final void E(TransportState transportState) {
        k(this.i, transportState);
        this.i = transportState;
    }

    public final void F(final Status status, boolean z) {
        if (!u()) {
            this.j = status;
            E(TransportState.SHUTDOWN);
            v(status);
        }
        TransportState transportState = TransportState.SHUTDOWN_TERMINATED;
        if (s(transportState)) {
            return;
        }
        if (z || this.e.isEmpty()) {
            this.d.a();
            E(transportState);
            B();
            final ArrayList arrayList = new ArrayList(this.e.values());
            this.e.clear();
            this.b.execute(new Runnable() { // from class: com.oplus.aiunit.vision.pl1
                @Override // java.lang.Runnable
                public final void run() {
                    BinderTransport.i(this.i, arrayList, status);
                }
            });
        }
    }

    public final void H(int i) {
        if (this.e.remove(Integer.valueOf(i)) == null || !this.e.isEmpty()) {
            return;
        }
        this.b.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ol1
            @Override // java.lang.Runnable
            public final void run() {
                BinderTransport.j(this.i);
            }
        });
    }

    public void I(Inbound<?> inbound) {
        H(inbound.c);
    }

    public final lfa b() {
        return this.c;
    }

    @Override // android.os.IBinder.DeathRecipient
    public synchronized void binderDied() {
        F(Status.t.r("Peer process crashed, exited or was killed (binderDied)"), true);
    }

    public final synchronized fr0 getAttributes() {
        return this.h;
    }

    @Override // io.grpc.binder.internal.c.a
    public final boolean h(int i, Parcel parcel) {
        try {
            return r(i, parcel);
        } catch (RuntimeException e) {
            o.log(Level.SEVERE, "Terminating transport for uncaught Exception in transaction " + i, (Throwable) e);
            synchronized (this) {
                this.F(Status.s.q(e), true);
                return false;
            }
        }
    }

    public Inbound<?> l(int i) {
        return null;
    }

    public final ScheduledExecutorService m() {
        return this.b;
    }

    public final void n(long j) {
        if (this.l.a(j)) {
            o.log(Level.FINE, "handleAcknowledgedBytes: Transmit Window No-Longer Full. Unblock calls: " + this);
            this.g.addAll(this.e.keySet());
            Iterator<Integer> it = this.g.iterator();
            while (t() && it.hasNext()) {
                Inbound<?> inbound = this.e.get(it.next());
                it.remove();
                if (inbound != null) {
                    inbound.w();
                }
            }
        }
    }

    public final void o(Parcel parcel) {
        int i = parcel.readInt();
        if (this.i == TransportState.READY) {
            try {
                a8e a8eVarV = a8e.v();
                try {
                    a8eVarV.h().writeInt(i);
                    this.k.d(5, a8eVarV);
                    a8eVarV.close();
                } finally {
                }
            } catch (RemoteException unused) {
            }
        }
    }

    public void p(Parcel parcel) {
    }

    public void q(Parcel parcel) {
    }

    public final boolean r(int i, Parcel parcel) {
        if (i < 1001) {
            synchronized (this) {
                try {
                    if (i == 1) {
                        q(parcel);
                    } else if (i == 2) {
                        F(Status.t.r("transport shutdown by peer"), true);
                    } else if (i == 3) {
                        n(parcel.readLong());
                    } else if (i == 4) {
                        o(parcel);
                    } else {
                        if (i != 5) {
                            return false;
                        }
                        p(parcel);
                    }
                    return true;
                } finally {
                }
            }
        }
        int iDataSize = parcel.dataSize();
        Inbound<?> inboundL = this.e.get(Integer.valueOf(i));
        if (inboundL == null) {
            synchronized (this) {
                try {
                    if (!u() && (inboundL = l(i)) != null) {
                        Inbound<?> inboundPut = this.e.put(Integer.valueOf(i), inboundL);
                        obo.a(inboundPut == null, "impossible appearance of %s", inboundPut);
                    }
                } finally {
                }
            }
        }
        if (inboundL != null) {
            inboundL.q(parcel);
        }
        if (this.m.addAndGet(iDataSize) - this.n > 16384) {
            synchronized (this) {
                y((e) jse.s(this.k));
            }
        }
        return true;
    }

    public boolean s(TransportState transportState) {
        return this.i == transportState;
    }

    public final boolean t() {
        return !this.l.b();
    }

    public boolean u() {
        return s(TransportState.SHUTDOWN) || s(TransportState.SHUTDOWN_TERMINATED);
    }

    public abstract void v(Status status);

    public abstract void w();

    public void x() {
        this.a.b(this.b);
    }

    public final void y(e eVar) {
        long j = this.m.get();
        this.n = j;
        try {
            a8e a8eVarV = a8e.v();
            try {
                a8eVarV.h().writeLong(j);
                eVar.d(3, a8eVarV);
                a8eVarV.close();
            } finally {
            }
        } catch (RemoteException e) {
            F(G(e), true);
        }
    }

    public final void z(int i, Status status) {
        try {
            a8e a8eVarV = a8e.v();
            try {
                a8eVarV.h().writeInt(0);
                rsn.a(a8eVarV.h(), rsn.e(a8eVarV.h(), status) | 8);
                C(i, a8eVarV);
                a8eVarV.close();
            } finally {
            }
        } catch (StatusException e) {
            o.log(Level.FINER, "Failed sending oob close transaction", (Throwable) e);
        }
    }

    public BinderTransport(hcd<ScheduledExecutorService> hcdVar, fr0 fr0Var, e.a aVar, lfa lfaVar) {
        this.g = new LinkedHashSet<>();
        this.i = TransportState.NOT_STARTED;
        this.f = aVar;
        this.a = hcdVar;
        this.h = fr0Var;
        this.c = lfaVar;
        this.b = hcdVar.a();
        this.d = new c(this);
        this.e = new ConcurrentHashMap<>();
        this.l = new b28(131072);
        this.m = new AtomicLong();
    }
}
