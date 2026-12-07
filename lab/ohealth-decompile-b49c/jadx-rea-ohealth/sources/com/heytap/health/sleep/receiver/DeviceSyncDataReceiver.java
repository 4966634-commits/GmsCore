package com.heytap.health.sleep.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.health.device_data_sync.DeviceDataSyncResult;
import com.heytap.health.sleep.algorithm.SleepStatProcess;
import com.heytap.health.sleep.snore.arithmetic.OsaProcess;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xx0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class DeviceSyncDataReceiver extends BroadcastReceiver {
    public final String a = "DeviceSyncDataReceiver";

    public final void a(int i, long j, long j2) {
        if (i == 3) {
            SleepStatProcess.INSTANCE.a().k(j, j2);
            xx0.a.b();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ArrayList parcelableArrayListExtra;
        f2b.o("DeviceSyncDataReceiver", "action:" + intent.getAction());
        if (TextUtils.equals(intent.getAction(), DeviceDataSyncResult.ACTION_DEVICE_DATA_SYNC_RESULT)) {
            try {
                parcelableArrayListExtra = intent.getParcelableArrayListExtra(DeviceDataSyncResult.KEY_DEVICE_DATA_SYNC_RESULT);
            } catch (Exception e) {
                f2b.h("DeviceSyncDataReceiver", "exception: ", e);
                parcelableArrayListExtra = null;
            }
            f2b.o("DeviceSyncDataReceiver", "action:" + intent.getAction());
            if (bwa.a(parcelableArrayListExtra)) {
                return;
            }
            Iterator it = parcelableArrayListExtra.iterator();
            long j = 0;
            long j2 = 0;
            while (it.hasNext()) {
                DeviceDataSyncResult deviceDataSyncResult = (DeviceDataSyncResult) it.next();
                f2b.o("DeviceSyncDataReceiver", "item:" + deviceDataSyncResult.toString());
                if (deviceDataSyncResult.getResultCode() == 1 && (deviceDataSyncResult.getDataType() == 15 || deviceDataSyncResult.getDataType() == 4 || deviceDataSyncResult.getDataType() == 3 || deviceDataSyncResult.getDataType() == 22 || deviceDataSyncResult.getDataType() == 23)) {
                    long newDataStartTime = deviceDataSyncResult.getNewDataStartTime() * 1000;
                    long newDataEndTime = deviceDataSyncResult.getNewDataEndTime() * 1000;
                    if (newDataStartTime == 0 || newDataEndTime == 0) {
                        f2b.o("DeviceSyncDataReceiver", "start or end time could not be 0");
                    } else if (newDataEndTime - newDataStartTime < 60000) {
                        f2b.o("DeviceSyncDataReceiver", "less than a minute");
                    } else {
                        if (newDataStartTime < j || j == 0) {
                            j = newDataStartTime;
                        }
                        if (newDataEndTime > j2) {
                            j2 = newDataEndTime;
                        }
                        if (j2 - j >= 60000) {
                            a(deviceDataSyncResult.getDataType(), newDataStartTime, newDataEndTime);
                        }
                    }
                }
            }
            if (j == 0 || j2 == 0 || j2 - j < 60000) {
                return;
            }
            OsaProcess.INSTANCE.a().g(j, j2);
        }
    }
}
