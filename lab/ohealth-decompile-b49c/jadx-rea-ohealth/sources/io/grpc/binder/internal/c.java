package io.grpc.binder.internal;

import android.os.Binder;
import android.os.Parcel;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class c extends Binder {
    public static final Logger j = Logger.getLogger(c.class.getName());
    public a i;

    public interface a {
        boolean h(int i, Parcel parcel);
    }

    public c(a aVar) {
        this.i = aVar;
    }

    public void a() {
        b(null);
    }

    public void b(a aVar) {
        this.i = aVar;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        a aVar = this.i;
        if (aVar != null) {
            try {
                if ((i2 & 1) != 0) {
                    return aVar.h(i, parcel);
                }
                j.log(Level.WARNING, "ignoring non-oneway transaction. flags=" + i2);
                return false;
            } catch (RuntimeException e) {
                j.log(Level.WARNING, "failure sending transaction " + i, (Throwable) e);
            }
        }
        return false;
    }

    @Override // android.os.Binder, android.os.IBinder
    public boolean pingBinder() {
        return this.i != null;
    }
}
