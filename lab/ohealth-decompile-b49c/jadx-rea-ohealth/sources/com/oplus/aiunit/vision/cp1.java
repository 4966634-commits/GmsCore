package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public class cp1 implements ServiceConnection {
    public boolean i = false;
    public final BlockingQueue j = new LinkedBlockingQueue();

    @NonNull
    public IBinder a(long j, @NonNull TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        ise.k("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.i) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.i = true;
        IBinder iBinder = (IBinder) this.j.poll(j, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        this.j.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName componentName) {
    }
}
