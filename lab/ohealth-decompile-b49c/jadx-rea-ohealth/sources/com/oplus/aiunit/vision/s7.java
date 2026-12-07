package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.IWearableListener;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes12.dex */
public abstract class s7 {
    public Looper a;
    public Context b;
    public volatile HashMap<ComponentName, a> c = new HashMap<>();

    public final class a {
        public Context a;
        public ComponentName b;
        public HandlerC0556a c;
        public ServiceConnection d = null;
        public volatile int e = 1;
        public volatile IWearableListener f = null;
        public final List<su9> g = new CopyOnWriteArrayList();

        /* renamed from: com.oplus.aiunit.vision.s7$a$a, reason: collision with other inner class name */
        public final class HandlerC0556a extends Handler {
            public HandlerC0556a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 100) {
                    a.this.k(-1);
                } else {
                    if (i != 101) {
                        return;
                    }
                    a aVar = a.this;
                    aVar.n(aVar.b);
                }
            }
        }

        public a(Context context, Looper looper, ComponentName componentName) {
            this.a = context;
            this.b = componentName;
            if (this.c == null) {
                this.c = new HandlerC0556a(looper);
            }
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            return this.b.equals((ComponentName) obj);
        }

        public final synchronized void g(ComponentName componentName) {
            try {
                r6p.a("WearableClientProxy", "bindProxyService: " + componentName.toShortString());
                this.e = 2;
                if (this.d == null) {
                    this.d = new b();
                }
                Intent intent = new Intent("com.heytap.wearable.linkservice.international.BIND_LISTENER");
                intent.setComponent(componentName);
                intent.setPackage(s7.this.c());
                if (this.a.bindService(intent, this.d, 1)) {
                    r6p.a("WearableClientProxy", "set bind timeout");
                    if (this.c.hasMessages(100)) {
                        this.c.removeMessages(100);
                    }
                    this.c.sendMessageDelayed(this.c.obtainMessage(100), 1000L);
                } else {
                    k(-2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public final void h(su9 su9Var) {
            if (i()) {
                su9Var.execute(this.f);
                if (this.c.hasMessages(101)) {
                    this.c.removeMessages(101);
                }
                this.c.sendMessageDelayed(this.c.obtainMessage(101), 5000L);
                return;
            }
            if (j()) {
                r6p.d("WearableClientProxy", "handleTask state:ing add task");
                synchronized (this.g) {
                    this.g.add(su9Var);
                }
                return;
            }
            r6p.a("WearableClientProxy", "handleTask state:other add task");
            g(this.b);
            synchronized (this.g) {
                this.g.add(su9Var);
            }
        }

        public int hashCode() {
            return this.b.hashCode();
        }

        public final boolean i() {
            return this.e == 3;
        }

        public final boolean j() {
            return this.e == 2;
        }

        public final void k(int i) {
            r6p.b("WearableClientProxy", "onProxyConnectFailed error:" + i);
            this.e = 5;
            if (i == -1) {
                return;
            }
            synchronized (this.g) {
                this.g.clear();
            }
        }

        public final void l(IWearableListener iWearableListener) {
            r6p.a("WearableClientProxy", "onServiceConnected");
            this.e = 3;
            this.f = iWearableListener;
            if (this.c.hasMessages(100)) {
                this.c.removeMessages(100);
            }
            synchronized (this.g) {
                for (int i = 0; i < this.g.size(); i++) {
                    try {
                        su9 su9Var = this.g.get(i);
                        if (su9Var != null) {
                            su9Var.execute(iWearableListener);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.g.clear();
            }
            this.c.sendMessageDelayed(this.c.obtainMessage(101), 5000L);
        }

        public final void m() {
            r6p.a("WearableClientProxy", "onServiceDisconnected");
            this.e = 4;
            this.f = null;
            if (this.c.hasMessages(101)) {
                this.c.removeMessages(101);
                r6p.a("WearableClientProxy", "clear connection timeout");
            }
        }

        public final synchronized void n(ComponentName componentName) {
            try {
                r6p.a("WearableClientProxy", "unbindProxyService:" + componentName.toShortString());
                this.e = 1;
                ServiceConnection serviceConnection = this.d;
                if (serviceConnection != null) {
                    this.a.unbindService(serviceConnection);
                }
                this.f = null;
                this.d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final class b implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IWearableListener iWearableListenerAsInterface = IWearableListener.Stub.asInterface(iBinder);
            a aVar = (a) s7.this.c.get(componentName);
            if (iWearableListenerAsInterface == null || aVar == null) {
                return;
            }
            aVar.l(iWearableListenerAsInterface);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            a aVar = (a) s7.this.c.get(componentName);
            if (aVar != null) {
                aVar.m();
            }
        }

        public b() {
        }
    }

    public s7(Context context, Looper looper) {
        this.b = context;
        if (looper == null) {
            this.a = context.getMainLooper();
        } else {
            this.a = looper;
        }
    }

    public void b(ComponentName componentName) {
        if (componentName != null) {
            if (this.c.containsKey(componentName)) {
                r6p.a("WearableClientProxy", "addServiceComponent: duplicate add");
                return;
            }
            this.c.put(componentName, new a(this.b, this.a, componentName));
            r6p.a("WearableClientProxy", "addServiceComponent: " + componentName);
        }
    }

    public abstract String c();

    public final void d(DeviceInfo deviceInfo, int i) {
        if (k()) {
            uy3 uy3VarA = uy3.a(deviceInfo, i);
            Iterator<a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().h(uy3VarA);
            }
        }
    }

    public void e(DeviceInfo deviceInfo) {
        d(deviceInfo, 2);
    }

    public void f(DeviceInfo deviceInfo) {
        d(deviceInfo, 3);
    }

    public void g(FileTransferTask fileTransferTask) {
        if (k()) {
            co7 co7VarA = co7.a(fileTransferTask);
            Iterator<a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().h(co7VarA);
            }
        }
    }

    public void h(FileTransferTask fileTransferTask) {
        if (k()) {
            fo7 fo7VarA = fo7.a(fileTransferTask);
            Iterator<a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().h(fo7VarA);
            }
        }
    }

    public void i(FileTransferTask fileTransferTask) {
        if (k()) {
            ho7 ho7VarA = ho7.a(fileTransferTask);
            Iterator<a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().h(ho7VarA);
            }
        }
    }

    public void j(String str, MessageEvent messageEvent) {
        if (k()) {
            i6c i6cVarA = i6c.a(str, messageEvent);
            for (a aVar : this.c.values()) {
                r6p.a("WearableClientProxy", "async dispatch: " + aVar.b);
                aVar.h(i6cVarA);
            }
        }
    }

    public abstract boolean k();

    public void l(ComponentName componentName) {
        if (componentName == null || !this.c.containsKey(componentName)) {
            return;
        }
        this.c.remove(componentName);
        r6p.a("WearableClientProxy", "removeServiceComponent: " + componentName);
    }
}
