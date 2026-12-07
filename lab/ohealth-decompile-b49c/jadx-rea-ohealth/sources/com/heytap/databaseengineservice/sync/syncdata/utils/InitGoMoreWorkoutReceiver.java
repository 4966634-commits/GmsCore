package com.heytap.databaseengineservice.sync.syncdata.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.heytap.databaseengineservice.sync.syncdata.utils.InitGoMoreWorkoutReceiver;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.l80;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.s2m;
import com.oplus.aiunit.vision.w9m;
import com.oplus.aiunit.vision.wm4;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class InitGoMoreWorkoutReceiver extends BroadcastReceiver {
    public static /* synthetic */ void a(Long l) {
        String strB = qm.a.b();
        wm4.a("InitGoMoreWorkoutReceiver", "ssoid: " + strB);
        if (l80.a(strB)) {
            wm4.d("InitGoMoreWorkoutReceiver", "onReceive userId is null!");
        } else {
            new w9m().f();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        wm4.a("InitGoMoreWorkoutReceiver", "onReceive enter!");
        if (intent != null && "com.heytap.databaseengineservice.action.PHYSICAL_FITNESS.INIT_WORKOUT".equals(intent.getAction())) {
            lki.C(!intent.getBooleanExtra("immediately", false) ? (long) (Math.random() * 60.0d * 60.0d) : 0L, TimeUnit.SECONDS, s2m.b()).k(new a04() { // from class: com.oplus.aiunit.vision.w6a
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    InitGoMoreWorkoutReceiver.a((Long) obj);
                }
            }).v();
        }
    }
}
