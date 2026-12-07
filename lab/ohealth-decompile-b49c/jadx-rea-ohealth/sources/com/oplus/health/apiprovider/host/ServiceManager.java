package com.oplus.health.apiprovider.host;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.ExoPlayer;
import com.heytap.health.annotation.ProcessName;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.d6l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kw9;
import com.oplus.aiunit.vision.nbn;
import com.oplus.aiunit.vision.qf0;
import com.oplus.aiunit.vision.vo9;
import com.oplus.health.apiprovider.IServiceCallback;
import com.oplus.health.apiprovider.IServiceManager;
import com.oplus.health.apiprovider.ProcessReceiver;
import com.oplus.health.apiprovider.a;
import com.oplus.health.apiprovider.host.ServiceManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Consumer;

/* loaded from: classes7.dex */
public class ServiceManager extends IServiceManager.Stub {
    private static ServiceManager sInstance;
    private final String TAG;
    private final ProcessName mProcessName;
    private final ReentrantReadWriteLock.ReadLock mReadLock;
    private final ReentrantReadWriteLock.WriteLock mWriteLock;
    private final com.oplus.health.apiprovider.a<String, IBinder> mCache = new com.oplus.health.apiprovider.a<>(new a.b() { // from class: com.oplus.aiunit.vision.w3i
        @Override // com.oplus.health.apiprovider.a.b
        public final IBinder a(Object obj) {
            return ServiceManager.c((IBinder) obj);
        }
    });
    private final RemoteCallbackList<IServiceCallback> mCallbackList = new RemoteCallbackList<>();
    private final Map<String, kw9> mIServiceRecorderMap = new HashMap();
    private final Map<String, Class<? extends vo9<? extends IInterface>>> mStaticConfig = new HashMap();
    private final Map<String, Integer> callbackServiceAddMap = new HashMap();

    public static class a {
        public String a;
        public String b;
        public int c;
        public int d;

        public a(String str, String str2, int i, int i2) {
            this.a = str;
            this.b = str2;
            this.c = i;
            this.d = i2;
        }

        @NonNull
        public String toString() {
            return "pid=" + this.c + " uid=" + this.d + " pkg=" + this.a + " processName=" + this.b;
        }
    }

    private ServiceManager(Context context, ProcessName processName) {
        this.TAG = "SManager@" + processName;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadLock = reentrantReadWriteLock.readLock();
        this.mWriteLock = reentrantReadWriteLock.writeLock();
        this.mProcessName = processName;
        ArrayList<qf0> arrayList = new ArrayList();
        d6l.b(context, arrayList);
        for (qf0 qf0Var : arrayList) {
            if (this.mProcessName == qf0Var.c) {
                registerService(qf0Var);
            }
        }
        ProcessReceiver.d(context, processName);
    }

    public static /* synthetic */ IBinder c(IBinder iBinder) {
        return iBinder;
    }

    public static synchronized ServiceManager getInstance(Context context, ProcessName processName) {
        try {
            if (sInstance == null) {
                sInstance = new ServiceManager(context, processName);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addCallback$4(int i, String str) {
        f2b.c(this.TAG, "addCallback notifyServiceAdded:" + str + " getCallingPid:" + i);
        notifyServiceAdded(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addCallback$5(final int i) {
        this.mCache.e(new Consumer() { // from class: com.oplus.aiunit.vision.s3i
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.i.lambda$addCallback$4(i, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyServiceAdded$1(String str, IServiceCallback iServiceCallback) {
        ProcessName processName;
        try {
            if (TextUtils.isEmpty(str) || (processName = this.mProcessName) == null || TextUtils.isEmpty(processName.mPName)) {
                return;
            }
            iServiceCallback.onServiceAdd(str, this.mProcessName.mPName);
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyServiceRemoved$2(IServiceCallback iServiceCallback, String str) {
        try {
            iServiceCallback.onServiceRemoved(str, this.mProcessName.mPName);
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeService$3(IServiceCallback iServiceCallback, String str) {
        try {
            iServiceCallback.onServiceRemoved(str, this.mProcessName.mPName);
        } catch (RemoteException unused) {
        }
    }

    @Override // com.oplus.health.apiprovider.IServiceManager
    public void addCallback(String str, String str2, IServiceCallback iServiceCallback) throws RemoteException {
        final int callingPid = Binder.getCallingPid();
        this.mCallbackList.register(iServiceCallback, new a(str, str2, callingPid, Binder.getCallingUid()));
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.y3i
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$addCallback$5(callingPid);
            }
        });
    }

    @Override // com.oplus.health.apiprovider.IServiceManager
    public void addService(String str, IBinder iBinder) throws RemoteException {
        f2b.o(this.TAG, "addService: name=" + str + " binder=" + iBinder + " pid=" + Binder.getCallingPid());
        try {
            this.mWriteLock.lock();
            f2b.o(this.TAG, "addService: mCache#put(" + str + "#" + Integer.toHexString(iBinder.hashCode()) + ")");
            this.mCache.f(str, iBinder);
            this.mWriteLock.unlock();
            notifyServiceAdded(str);
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    @Override // android.os.Binder
    @SuppressLint({"HealthLint_ExceptionPrintDetector"})
    public void dump(@NonNull FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        RemoteCallbackList<IServiceCallback> remoteCallbackList;
        printWriter.println("mCache: " + this.mCache.h());
        if (strArr != null && strArr.length != 0) {
            String str = strArr[0];
            kw9 kw9Var = this.mIServiceRecorderMap.get(str);
            printWriter.println("dump of RECORDER " + str + " -> " + kw9Var);
            if (kw9Var == null) {
                printWriter.println("not find RECORDER " + str);
                return;
            }
            String[] strArr2 = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
            printWriter.println(">>> " + str + " => " + kw9Var.c() + " args=" + Arrays.toString(strArr2));
            try {
                kw9Var.b(printWriter, strArr2);
            } catch (Exception e) {
                printWriter.println(" exception :" + e.getMessage() + "\n" + f2b.m(e));
            }
            printWriter.println("<<< " + str);
            return;
        }
        printWriter.println("mStaticConfig: " + this.mStaticConfig.size());
        for (Map.Entry<String, Class<? extends vo9<? extends IInterface>>> entry : this.mStaticConfig.entrySet()) {
            printWriter.println("  " + entry.getKey() + "  ->  " + entry.getValue());
        }
        ArrayList arrayList = new ArrayList();
        d6l.b(jf8.a(), arrayList);
        printWriter.println("mNameToService: " + arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            printWriter.println((qf0) it.next());
        }
        for (Map.Entry<String, kw9> entry2 : this.mIServiceRecorderMap.entrySet()) {
            String key = entry2.getKey();
            kw9 value = entry2.getValue();
            vo9<? extends IInterface> vo9VarC = value.c();
            if (vo9VarC != null) {
                printWriter.println(">>> " + key + " => " + vo9VarC);
                try {
                    value.b(printWriter, strArr);
                } catch (Exception e2) {
                    printWriter.println(" exception :" + e2.getMessage() + "\n" + f2b.m(e2));
                }
                printWriter.println("<<< " + key);
            }
        }
        synchronized (this.mCallbackList) {
            try {
                try {
                    try {
                        int iBeginBroadcast = this.mCallbackList.beginBroadcast();
                        for (int i = 0; i < iBeginBroadcast; i++) {
                            printWriter.append("DUMP REMOTE: ").append((CharSequence) String.valueOf(this.mCallbackList.getBroadcastCookie(i))).append("\n");
                            try {
                                printWriter.println(((IServiceCallback) this.mCallbackList.getBroadcastItem(i)).dumpWithParam(strArr));
                            } catch (RemoteException unused) {
                                printWriter.append("dump remote failed");
                            }
                        }
                        remoteCallbackList = this.mCallbackList;
                    } catch (Throwable th) {
                        this.mCallbackList.finishBroadcast();
                        throw th;
                    }
                } catch (Exception unused2) {
                    remoteCallbackList = this.mCallbackList;
                }
                remoteCallbackList.finishBroadcast();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x01e0: IF  (r9 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:58:0x01e6, block:B:56:0x01e0 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x01f4: IF  (r9 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:63:0x01fa, block:B:61:0x01f4 */
    @Override // com.oplus.health.apiprovider.IServiceManager
    public IBinder getService(String str, boolean z) {
        Object obj;
        int iHashCode;
        long jCurrentTimeMillis;
        IBinder iBinderD;
        String str2;
        StringBuilder sb;
        Throwable th;
        Class<? extends vo9<? extends IInterface>> cls;
        f2b.o(this.TAG, "getService: name=" + str + " pid=" + Binder.getCallingPid() + " autoCreate=" + z);
        try {
            this.mReadLock.lock();
            IBinder iBinderD2 = this.mCache.d(str);
            if (iBinderD2 != null) {
                return iBinderD2;
            }
            vo9<? extends IInterface> vo9VarD = null;
            if (!z) {
                return null;
            }
            f2b.o(this.TAG, "getService: create(" + str + ") lockCount=" + this.mWriteLock.getHoldCount());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.TAG);
            sb2.append(" create: ");
            sb2.append(str);
            nbn.b(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, sb2.toString());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
            } catch (Exception e) {
                f2b.v(this.TAG, "getService: (" + str + ") ex=" + e);
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                iHashCode = iBinderD != null ? iBinderD.hashCode() : 0;
                str2 = this.TAG;
                sb = new StringBuilder();
            }
            try {
                try {
                    this.mWriteLock.lock();
                    iBinderD = this.mCache.d(str);
                    if (iBinderD != null) {
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                        int iHashCode2 = iBinderD.hashCode();
                        f2b.o(this.TAG, "getService: mCache#put(" + str + "#" + Integer.toHexString(iHashCode2) + ") delay=" + jCurrentTimeMillis3);
                        nbn.d();
                        return iBinderD;
                    }
                    try {
                        kw9 kw9Var = this.mIServiceRecorderMap.get(str);
                        if (kw9Var == null && (cls = this.mStaticConfig.get(str)) != null) {
                            kw9Var = new kw9(str, cls);
                            this.mIServiceRecorderMap.put(str, kw9Var);
                        }
                        this.mWriteLock.unlock();
                        if (kw9Var != null) {
                            vo9VarD = kw9Var.d(jf8.a());
                        } else {
                            f2b.v(this.TAG, "getService: (" + str + ") recorder is null");
                        }
                        if (vo9VarD != null) {
                            iBinderD = vo9VarD.c().asBinder();
                        } else {
                            f2b.v(this.TAG, "getService: (" + str + ") iService is null");
                        }
                        if (iBinderD != null) {
                            try {
                                this.mWriteLock.lock();
                                this.mCache.f(str, iBinderD);
                                try {
                                    notifyServiceAdded(str);
                                } catch (Exception e2) {
                                    f2b.v(this.TAG, "getService: notifyServiceAdded(" + str + ") ex=" + e2);
                                }
                            } finally {
                                this.mWriteLock.unlock();
                            }
                        }
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        iHashCode = iBinderD != null ? iBinderD.hashCode() : 0;
                        str2 = this.TAG;
                        sb = new StringBuilder();
                        sb.append("getService: mCache#put(");
                        sb.append(str);
                        sb.append("#");
                        sb.append(Integer.toHexString(iHashCode));
                        sb.append(") delay=");
                        sb.append(jCurrentTimeMillis);
                        f2b.o(str2, sb.toString());
                        nbn.d();
                        return iBinderD;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis2;
                    iHashCode = obj != null ? obj.hashCode() : 0;
                    f2b.o(this.TAG, "getService: mCache#put(" + str + "#" + Integer.toHexString(iHashCode) + ") delay=" + jCurrentTimeMillis4);
                    nbn.d();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } finally {
            this.mReadLock.unlock();
        }
    }

    @Override // com.oplus.health.apiprovider.IServiceManager
    public boolean hasService(String str) {
        return this.mCache.c(str) || this.mIServiceRecorderMap.containsKey(str) || this.mStaticConfig.containsKey(str);
    }

    public void notifyServiceAdded(final String str) {
        synchronized (this.mCallbackList) {
            try {
                try {
                    int iBeginBroadcast = this.mCallbackList.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        final IServiceCallback iServiceCallback = (IServiceCallback) this.mCallbackList.getBroadcastItem(i);
                        String str2 = str + ":" + ((a) this.mCallbackList.getBroadcastCookie(i)).c;
                        Integer orDefault = this.callbackServiceAddMap.getOrDefault(str2, 0);
                        if (orDefault != null && orDefault.intValue() == 0) {
                            this.callbackServiceAddMap.put(str2, Integer.valueOf(orDefault.intValue() + 1));
                            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.q3i
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.i.lambda$notifyServiceAdded$1(str, iServiceCallback);
                                }
                            });
                        }
                    }
                } finally {
                    this.mCallbackList.finishBroadcast();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void notifyServiceRemoved(final String str) {
        synchronized (this.mCallbackList) {
            try {
                try {
                    int iBeginBroadcast = this.mCallbackList.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        final IServiceCallback iServiceCallback = (IServiceCallback) this.mCallbackList.getBroadcastItem(i);
                        String str2 = str + ":" + ((a) this.mCallbackList.getBroadcastCookie(i)).c;
                        if (this.callbackServiceAddMap.getOrDefault(str2, 0).intValue() != 0) {
                            this.callbackServiceAddMap.put(str2, 0);
                        }
                        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.a4i
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.i.lambda$notifyServiceRemoved$2(iServiceCallback, str);
                            }
                        });
                    }
                    this.mCallbackList.finishBroadcast();
                } catch (Throwable th) {
                    this.mCallbackList.finishBroadcast();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void onTrimMemory(int i) {
    }

    public boolean registerService(qf0 qf0Var) {
        f2b.o(this.TAG, "registerService: name=" + qf0Var.b + " service=" + qf0Var.a);
        try {
            this.mWriteLock.lock();
            if (this.mIServiceRecorderMap.containsKey(qf0Var.b)) {
                this.mWriteLock.unlock();
                return false;
            }
            kw9 kw9Var = new kw9(qf0Var.b, qf0Var.a);
            f2b.o(this.TAG, "registerService: mIServiceRecorderMap#put " + kw9Var);
            this.mIServiceRecorderMap.put(qf0Var.b, kw9Var);
            this.mWriteLock.unlock();
            return true;
        } catch (Throwable th) {
            this.mWriteLock.unlock();
            throw th;
        }
    }

    public boolean registerStatic(String str, Class<? extends vo9<? extends IInterface>> cls) {
        if (this.mStaticConfig.containsKey(str)) {
            return false;
        }
        this.mStaticConfig.put(str, cls);
        return true;
    }

    @Override // com.oplus.health.apiprovider.IServiceManager
    public void removeService(final String str) throws RemoteException {
        f2b.o(this.TAG, "removeService: name=" + str + " pid=" + Binder.getCallingPid());
        synchronized (this.mCallbackList) {
            try {
                int iBeginBroadcast = this.mCallbackList.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    final IServiceCallback iServiceCallback = (IServiceCallback) this.mCallbackList.getBroadcastItem(i);
                    ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.u3i
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.lambda$removeService$3(iServiceCallback, str);
                        }
                    });
                }
            } finally {
                this.mCallbackList.finishBroadcast();
            }
        }
        kw9 kw9Var = this.mIServiceRecorderMap.get(str);
        if (kw9Var != null) {
            kw9Var.e(jf8.a());
        }
        f2b.o(this.TAG, "getService: remove(" + str + ")");
        this.mCache.g(str);
        notifyServiceRemoved(str);
    }
}
