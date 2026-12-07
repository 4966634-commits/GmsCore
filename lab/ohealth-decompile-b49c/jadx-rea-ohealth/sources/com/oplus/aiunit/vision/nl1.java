package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.msp.ipc.common.exception.IPCBridgeExecuteException;
import com.oplus.aiunit.vision.ok3;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public class nl1 {
    public static final nl1 b = new nl1();
    public final Map<String, b> a = new ConcurrentHashMap();

    public class a implements ServiceConnection {
        public final /* synthetic */ String i;
        public final /* synthetic */ ok3.b j;
        public final /* synthetic */ CountDownLatch k;

        /* renamed from: com.oplus.aiunit.vision.nl1$a$a, reason: collision with other inner class name */
        public class C0544a implements IBinder.DeathRecipient {
            public final /* synthetic */ ComponentName a;

            public C0544a(ComponentName componentName) {
                this.a = componentName;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                tjc.g("BinderManager", "binderDied");
                b bVar = (b) nl1.this.a.remove(a.this.i);
                if (bVar != null) {
                    bVar.c(this.a);
                }
            }
        }

        public a(String str, ok3.b bVar, CountDownLatch countDownLatch) {
            this.i = str;
            this.j = bVar;
            this.k = countDownLatch;
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            tjc.g("BinderManager", "onNullBinding:" + componentName);
            this.k.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            tjc.g("COMPONENT", "service connected, component = " + componentName.toString());
            try {
                iBinder.linkToDeath(new C0544a(componentName), 0);
            } catch (RemoteException unused) {
            }
            b bVar = new b(iBinder, this);
            bVar.d(this.j);
            if (nl1.this.a.put(this.i, bVar) != null) {
                bVar.b(componentName);
            }
            this.k.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            tjc.g("BinderManager", "onServiceDisconnected");
            b bVar = (b) nl1.this.a.remove(this.i);
            if (bVar != null) {
                bVar.c(componentName);
            }
        }
    }

    public static class b {
        public IBinder a;
        public ServiceConnection b;
        public List<ok3.b> c = new CopyOnWriteArrayList();

        public b(IBinder iBinder, ServiceConnection serviceConnection) {
            this.a = iBinder;
            this.b = serviceConnection;
        }

        public boolean a() {
            return this.c.size() > 0;
        }

        public void b(ComponentName componentName) {
            for (ok3.b bVar : this.c) {
                if (bVar != null) {
                    bVar.onServiceConnected(componentName);
                }
            }
        }

        public void c(ComponentName componentName) {
            for (ok3.b bVar : this.c) {
                if (bVar != null) {
                    bVar.onServiceDisconnected(componentName);
                }
            }
        }

        public void d(ok3.b bVar) {
            this.c.add(bVar);
        }

        public void e(ok3.b bVar) {
            this.c.remove(bVar);
        }
    }

    public static nl1 d() {
        return b;
    }

    public synchronized void b(Context context, Intent intent, ok3.b bVar) {
        try {
            String str = intent.getPackage() + "/" + intent.getAction();
            tjc.a("BinderManager", "freeBinder, key = " + str);
            b bVar2 = this.a.get(str);
            if (bVar2 != null) {
                bVar2.e(bVar);
                if (!bVar2.a()) {
                    if (this.a.containsValue(bVar2)) {
                        this.a.remove(str);
                    }
                    tjc.d("COMPONENT", "service unbind, src = " + context.getPackageName() + ", dst = " + str);
                    context.unbindService(bVar2.b);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized IBinder c(Context context, Intent intent, int i, ok3.b bVar) throws IPCBridgeExecuteException {
        b bVar2;
        try {
            tjc.a("BinderManager", "getBinderSync");
            String str = intent.getPackage() + "/" + intent.getAction();
            tjc.g("BinderManager", "key:" + str);
            bVar2 = this.a.get(str);
            if (bVar2 == null || bVar2.a == null) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                tjc.g("COMPONENT", "service bind, src = " + context.getPackageName() + ", dest = " + str);
                if (!context.bindService(intent, new a(str, bVar, countDownLatch), 1)) {
                    tjc.b("BinderManager", "bindService failed");
                    throw new IPCBridgeExecuteException("bindService failed", 101005);
                }
                try {
                    tjc.g("BinderManager", "wait to connect");
                    boolean zAwait = countDownLatch.await(i, TimeUnit.MILLISECONDS);
                    tjc.g("BinderManager", "get iBinder from saved map");
                    bVar2 = this.a.get(str);
                    if (bVar2 == null && !zAwait) {
                        tjc.b("BinderManager", "service refused");
                        throw new IPCBridgeExecuteException("service refused", 101004);
                    }
                } catch (InterruptedException e) {
                    tjc.b("BinderManager", "wait time out");
                    throw new IPCBridgeExecuteException(e, 101005);
                }
            } else {
                bVar2.c.add(bVar);
            }
        } finally {
        }
        return bVar2 != null ? bVar2.a : null;
    }
}
