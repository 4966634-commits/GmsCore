package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.wearable.watch.clock.alarmnotify.IAlarmSwitchProvider;

/* loaded from: classes7.dex */
public class c00 implements bd1 {
    public final String i;
    public final IAlarmSwitchProvider j;

    /* JADX WARN: Multi-variable type inference failed */
    public c00(b00 b00Var, Intent intent) {
        if ("from_operation_true".equals(intent.getStringExtra("from_operation"))) {
            this.i = oea.h(intent, "currentMac");
        } else {
            this.i = oea.h(intent, "settingsDeviceMac");
        }
        if (TextUtils.isEmpty(this.i)) {
            ((Activity) b00Var).finish();
        }
        this.j = (IAlarmSwitchProvider) u1.c().a("/ic/IAlarmSwitchProvider").navigation();
    }

    public boolean b() {
        return this.j.f1(this.i);
    }

    public void u(boolean z) {
        this.j.I0(this.i, z);
    }
}
