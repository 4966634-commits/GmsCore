package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.google.android.gms.cloudmessaging.zzt;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class brs implements ServiceConnection {
    public uts k;
    public final /* synthetic */ e2t n;
    public int i = 0;
    public final Messenger j = new Messenger(new tgr(Looper.getMainLooper(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.xgs
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i);
            }
            brs brsVar = this.i;
            synchronized (brsVar) {
                try {
                    dxs dxsVar = (dxs) brsVar.m.get(i);
                    if (dxsVar == null) {
                        Log.w("MessengerIpcClient", "Received response for unknown request: " + i);
                        return true;
                    }
                    brsVar.m.remove(i);
                    brsVar.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        dxsVar.c(new zzt(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    dxsVar.a(data);
                    return true;
                } finally {
                }
            }
        }
    }));
    public final Queue l = new ArrayDeque();
    public final SparseArray m = new SparseArray();

    public /* synthetic */ brs(e2t e2tVar, kos kosVar) {
        this.n = e2tVar;
    }

    public final synchronized void a(int i, @Nullable String str) {
        b(i, str, null);
    }

    public final synchronized void b(int i, @Nullable String str, @Nullable Throwable th) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i2 = this.i;
            if (i2 == 0) {
                throw new IllegalStateException();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.i = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.i = 4;
            vy3.b().c(this.n.a, this);
            zzt zztVar = new zzt(i, str, th);
            Iterator it = this.l.iterator();
            while (it.hasNext()) {
                ((dxs) it.next()).c(zztVar);
            }
            this.l.clear();
            for (int i3 = 0; i3 < this.m.size(); i3++) {
                ((dxs) this.m.valueAt(i3)).c(zztVar);
            }
            this.m.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void c() {
        this.n.b.execute(new Runnable() { // from class: com.oplus.aiunit.vision.b2s
            @Override // java.lang.Runnable
            public final void run() {
                final dxs dxsVar;
                while (true) {
                    final brs brsVar = this.i;
                    synchronized (brsVar) {
                        try {
                            if (brsVar.i != 2) {
                                return;
                            }
                            if (brsVar.l.isEmpty()) {
                                brsVar.f();
                                return;
                            } else {
                                dxsVar = (dxs) brsVar.l.poll();
                                brsVar.m.put(dxsVar.a, dxsVar);
                                brsVar.n.b.schedule(new Runnable() { // from class: com.oplus.aiunit.vision.yks
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        brsVar.e(dxsVar.a);
                                    }
                                }, 30L, TimeUnit.SECONDS);
                            }
                        } finally {
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(dxsVar)));
                    }
                    e2t e2tVar = brsVar.n;
                    Messenger messenger = brsVar.j;
                    int i = dxsVar.c;
                    Context context = e2tVar.a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    messageObtain.arg1 = dxsVar.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", dxsVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", dxsVar.d);
                    messageObtain.setData(bundle);
                    try {
                        brsVar.k.a(messageObtain);
                    } catch (RemoteException e) {
                        brsVar.a(2, e.getMessage());
                    }
                }
            }
        });
    }

    public final synchronized void d() {
        if (this.i == 1) {
            a(1, "Timed out while binding");
        }
    }

    public final synchronized void e(int i) {
        dxs dxsVar = (dxs) this.m.get(i);
        if (dxsVar != null) {
            Log.w("MessengerIpcClient", "Timing out request: " + i);
            this.m.remove(i);
            dxsVar.c(new zzt(3, "Timed out waiting for response", null));
            f();
        }
    }

    public final synchronized void f() {
        try {
            if (this.i == 2 && this.l.isEmpty() && this.m.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.i = 3;
                vy3.b().c(this.n.a, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean g(dxs dxsVar) {
        int i = this.i;
        if (i != 0) {
            if (i == 1) {
                this.l.add(dxsVar);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.l.add(dxsVar);
            c();
            return true;
        }
        this.l.add(dxsVar);
        ise.r(this.i == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.i = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (vy3.b().a(this.n.a, intent, this, 1)) {
                this.n.b.schedule(new Runnable() { // from class: com.oplus.aiunit.vision.i7s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e) {
            b(0, "Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.n.b.execute(new Runnable() { // from class: com.oplus.aiunit.vision.hxr
            @Override // java.lang.Runnable
            public final void run() {
                brs brsVar = this.i;
                IBinder iBinder2 = iBinder;
                synchronized (brsVar) {
                    if (iBinder2 == null) {
                        brsVar.a(0, "Null service connection");
                        return;
                    }
                    try {
                        brsVar.k = new uts(iBinder2);
                        brsVar.i = 2;
                        brsVar.c();
                    } catch (RemoteException e) {
                        brsVar.a(0, e.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.n.b.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ocs
            @Override // java.lang.Runnable
            public final void run() {
                this.i.a(2, "Service disconnected");
            }
        });
    }
}
