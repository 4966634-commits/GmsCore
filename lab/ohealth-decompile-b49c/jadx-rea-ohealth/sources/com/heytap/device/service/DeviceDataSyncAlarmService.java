package com.heytap.device.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.heytap.device.aidl.IDataSyncAlarm;
import com.heytap.health.base.base.BaseService;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.n25;

/* loaded from: classes8.dex */
public class DeviceDataSyncAlarmService extends BaseService {
    public final IDataSyncAlarm.Stub i = new IDataSyncAlarm.Stub() { // from class: com.heytap.device.service.DeviceDataSyncAlarmService.1
        @Override // com.heytap.device.aidl.IDataSyncAlarm
        public void updateDataSyncAlarm() throws RemoteException {
            n25.a().b();
        }
    };

    public class a implements ServiceConnection {
        public final /* synthetic */ Context i;

        public a(Context context) {
            this.i = context;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                IDataSyncAlarm.Stub.asInterface(iBinder).updateDataSyncAlarm();
            } catch (Throwable th) {
                f2b.g("Data-Sync", "Call update data sync alarm fail, error=" + th);
            }
            this.i.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static void b(Context context) {
        context.bindService(new Intent(context, (Class<?>) DeviceDataSyncAlarmService.class), new a(context), 1);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.i;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }
}
