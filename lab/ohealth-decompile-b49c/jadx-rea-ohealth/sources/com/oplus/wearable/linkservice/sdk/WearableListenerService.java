package com.oplus.wearable.linkservice.sdk;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.health.international.BuildConfig;
import com.oplus.aiunit.vision.io7;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.sd7;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.IWearableListener;
import com.oplus.wearable.linkservice.sdk.a;
import com.oplus.wearable.linkservice.sdk.b;
import com.oplus.wearable.linkservice.sdk.c;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;

/* loaded from: classes12.dex */
public abstract class WearableListenerService extends Service implements b.a, c.a, a.InterfaceC0602a {
    public volatile int i;
    public final Object j = new Object();
    public IBinder k;
    public Intent l;
    public a m;

    public class WearableListener extends IWearableListener.Stub {

        public class a implements Runnable {
            public final /* synthetic */ String i;
            public final /* synthetic */ MessageEvent j;

            public a(String str, MessageEvent messageEvent) {
                this.i = str;
                this.j = messageEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                WearableListenerService.this.onMessageReceived(this.i, this.j);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ Node i;

            public b(Node node) {
                this.i = node;
            }

            @Override // java.lang.Runnable
            public void run() {
                WearableListenerService.this.onPeerConnected(this.i);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ Node i;

            public c(Node node) {
                this.i = node;
            }

            @Override // java.lang.Runnable
            public void run() {
                WearableListenerService.this.onPeerDisconnected(this.i);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ FileTransferTask i;

            public d(FileTransferTask fileTransferTask) {
                this.i = fileTransferTask;
            }

            @Override // java.lang.Runnable
            public void run() {
                yn7 fileTaskInfo = this.i.toFileTaskInfo();
                String nodeId = this.i.getNodeId();
                io7.a().b(nodeId, fileTaskInfo);
                WearableListenerService.this.c(nodeId, fileTaskInfo);
            }
        }

        public class e implements Runnable {
            public final /* synthetic */ FileTransferTask i;

            public e(FileTransferTask fileTransferTask) {
                this.i = fileTransferTask;
            }

            @Override // java.lang.Runnable
            public void run() {
                yn7 fileTaskInfo = this.i.toFileTaskInfo();
                String nodeId = this.i.getNodeId();
                io7.a().d(nodeId, fileTaskInfo);
                WearableListenerService.this.a(nodeId, fileTaskInfo);
            }
        }

        public class f implements Runnable {
            public final /* synthetic */ FileTransferTask i;

            public f(FileTransferTask fileTransferTask) {
                this.i = fileTransferTask;
            }

            @Override // java.lang.Runnable
            public void run() {
                yn7 fileTaskInfo = this.i.toFileTaskInfo();
                String nodeId = this.i.getNodeId();
                io7.a().c(nodeId, fileTaskInfo.h());
                WearableListenerService.this.b(nodeId, fileTaskInfo);
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void checkFileInfo(FileTransferTask fileTransferTask) throws RemoteException {
            sd7.a(fileTransferTask);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onMessageReceived(String str, MessageEvent messageEvent) throws PackageManager.NameNotFoundException, SecurityException, RemoteException {
            r6p.a("WearableListenerService", "onMessageReceived " + messageEvent);
            WearableListenerService.this.h();
            synchronized (WearableListenerService.this.j) {
                WearableListenerService.this.m.post(new a(str, messageEvent));
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onPeerConnected(Node node) throws PackageManager.NameNotFoundException, SecurityException, RemoteException {
            r6p.a("WearableListenerService", "onPeerConnected");
            WearableListenerService.this.h();
            synchronized (WearableListenerService.this.j) {
                WearableListenerService.this.m.post(new b(node));
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onPeerDisconnected(Node node) throws PackageManager.NameNotFoundException, SecurityException, RemoteException {
            r6p.a("WearableListenerService", "onPeerDisconnected");
            WearableListenerService.this.h();
            synchronized (WearableListenerService.this.j) {
                WearableListenerService.this.m.post(new c(node));
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onTransferComplete(FileTransferTask fileTransferTask) throws PackageManager.NameNotFoundException, SecurityException, RemoteException {
            WearableListenerService.this.h();
            synchronized (WearableListenerService.this.j) {
                WearableListenerService.this.m.post(new f(fileTransferTask));
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onTransferProgress(FileTransferTask fileTransferTask) throws PackageManager.NameNotFoundException, SecurityException, RemoteException {
            WearableListenerService.this.h();
            synchronized (WearableListenerService.this.j) {
                WearableListenerService.this.m.post(new e(fileTransferTask));
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
        public void onTransferRequested(FileTransferTask fileTransferTask) throws PackageManager.NameNotFoundException, SecurityException, RemoteException {
            WearableListenerService.this.h();
            synchronized (WearableListenerService.this.j) {
                WearableListenerService.this.m.post(new d(fileTransferTask));
            }
        }

        private WearableListener() {
        }
    }

    public final class a extends Handler {
        public boolean a;
        public final b b;

        public a(Looper looper) {
            super(looper);
            this.a = false;
            this.b = new b();
        }

        public final synchronized void b() {
            r6p.a("WearableListenerService", "acquireL");
            if (!this.a) {
                WearableListenerService wearableListenerService = WearableListenerService.this;
                wearableListenerService.bindService(wearableListenerService.l, this.b, 1);
                this.a = true;
            }
        }

        public final void c() {
            getLooper().quit();
            d("quit");
        }

        public final synchronized void d(String str) {
            r6p.a("WearableListenerService", "releaseL:" + str);
            if (this.a) {
                try {
                    WearableListenerService.this.unbindService(this.b);
                } catch (RuntimeException e) {
                    r6p.l("WearableListenerService", "Exception when unbinding from local service", e);
                }
                this.a = false;
            }
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            b();
            try {
                super.dispatchMessage(message);
            } finally {
                if (!hasMessages(0)) {
                    d("dispatch");
                }
            }
        }
    }

    public final class b implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        public b() {
        }
    }

    @Override // com.oplus.wearable.linkservice.sdk.a.InterfaceC0602a
    public void a(String str, yn7 yn7Var) {
    }

    @Override // com.oplus.wearable.linkservice.sdk.a.InterfaceC0602a
    public void b(String str, yn7 yn7Var) {
    }

    @Override // com.oplus.wearable.linkservice.sdk.a.InterfaceC0602a
    public void c(String str, yn7 yn7Var) {
    }

    public final void h() throws PackageManager.NameNotFoundException, SecurityException {
        int callingUid = Binder.getCallingUid();
        try {
            ApplicationInfo applicationInfo = getPackageManager().getApplicationInfo(getPackageName(), 0);
            if (applicationInfo != null) {
                if (applicationInfo.uid == callingUid) {
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            r6p.k("WearableListenerService", "securityCheck: not find self package " + getPackageName());
        }
        if (callingUid != this.i) {
            if (!i(callingUid)) {
                throw new SecurityException("Caller is not Open Wear Service");
            }
            this.i = callingUid;
        }
    }

    public final boolean i(int i) {
        PackageManager packageManager = getPackageManager();
        if (packageManager == null) {
            r6p.b("WearableListenerService", "verifyPackage: PackageManager is null");
            return false;
        }
        String[] packagesForUid = packageManager.getPackagesForUid(i);
        if (packagesForUid == null || packagesForUid.length == 0) {
            r6p.b("WearableListenerService", "verifyPackage: Not fount package for Uid[" + i + "]");
            return false;
        }
        for (String str : packagesForUid) {
            if (TextUtils.equals(str, BuildConfig.APPLICATION_ID)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (intent == null) {
            r6p.b("WearableListenerService", "onBind: Intent is null");
            return null;
        }
        if (TextUtils.equals(intent.getAction(), "com.heytap.wearable.linkservice.international.BIND_LISTENER")) {
            return this.k;
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        r6p.a("WearableListenerService", "onCreate");
        this.k = new WearableListener();
        HandlerThread handlerThread = new HandlerThread("WearableListenerService");
        handlerThread.start();
        this.m = new a(handlerThread.getLooper());
        ComponentName componentName = new ComponentName(this, getClass().getName());
        Intent intent = new Intent("com.heytap.wearable.linkservice.international.BIND_LISTENER");
        this.l = intent;
        intent.setComponent(componentName);
    }

    @Override // android.app.Service
    public void onDestroy() {
        r6p.a("WearableListenerService", "onDestroy");
        synchronized (this.j) {
            this.m.c();
        }
        super.onDestroy();
    }

    @Override // com.oplus.wearable.linkservice.sdk.b.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
    }

    @Override // com.oplus.wearable.linkservice.sdk.c.a
    public void onPeerConnected(@NonNull Node node) {
    }

    @Override // com.oplus.wearable.linkservice.sdk.c.a
    public void onPeerDisconnected(@NonNull Node node) {
    }
}
