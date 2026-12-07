package io.grpc.binder.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.aiunit.vision.a8e;
import com.oplus.aiunit.vision.k2i;
import io.grpc.binder.internal.e;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public abstract class e {
    public static final Logger b = Logger.getLogger(e.class.getName());
    public static final a c = new a() { // from class: com.oplus.aiunit.vision.bjd
        @Override // io.grpc.binder.internal.e.a
        public final io.grpc.binder.internal.e a(io.grpc.binder.internal.e eVar) {
            return io.grpc.binder.internal.e.a(eVar);
        }
    };
    public final IBinder a;

    public interface a {
        e a(e eVar);
    }

    public static class b extends e {
        public final k2i d;

        public b(IBinder iBinder, Executor executor) {
            super(iBinder);
            this.d = new k2i(executor);
        }

        public static /* synthetic */ void g(b bVar, int i, Parcel parcel) {
            bVar.getClass();
            try {
                if (bVar.e(i, parcel)) {
                    return;
                }
                e.b.log(Level.FINEST, "A oneway transaction was not understood - ignoring");
            } catch (Exception e) {
                e.b.log(Level.FINEST, "A oneway transaction threw - ignoring", (Throwable) e);
            }
        }

        @Override // io.grpc.binder.internal.e
        public void d(final int i, a8e a8eVar) {
            final Parcel parcelH = a8eVar.h();
            this.d.execute(new Runnable() { // from class: com.oplus.aiunit.vision.cjd
                @Override // java.lang.Runnable
                public final void run() {
                    e.b.g(this.i, i, parcelH);
                }
            });
            a8eVar.B();
        }
    }

    public static class c extends e {
        public c(IBinder iBinder) {
            super(iBinder);
        }

        @Override // io.grpc.binder.internal.e
        public void d(int i, a8e a8eVar) throws RemoteException {
            if (e(i, a8eVar.B())) {
                return;
            }
            throw new RemoteException("BinderProxy#transact(" + i + ", FLAG_ONEWAY) returned false");
        }
    }

    public e(IBinder iBinder) {
        this.a = iBinder;
    }

    public static /* synthetic */ e a(e eVar) {
        return eVar;
    }

    public static e f(IBinder iBinder, Executor executor) {
        return iBinder instanceof Binder ? new b(iBinder, executor) : new c(iBinder);
    }

    public IBinder c() {
        return this.a;
    }

    public abstract void d(int i, a8e a8eVar) throws RemoteException;

    public boolean e(int i, Parcel parcel) throws RemoteException {
        try {
            return this.a.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
