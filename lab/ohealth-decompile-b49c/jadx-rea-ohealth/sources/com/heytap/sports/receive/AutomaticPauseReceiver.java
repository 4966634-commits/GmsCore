package com.heytap.sports.receive;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.heytap.sports.move.moving.MovingActivity;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g8k;
import com.oplus.aiunit.vision.s5k;

/* loaded from: classes7.dex */
public class AutomaticPauseReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!bt.j().b(MovingActivity.class)) {
            s5k.a(context);
            return;
        }
        if ("action_pause_check".equals(intent.getAction())) {
            f2b.c("AutomaticPauseReceiver", "onReceive ACTION_PAUSE_CHECK ");
            if (g8k.c0().getIsPause()) {
                return;
            }
            g8k.c0().P();
            return;
        }
        if ("action_do_auto_pause".equals(intent.getAction())) {
            f2b.c("AutomaticPauseReceiver", "onReceive ACTION_DO_AUTO_PAUSE");
            if (g8k.c0().getIsPause()) {
                return;
            }
            g8k.c0().l0();
            return;
        }
        if ("action_do_auto_finish".equals(intent.getAction())) {
            f2b.c("AutomaticPauseReceiver", "onReceive ACTION_DO_AUTO_FINISH");
            g8k.c0().m0();
        }
    }
}
