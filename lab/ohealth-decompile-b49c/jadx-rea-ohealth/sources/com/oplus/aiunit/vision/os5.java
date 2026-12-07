package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.device.aidl.IDataSync;
import com.heytap.device.aidl.SyncDataParam;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.health.apiprovider.ClientManager;
import java.util.concurrent.ExecutorService;

/* loaded from: classes8.dex */
public class os5 {
    public static final ExecutorService a = iw8.a("DataSyncService");

    public static /* synthetic */ void a(SyncDataParam syncDataParam) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        boolean z = userDeviceInfoH == null;
        f2b.o("DataSyncService", "Call sync data, param=" + syncDataParam.toString());
        if (z) {
            f2b.o("DataSyncService", " Current connected device is null ");
            return;
        }
        if (!userDeviceInfoH.isConnect()) {
            f2b.o("DataSyncService", " the device is disconnect ");
            return;
        }
        IDataSync iDataSyncB = b();
        if (iDataSyncB == null) {
            f2b.g("DataSyncService", " get data sync service is null ");
            return;
        }
        try {
            iDataSyncB.syncByParam(syncDataParam);
        } catch (RemoteException e) {
            f2b.g("DataSyncService", "On call data sync error --> " + e.getMessage());
        }
    }

    public static IDataSync b() {
        return (IDataSync) ClientManager.getInstance().getBuildService("device_data_sync_api", new ClientManager.a() { // from class: com.oplus.aiunit.vision.ns5
            @Override // com.oplus.health.apiprovider.ClientManager.a
            public final Object a(IBinder iBinder) {
                return IDataSync.Stub.asInterface(iBinder);
            }
        });
    }

    public static boolean c() {
        IDataSync iDataSyncB = b();
        if (iDataSyncB == null) {
            f2b.g("DataSyncService", " get sport relative data in syncing service is null ");
            return false;
        }
        try {
            return iDataSyncB.isSportRelativeDataInSyncing();
        } catch (RemoteException e) {
            f2b.g("DataSyncService", "On get sport relative data in syncing  error --> " + e.getMessage());
            return false;
        }
    }

    public static void d(String str) {
        IDataSync iDataSyncB = b();
        if (iDataSyncB == null) {
            f2b.g("DataSyncService", " get sport relative data in syncing service is null ");
            return;
        }
        try {
            iDataSyncB.onDeviceConnected(str);
        } catch (RemoteException e) {
            f2b.g("DataSyncService", "On get sport relative data in syncing  error --> " + e.getMessage());
        }
    }

    public static void e(String str) {
        IDataSync iDataSyncB = b();
        if (iDataSyncB == null) {
            f2b.g("DataSyncService", " get sport relative data in syncing service is null ");
            return;
        }
        try {
            iDataSyncB.onDeviceDisconnect(str);
        } catch (RemoteException e) {
            f2b.g("DataSyncService", "On get sport relative data in syncing  error --> " + e.getMessage());
        }
    }

    public static void f(int i, int i2, boolean z, int i3) {
        SyncDataParam syncDataParam = new SyncDataParam();
        syncDataParam.setSyncType(1);
        syncDataParam.setStartTime(i);
        syncDataParam.setEndTime(i2);
        syncDataParam.setAutoSync(z);
        syncDataParam.setTriggerType(i3);
        i(syncDataParam);
    }

    public static void g(boolean z, int i) {
        f(-1, -1, z, i);
    }

    public static void h(int i, int... iArr) {
        SyncDataParam syncDataParam = new SyncDataParam();
        syncDataParam.setSyncType(2);
        syncDataParam.setDataTypeList(iArr);
        syncDataParam.setTriggerType(i);
        i(syncDataParam);
    }

    public static void i(final SyncDataParam syncDataParam) {
        a.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ms5
            @Override // java.lang.Runnable
            public final void run() {
                os5.a(syncDataParam);
            }
        });
    }
}
