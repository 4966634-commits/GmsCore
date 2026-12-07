package com.heytap.sports.receive;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.heytap.health.device_data_sync.DeviceDataSyncResult;
import com.heytap.sports.record.vo2max.Vo2MaxService;
import com.heytap.sports.record.watchjump.WatchSportAutoJumpHelper;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class SportRecordReceiver extends BroadcastReceiver {
    public final Handler a = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void b(Context context) {
        try {
            Intent intent = new Intent(context, (Class<?>) Vo2MaxService.class);
            intent.setPackage(context.getPackageName());
            intent.putExtra("VO2MAX_SERVICE_COMMAND", "command_record_sync");
            context.startService(intent);
            f2b.o("SportRecordReceiver", "startVo2MaxService");
        } catch (Exception e) {
            f2b.c("SportRecordReceiver", "startVo2MaxService exception:" + e.getMessage());
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        ArrayList parcelableArrayListExtra;
        f2b.o("SportRecordReceiver", "onReceive, action = " + intent.getAction());
        if (TextUtils.equals(intent.getAction(), "com.heytap.health.action_data_refresh")) {
            if (intent.getIntExtra("refresh_type", 0) == 22) {
                WatchSportAutoJumpHelper.a.q();
                return;
            }
            return;
        }
        if (!TextUtils.equals(intent.getAction(), DeviceDataSyncResult.ACTION_DEVICE_DATA_SYNC_RESULT) || (parcelableArrayListExtra = intent.getParcelableArrayListExtra(DeviceDataSyncResult.KEY_DEVICE_DATA_SYNC_RESULT)) == null) {
            return;
        }
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            DeviceDataSyncResult deviceDataSyncResult = (DeviceDataSyncResult) it.next();
            if (deviceDataSyncResult != null) {
                f2b.c("SportRecordReceiver", "DeviceDataSyncResult:" + deviceDataSyncResult);
                if (deviceDataSyncResult.getDataType() == 5 && deviceDataSyncResult.getResultCode() == 1) {
                    this.a.post(new Runnable() { // from class: com.oplus.aiunit.vision.mnk
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.b(context);
                        }
                    });
                    return;
                }
            }
        }
    }
}
