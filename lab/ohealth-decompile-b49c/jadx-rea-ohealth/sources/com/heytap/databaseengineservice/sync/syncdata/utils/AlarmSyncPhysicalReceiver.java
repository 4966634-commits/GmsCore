package com.heytap.databaseengineservice.sync.syncdata.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.databaseengineservice.sync.syncdata.utils.AlarmSyncPhysicalReceiver;
import com.oplus.aiunit.vision.a6f;
import com.oplus.aiunit.vision.l80;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.wm4;
import java.util.concurrent.ExecutorService;

/* loaded from: classes8.dex */
public class AlarmSyncPhysicalReceiver extends BroadcastReceiver {
    public final ExecutorService a = q42.common.d("AlarmSyncPhysicalReceiver");

    public static /* synthetic */ void a() {
        wm4.a("AlarmSyncPhysicalReceiver", "AlarmSyncPhysicalReceiver run enter");
        String strB = qm.a.b();
        wm4.a("AlarmSyncPhysicalReceiver", "ssoid: " + strB);
        if (l80.a(strB)) {
            wm4.d("AlarmSyncPhysicalReceiver", "onReceive userId is null, action is weight!");
        } else {
            new a6f(true).o(strB);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        wm4.a("AlarmSyncPhysicalReceiver", "onReceive enter!");
        if (intent != null && TextUtils.equals(intent.getAction(), "com.heytap.databaseengineservice.action.WEIGHT_BODY_FAT")) {
            wm4.c("AlarmSyncPhysicalReceiver", "start weight body fat query!");
            this.a.execute(new Runnable() { // from class: com.oplus.aiunit.vision.f00
                @Override // java.lang.Runnable
                public final void run() {
                    AlarmSyncPhysicalReceiver.a();
                }
            });
        }
    }
}
