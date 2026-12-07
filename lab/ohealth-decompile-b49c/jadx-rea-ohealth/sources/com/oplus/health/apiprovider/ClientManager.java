package com.oplus.health.apiprovider;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Process;
import android.os.RemoteException;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.heytap.health.annotation.ProcessName;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.d6l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j3f;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.qf0;
import com.oplus.health.apiprovider.IServiceCallback;
import com.oplus.health.apiprovider.a;
import com.oplus.health.apiprovider.host.ServiceManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Keep
/* loaded from: classes7.dex */
public class ClientManager {
    private static final String TAG = "ClientManager";
    private static ClientManager mClientManager;
    private final j3f mHelper;
    private String mPackageName;
    private final ProcessName mProcessName;
    private final ProcessReceiver mProcessReceiver;
    private final ReentrantReadWriteLock.ReadLock mReadLock;
    private final ReentrantReadWriteLock.WriteLock mWriteLock;
    private final com.oplus.health.apiprovider.a<String, IInterface> mServiceCache = new com.oplus.health.apiprovider.a<>(new a.b() { // from class: com.oplus.aiunit.vision.i93
        @Override // com.oplus.health.apiprovider.a.b
        public final IBinder a(Object obj) {
            return ((IInterface) obj).asBinder();
        }
    });
    private final Set<b> mDumpables = new HashSet();
    private final HashMap<String, qf0> mConfigMap = new HashMap<>();
    private final HashMap<String, ProcessName> mDynamicService = new HashMap<>();
    private final Set<d> mOnServiceStatusListener = new HashSet();
    private final Set<c> mOnBinderFirstGet = new HashSet();
    private final IServiceCallback mServiceCallback = new IServiceCallback.Stub() { // from class: com.oplus.health.apiprovider.ClientManager.1
        @Override // com.oplus.health.apiprovider.IServiceCallback
        public String dumpWithParam(String[] strArr) throws IOException, RemoteException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            PrintWriter printWriter = new PrintWriter(byteArrayOutputStream);
            try {
                printWriter.append((CharSequence) "====####==== dump pid=").append((CharSequence) String.valueOf(Process.myPid())).append((CharSequence) " mPackage=").append((CharSequence) ClientManager.this.mPackageName).append((CharSequence) "\n");
                for (b bVar : ClientManager.this.mDumpables) {
                    printWriter.append((CharSequence) "dump with ").append((CharSequence) String.valueOf(bVar)).append((CharSequence) "\n");
                    bVar.dumpWithParam(printWriter, strArr);
                }
            } catch (Exception e) {
                printWriter.append((CharSequence) "    ERROE:").append((CharSequence) "\n");
                f2b.g(ClientManager.TAG, "Exception e" + e.getMessage());
            } finally {
                printWriter.close();
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
            }
            printWriter.flush();
            String string = byteArrayOutputStream.toString();
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused2) {
            }
            return string;
        }

        @Override // com.oplus.health.apiprovider.IServiceCallback
        public void onRemoteDied(String str) throws RemoteException {
            HashSet hashSet;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ClientManager.this.mConfigMap.entrySet()) {
                if (((qf0) entry.getValue()).c.mPName.equals(str)) {
                    arrayList.add((String) entry.getKey());
                }
            }
            synchronized (ClientManager.this.mDynamicService) {
                try {
                    for (Map.Entry entry2 : ClientManager.this.mDynamicService.entrySet()) {
                        if (((ProcessName) entry2.getValue()).mPName.equals(str)) {
                            arrayList.add((String) entry2.getKey());
                        }
                    }
                } finally {
                }
            }
            f2b.v(ClientManager.TAG, "onRemoteDied: " + str + " " + arrayList);
            synchronized (ClientManager.this.mServiceCache) {
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        onServiceRemoved((String) it.next(), str);
                    }
                } finally {
                }
            }
            synchronized (ClientManager.this.mOnServiceStatusListener) {
                hashSet = new HashSet(ClientManager.this.mOnServiceStatusListener);
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((d) it2.next()).c(arrayList, ProcessName.getProcessNameByName(str));
            }
        }

        @Override // com.oplus.health.apiprovider.IServiceCallback
        public void onServiceAdd(String str, String str2) throws RemoteException {
            HashSet hashSet;
            f2b.v(ClientManager.TAG, "onServiceAdd: " + str);
            synchronized (ClientManager.this.mOnServiceStatusListener) {
                hashSet = new HashSet(ClientManager.this.mOnServiceStatusListener);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                try {
                    ((d) it.next()).a(str, ProcessName.getProcessNameByName(str2));
                } catch (Exception e) {
                    f2b.v(ClientManager.TAG, "onServiceAdd: error " + str + Consistents.SPLIT_DOS + e.getMessage());
                }
            }
        }

        @Override // com.oplus.health.apiprovider.IServiceCallback
        public void onServiceRemoved(String str, String str2) throws RemoteException {
            HashSet hashSet;
            f2b.v(ClientManager.TAG, "onServiceRemoved: " + str);
            try {
                ClientManager.this.mWriteLock.lock();
                ClientManager.this.mServiceCache.g(str);
                synchronized (ClientManager.this.mDynamicService) {
                    ClientManager.this.mDynamicService.remove(str);
                }
                ClientManager.this.mWriteLock.unlock();
                synchronized (ClientManager.this.mOnServiceStatusListener) {
                    hashSet = new HashSet(ClientManager.this.mOnServiceStatusListener);
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    try {
                        ((d) it.next()).d(str, ProcessName.getProcessNameByName(str2));
                    } catch (Exception e) {
                        f2b.v(ClientManager.TAG, "onServiceRemoved: error " + str + Consistents.SPLIT_DOS + e.getMessage());
                    }
                }
            } catch (Throwable th) {
                ClientManager.this.mWriteLock.unlock();
                throw th;
            }
        }
    };

    public interface a<T> {
        T a(IBinder iBinder);
    }

    public interface b {
        void dumpWithParam(PrintWriter printWriter, String[] strArr);
    }

    public interface c {
        void a(String str, ProcessName processName);
    }

    public interface d {
        void a(String str, ProcessName processName);

        void c(List<String> list, ProcessName processName);

        void d(String str, ProcessName processName);
    }

    public ClientManager() {
        ArrayList<qf0> arrayList = new ArrayList();
        d6l.b(jf8.a(), arrayList);
        for (qf0 qf0Var : arrayList) {
            this.mConfigMap.put(qf0Var.b, qf0Var);
        }
        Context contextA = jf8.a();
        this.mPackageName = contextA.getPackageName();
        j3f j3fVar = new j3f(contextA, contextA.getPackageName(), this.mServiceCallback);
        this.mHelper = j3fVar;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mReadLock = reentrantReadWriteLock.readLock();
        this.mWriteLock = reentrantReadWriteLock.writeLock();
        this.mProcessReceiver = new ProcessReceiver(j3fVar);
        this.mProcessName = ProcessName.getProcessNameByName(c0f.a().replace(this.mPackageName, ""));
    }

    public static ClientManager getInstance() {
        if (mClientManager == null) {
            synchronized (ClientManager.class) {
                try {
                    if (mClientManager == null) {
                        mClientManager = new ClientManager();
                    }
                } finally {
                }
            }
        }
        return mClientManager;
    }

    @Nullable
    private <T extends IInterface> T getService(String str, ProcessName processName, @Nullable Semaphore semaphore, boolean z, a<T> aVar) {
        boolean zPingBinder;
        HashSet hashSet;
        try {
            this.mReadLock.lock();
            T tA = (T) this.mServiceCache.d(str);
            if (tA != null) {
                zPingBinder = tA.asBinder().pingBinder();
                f2b.o(TAG, "getService name:" + str + ",pingBinder:" + zPingBinder);
                if (!zPingBinder) {
                    try {
                        this.mWriteLock.lock();
                        this.mServiceCache.g(str);
                        this.mWriteLock.unlock();
                        tA = null;
                    } finally {
                    }
                }
            } else {
                zPingBinder = true;
            }
            if (tA == null) {
                IServiceManager serviceManager = this.mProcessName == processName ? ServiceManager.getInstance(jf8.a(), processName) : this.mHelper.f(processName, z, zPingBinder);
                try {
                    if (serviceManager != null) {
                        boolean zTryAcquire = semaphore != null ? semaphore.tryAcquire() : false;
                        try {
                            tA = aVar.a(serviceManager.getService(str, z));
                        } finally {
                            if (zTryAcquire) {
                                semaphore.release();
                            }
                        }
                    } else {
                        f2b.o(TAG, "getService: ism is null " + str);
                    }
                    if (tA == null) {
                        return tA;
                    }
                    try {
                        this.mWriteLock.lock();
                        if (this.mServiceCache.d(str) == null) {
                            this.mServiceCache.f(str, tA);
                            synchronized (this.mOnBinderFirstGet) {
                                hashSet = new HashSet(this.mOnBinderFirstGet);
                            }
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                ((c) it.next()).a(str, processName);
                            }
                        }
                        return tA;
                    } finally {
                    }
                } catch (RemoteException e) {
                    f2b.v(TAG, "getService: exception " + e);
                }
            }
            return tA;
        } finally {
            this.mReadLock.unlock();
        }
    }

    public void addDumpables(b bVar) {
        this.mDumpables.add(bVar);
    }

    public void addDynamicService(String str, ProcessName processName, IBinder iBinder) {
        IServiceManager iServiceManagerE = this.mHelper.e(processName, true);
        try {
            if (iServiceManagerE != null) {
                iServiceManagerE.addService(str, iBinder);
                synchronized (this.mDynamicService) {
                    this.mDynamicService.put(str, processName);
                }
                return;
            }
            f2b.o(TAG, "addService: ism is null " + str);
        } catch (RemoteException e) {
            f2b.v(TAG, "addService: exception " + e);
        }
    }

    public void addOnBinderFirstGetListener(c cVar) {
        synchronized (this.mOnBinderFirstGet) {
            this.mOnBinderFirstGet.add(cVar);
        }
    }

    public void addServiceStatusListener(d dVar) {
        synchronized (this.mOnServiceStatusListener) {
            this.mOnServiceStatusListener.add(dVar);
        }
    }

    @Nullable
    public <T extends IInterface> T getBuildService(String str, a<T> aVar) {
        return (T) getBuildService(str, true, aVar);
    }

    public HashMap<String, qf0> getConfigMap() {
        return this.mConfigMap;
    }

    @Nullable
    public <T extends IInterface> T getDynamicService(String str, ProcessName processName, boolean z, a<T> aVar) {
        return (T) getService(str, processName, null, z, aVar);
    }

    public j3f getHelper() {
        return this.mHelper;
    }

    public void init(Context context) {
        this.mProcessReceiver.b(context);
    }

    public void removeBuildService(String str) {
        qf0 qf0Var = this.mConfigMap.get(str);
        if (qf0Var == null) {
            return;
        }
        removeService(str, qf0Var.c);
    }

    public void removeDumpables(b bVar) {
        this.mDumpables.remove(bVar);
    }

    public void removeService(String str, ProcessName processName) {
        IServiceManager iServiceManagerE = this.mHelper.e(processName, false);
        try {
            if (iServiceManagerE != null) {
                iServiceManagerE.removeService(str);
                return;
            }
            f2b.o(TAG, "removeService: ism is null " + str);
        } catch (RemoteException e) {
            f2b.v(TAG, "removeService: exception " + e);
        }
    }

    public void removeServiceStatusListener(d dVar) {
        synchronized (this.mOnServiceStatusListener) {
            this.mOnServiceStatusListener.remove(dVar);
        }
    }

    @Nullable
    public <T extends IInterface> T getBuildService(String str, boolean z, a<T> aVar) {
        qf0 qf0Var = this.mConfigMap.get(str);
        if (qf0Var != null) {
            return (T) getService(str, qf0Var.c, qf0Var.d, z, aVar);
        }
        f2b.g(TAG, "getBuildService: apiConfig is null " + this.mConfigMap);
        return null;
    }
}
