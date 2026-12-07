package com.heytap.device.service;

import android.os.RemoteException;
import com.heytap.device.aidl.IDataSync;
import com.heytap.device.aidl.SyncDataParam;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.t25;
import com.oplus.aiunit.vision.z25;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* loaded from: classes8.dex */
public class DeviceDataSyncApiProviderImpl {
    public static volatile DeviceDataSyncApiProviderImpl c;
    public static z25 d;
    public final ExecutorService a = iw8.a("Data-Sync");
    public final IDataSync.Stub b = new AnonymousClass1();

    /* renamed from: com.heytap.device.service.DeviceDataSyncApiProviderImpl$1, reason: invalid class name */
    public class AnonymousClass1 extends IDataSync.Stub {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$syncByParam$0(SyncDataParam syncDataParam) {
            DeviceDataSyncApiProviderImpl.this.g(syncDataParam);
        }

        @Override // com.heytap.device.aidl.IDataSync
        public boolean isSportRelativeDataInSyncing() throws RemoteException {
            return DeviceDataSyncApiProviderImpl.d.h(5) || DeviceDataSyncApiProviderImpl.d.h(12) || DeviceDataSyncApiProviderImpl.d.h(9);
        }

        @Override // com.heytap.device.aidl.IDataSync
        public void onDeviceConnected(final String str) throws RemoteException {
            DeviceDataSyncApiProviderImpl.this.a.execute(new Runnable() { // from class: com.heytap.device.service.a
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceDataSyncApiProviderImpl.d.k(str);
                }
            });
        }

        @Override // com.heytap.device.aidl.IDataSync
        public void onDeviceDisconnect(final String str) throws RemoteException {
            DeviceDataSyncApiProviderImpl.this.a.execute(new Runnable() { // from class: com.heytap.device.service.b
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceDataSyncApiProviderImpl.d.l(str);
                }
            });
        }

        @Override // com.heytap.device.aidl.IDataSync
        public void syncByParam(final SyncDataParam syncDataParam) throws RemoteException {
            DeviceDataSyncApiProviderImpl.this.a.execute(new Runnable() { // from class: com.heytap.device.service.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.lambda$syncByParam$0(syncDataParam);
                }
            });
        }
    }

    public DeviceDataSyncApiProviderImpl() {
        d = z25.g();
    }

    public static DeviceDataSyncApiProviderImpl f() {
        if (c == null) {
            synchronized (DeviceDataSyncApiProviderImpl.class) {
                try {
                    if (c == null) {
                        c = new DeviceDataSyncApiProviderImpl();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void d(PrintWriter printWriter, String[] strArr) {
        try {
            printWriter.println("Data-sync: " + this.b.toString());
        } catch (Exception e) {
            f2b.g("Data-Sync", "[dump] --> " + e.getMessage());
        }
    }

    public IDataSync.Stub e() {
        return this.b;
    }

    public final void g(SyncDataParam syncDataParam) {
        try {
            int syncType = syncDataParam.getSyncType();
            if (syncType == 1) {
                d.o(syncDataParam.getTriggerType());
                return;
            }
            if (syncType == 2) {
                int[] dataTypeList = syncDataParam.getDataTypeList();
                if (dataTypeList != null) {
                    d.s(syncDataParam.getTriggerType(), i(dataTypeList));
                    return;
                }
                return;
            }
            if (syncType != 3) {
                if (syncType != 4) {
                    return;
                }
                h(syncDataParam.getRandomSyncCount());
                return;
            }
            int i = syncDataParam.getDataTypeList()[0];
            if (i != 0 && syncDataParam.getStartTime() != -1 && syncDataParam.getEndTime() != -1) {
                d.r(i, syncDataParam.getStartTime(), syncDataParam.getEndTime(), syncDataParam.getTriggerType());
                return;
            }
            f2b.g("Data-Sync", "Sync for custom time param error, param=" + syncDataParam);
        } catch (Throwable th) {
            f2b.g("Data-Sync", "Handle sync intent fail=" + th);
        }
    }

    public final void h(int i) {
        ip4 ip4Var = lo4.managerApi;
        if (ip4Var.isStubModule()) {
            f2b.o("Data-Sync", "Stub module not support random sync");
            return;
        }
        List<Integer> listI4 = t25.a(ip4Var.getCurrentConnectId()).i4();
        if (listI4 == null) {
            f2b.o("Data-Sync", "Device  not support random sync, fix it");
            return;
        }
        Random random = new Random();
        int size = listI4.size();
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < listI4.size(); i3++) {
                int iNextInt = random.nextInt(size);
                if (!arrayList.contains(listI4.get(iNextInt))) {
                    arrayList.add(listI4.get(iNextInt));
                }
            }
            f2b.c("Data-Sync", "Random fetch type is=" + arrayList + ", requestIndex=" + i2);
            d.s(1, arrayList);
        }
    }

    public final List<Integer> i(int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }
}
