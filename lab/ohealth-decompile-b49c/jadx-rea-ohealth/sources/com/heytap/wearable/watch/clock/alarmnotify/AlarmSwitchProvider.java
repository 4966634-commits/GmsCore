package com.heytap.wearable.watch.clock.alarmnotify;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.oplus.aiunit.vision.hnh;

@Route(path = "/ic/IAlarmSwitchProvider")
/* loaded from: classes7.dex */
public class AlarmSwitchProvider implements IAlarmSwitchProvider {
    @Override // com.heytap.wearable.watch.clock.alarmnotify.IAlarmSwitchProvider
    public void I0(String str, boolean z) {
        R().D(str + "key_alarm_notify", z);
    }

    public final hnh R() {
        return hnh.m("alarm_notify");
    }

    @Override // com.heytap.wearable.watch.clock.alarmnotify.IAlarmSwitchProvider
    public boolean f1(String str) {
        return R().h(str + "key_alarm_notify", true);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        hnh.m("alarm_notify");
    }
}
