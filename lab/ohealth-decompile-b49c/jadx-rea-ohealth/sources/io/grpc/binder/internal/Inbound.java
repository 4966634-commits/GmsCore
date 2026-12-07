package io.grpc.binder.internal;

import android.os.Parcel;
import com.oplus.aiunit.vision.b8e;
import com.oplus.aiunit.vision.eo1;
import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.ho1;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.rsn;
import com.oplus.aiunit.vision.w5a;
import com.oplus.aiunit.vision.w7c;
import com.oplus.aiunit.vision.z6l;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d0;
import java.io.InputStream;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public abstract class Inbound<L extends d0> implements d0.a {
    public final BinderTransport a;
    public final fr0 b;
    public final int c;
    public Outbound d;
    public z6l e;
    public L f;
    public InputStream g;
    public int h;
    public int i;
    public ArrayList<c> j;
    public boolean k;
    public int l;
    public int m;
    public State n;
    public int o;
    public int p;
    public boolean q;
    public boolean r;

    public enum State {
        UNINITIALIZED,
        INITIALIZED,
        PREFIX_DELIVERED,
        ALL_MESSAGES_DELIVERED,
        SUFFIX_DELIVERED,
        CLOSED
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.values().length];
            a = iArr;
            try {
                iArr[State.PREFIX_DELIVERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[State.ALL_MESSAGES_DELIVERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[State.INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[State.SUFFIX_DELIVERED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[State.CLOSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class b extends Inbound<ClientStreamListener> {
        public final boolean s;
        public Status t;
        public io.grpc.g u;

        public b(BinderTransport binderTransport, fr0 fr0Var, int i, boolean z) {
            super(binderTransport, fr0Var, i, null);
            this.s = z;
        }

        @Override // io.grpc.binder.internal.Inbound
        public boolean h() {
            return this.s;
        }

        @Override // io.grpc.binder.internal.Inbound
        public void j(Status status) {
            ((ClientStreamListener) this.f).d(status, ClientStreamListener.RpcProgress.PROCESSED, new io.grpc.g());
        }

        @Override // io.grpc.binder.internal.Inbound
        public void l() {
            this.e.b(this.u);
            this.e.m(this.t);
            v(State.CLOSED);
            ((ClientStreamListener) this.f).d(this.t, ClientStreamListener.RpcProgress.PROCESSED, this.u);
            B();
        }

        @Override // io.grpc.binder.internal.Inbound
        public void o(int i, Parcel parcel) throws StatusException {
            io.grpc.g gVarB = w7c.b(parcel, this.b);
            this.e.a(gVarB);
            ((ClientStreamListener) this.f).b(gVarB);
        }

        @Override // io.grpc.binder.internal.Inbound
        public void p(int i, Parcel parcel) throws StatusException {
            this.t = rsn.d(i, parcel);
            this.u = w7c.b(parcel, this.b);
        }
    }

    public static final class c {
        public final InputStream a;
        public final byte[] b;
        public final int c;
        public final boolean d;

        public c(InputStream inputStream, byte[] bArr, int i, boolean z) {
            this.a = inputStream;
            this.b = bArr;
            this.c = i;
            this.d = z;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("TransactionData[");
            sb.append(this.c);
            sb.append("b ");
            sb.append(this.a != null ? "stream" : "array");
            sb.append(this.d ? "(last)]" : "]");
            return sb.toString();
        }
    }

    public /* synthetic */ Inbound(BinderTransport binderTransport, fr0 fr0Var, int i, a aVar) {
        this(binderTransport, fr0Var, i);
    }

    public static void c(State state, State state2) {
        int i = a.a[state2.ordinal()];
        if (i == 1) {
            jse.D(state == State.INITIALIZED || state == State.UNINITIALIZED, "%s -> %s", state, state2);
            return;
        }
        if (i == 2) {
            jse.D(state == State.PREFIX_DELIVERED, "%s -> %s", state, state2);
            return;
        }
        if (i == 3) {
            jse.D(state == State.UNINITIALIZED, "%s -> %s", state, state2);
        } else if (i == 4) {
            jse.D(state == State.ALL_MESSAGES_DELIVERED, "%s -> %s", state, state2);
        } else if (i != 5) {
            throw new AssertionError();
        }
    }

    public void A(int i) {
        this.p += i;
        i();
    }

    public final void B() {
        this.a.I(this);
    }

    public final InputStream a() {
        InputStream eo1Var;
        int i = this.i;
        this.i = 0;
        if (i == 1) {
            c cVarRemove = this.j.remove(0);
            int i2 = cVarRemove.c;
            eo1Var = cVarRemove.a;
            if (eo1Var == null) {
                eo1Var = new eo1(cVarRemove.b);
            }
        } else {
            byte[][] bArr = new byte[i][];
            int length = 0;
            for (int i3 = 0; i3 < i; i3++) {
                byte[] bArr2 = (byte[]) jse.s(this.j.remove(0).b);
                bArr[i3] = bArr2;
                length += bArr2.length;
            }
            eo1Var = new eo1(bArr, length);
        }
        this.h += i;
        t();
        return eo1Var;
    }

    public final boolean b() {
        int i = a.a[this.n.ordinal()];
        if (i != 1) {
            return i == 2 && this.f != null && this.k;
        }
        if (this.f == null || this.r) {
            return false;
        }
        return u() ? this.p != 0 : x();
    }

    public final void d(Status status) {
        e(status, status, false);
    }

    public final void e(Status status, Status status2, boolean z) {
        if (s()) {
            return;
        }
        boolean z2 = this.n != State.UNINITIALIZED;
        v(State.CLOSED);
        if (z2) {
            this.e.m(status2);
        }
        if (!z) {
            this.a.z(this.c, status);
        }
        if (z2) {
            j(status2);
        }
        B();
    }

    public final void f(Status status) {
        e(Status.f, status, false);
    }

    public final void g(Status status) {
        e(status, status, true);
    }

    public boolean h() {
        return false;
    }

    public final void i() {
        if (this.q) {
            return;
        }
        this.q = true;
        while (b()) {
            k();
        }
        this.q = false;
    }

    public abstract void j(Status status);

    public final void k() {
        int i = a.a[this.n.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new AssertionError();
            }
        } else {
            if (this.r) {
                return;
            }
            if (u()) {
                this.r = true;
                this.f.a(this);
                return;
            } else if (!this.k) {
                return;
            } else {
                v(State.ALL_MESSAGES_DELIVERED);
            }
        }
        if (this.k) {
            v(State.SUFFIX_DELIVERED);
            l();
        }
    }

    public abstract void l();

    public final void m(int i, c cVar) {
        int i2 = i - this.h;
        if (i2 < this.j.size()) {
            this.j.set(i2, cVar);
            t();
        } else if (i2 <= this.j.size()) {
            this.j.add(cVar);
            t();
        } else {
            do {
                this.j.add(null);
            } while (i2 > this.j.size());
            this.j.add(cVar);
        }
    }

    public final void n(int i, int i2, Parcel parcel) throws StatusException {
        byte[] bArrB;
        int iDataPosition;
        boolean z;
        InputStream eo1Var = null;
        if ((i & 64) != 0) {
            w5a w5aVar = (w5a) this.b.b(BinderTransport.r);
            if (w5aVar == null || !w5aVar.b()) {
                throw Status.l.r("Parcelable messages not allowed").c();
            }
            int iDataPosition2 = parcel.dataPosition();
            b8e b8eVarC = b8e.C(parcel, getClass().getClassLoader());
            iDataPosition = parcel.dataPosition() - iDataPosition2;
            bArrB = null;
            z = true;
            eo1Var = b8eVarC;
        } else {
            int i3 = parcel.readInt();
            bArrB = ho1.b(i3);
            if (i3 > 0) {
                parcel.readByteArray(bArrB);
            }
            iDataPosition = i3;
            z = (i & 128) == 0;
        }
        if (this.j == null) {
            if (this.o == 0 && z && i2 == this.h) {
                jse.y(this.g == null);
                if (eo1Var == null) {
                    eo1Var = new eo1(bArrB);
                }
                this.g = eo1Var;
                y(iDataPosition);
                return;
            }
            this.j = new ArrayList<>(16);
        }
        m(i2, new c(eo1Var, bArrB, iDataPosition, z));
    }

    @Override // io.grpc.internal.d0.a
    public final synchronized InputStream next() {
        InputStream inputStreamA;
        try {
            inputStreamA = this.g;
            if (inputStreamA != null) {
                this.g = null;
            } else {
                inputStreamA = (this.p <= 0 || !u()) ? null : a();
            }
            if (inputStreamA != null) {
                this.p--;
            } else {
                this.r = false;
                if (x() && !s()) {
                    v(State.ALL_MESSAGES_DELIVERED);
                    i();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return inputStreamA;
    }

    public abstract void o(int i, Parcel parcel) throws StatusException;

    public abstract void p(int i, Parcel parcel) throws StatusException;

    public final synchronized void q(Parcel parcel) {
        int i;
        if (s()) {
            return;
        }
        try {
            i = parcel.readInt();
        } catch (StatusException e) {
            d(e.getStatus());
        }
        if (rsn.c(i, 8)) {
            g(rsn.d(i, parcel));
            return;
        }
        int i2 = parcel.readInt();
        boolean zC = rsn.c(i, 1);
        boolean zC2 = rsn.c(i, 2);
        boolean zC3 = rsn.c(i, 4);
        if (zC) {
            o(i, parcel);
            v(State.PREFIX_DELIVERED);
        }
        if (zC2) {
            n(i, i2, parcel);
        }
        if (zC3) {
            p(i, parcel);
            this.l = i2;
            this.k = true;
        }
        int i3 = this.h;
        if (i2 == i3) {
            ArrayList<c> arrayList = this.j;
            if (arrayList == null) {
                this.h = i3 + 1;
            } else if (!zC2 && !zC3) {
                arrayList.remove(0);
                this.h++;
            }
        }
        z(parcel.dataSize());
        i();
    }

    public final void r(Outbound outbound, L l) {
        this.d = outbound;
        this.e = outbound.d();
        this.f = l;
        if (s()) {
            return;
        }
        v(State.INITIALIZED);
    }

    public final boolean s() {
        return this.n == State.CLOSED;
    }

    public final void t() {
        c cVar;
        if (this.i == 0) {
            int i = 0;
            for (int i2 = 0; i2 < this.j.size() && (cVar = this.j.get(i2)) != null; i2++) {
                i += cVar.c;
                if (cVar.d) {
                    this.i = i2 + 1;
                    y(i);
                    return;
                }
            }
        }
    }

    public synchronized String toString() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[SfxA=");
        sb.append(this.k);
        sb.append("/De=");
        sb.append(this.n);
        sb.append("/Msg=");
        sb.append(u());
        sb.append("/Lis=");
        sb.append(this.f != null);
        sb.append("]");
        return sb.toString();
    }

    public final boolean u() {
        return this.g != null || this.i > 0;
    }

    public final void v(State state) {
        c(this.n, state);
        this.n = state;
    }

    public final void w() {
        Outbound outbound;
        L l;
        synchronized (this) {
            outbound = this.d;
            l = this.f;
        }
        if (l != null) {
            l.c();
        }
        if (outbound != null) {
            try {
                synchronized (outbound) {
                    outbound.j();
                }
            } catch (StatusException e) {
                synchronized (this) {
                    d(e.getStatus());
                }
            }
        }
    }

    public final boolean x() {
        return this.k && this.h >= this.l;
    }

    public final void y(int i) {
        jse.s(this.e);
        this.e.d(this.o);
        long j = i;
        this.e.e(this.o, j, j);
        this.o++;
    }

    public final void z(int i) {
        int i2 = this.m + i;
        this.m = i2;
        z6l z6lVar = this.e;
        if (z6lVar == null || i2 == 0) {
            return;
        }
        z6lVar.g(i2);
        this.e.f(this.m);
        this.m = 0;
    }

    public Inbound(BinderTransport binderTransport, fr0 fr0Var, int i) {
        this.n = State.UNINITIALIZED;
        this.a = binderTransport;
        this.b = fr0Var;
        this.c = i;
    }
}
