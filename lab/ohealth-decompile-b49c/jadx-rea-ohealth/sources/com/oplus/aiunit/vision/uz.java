package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.coloros.platformalarmclock.PlatformClockInfo;
import com.coloros.platformalarmclock.PlatformClockManager;
import com.heytap.health.international.BuildConfig;
import com.heytap.wearable.watch.ClockMessageProto$AlarmCommand;
import com.heytap.wearable.watch.ClockMessageProto$AlarmMessage;
import com.heytap.wearable.watch.ClockMessageProto$Operation;
import com.heytap.wearable.watch.clock.alarmnotify.IAlarmSwitchProvider;
import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes7.dex */
public class uz implements voe {
    public PlatformClockInfo a;
    public Handler b;

    public class a extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws PackageManager.NameNotFoundException {
            if ("com.coloros.alarmclock.service.rebind_clock_services".equals(intent.getAction())) {
                o75.c("AlarmDataController", "[onReceive] --> " + intent.getPackage());
                if (!TextUtils.equals(intent.getPackage(), BuildConfig.APPLICATION_ID)) {
                    o75.d("AlarmDataController", "[onReceive] --> ignore");
                    return;
                }
                String currentConnectId = lo4.managerApi.getCurrentConnectId();
                if (TextUtils.isEmpty(currentConnectId)) {
                    o75.d("AlarmDataController", "[onReceive] --> currentConnectId == null,and return");
                    return;
                }
                if (TextUtils.isEmpty(currentConnectId)) {
                    o75.d("AlarmDataController", "[onReceive] --> currentConnectId == null,and return");
                } else if (((IAlarmSwitchProvider) u1.c().a("/ic/IAlarmSwitchProvider").navigation()).f1(currentConnectId)) {
                    uz.this.m(context);
                } else {
                    o75.d("AlarmDataController", "[onReceive] --> alarm notify off,and return");
                }
            }
        }

        public a() {
        }
    }

    public uz(Context context) {
        j(context);
        h();
    }

    @Override // com.oplus.aiunit.vision.voe
    public void a(boolean z) {
        o75.c("AlarmDataController", "[isBindAlarmClock] --> " + z);
    }

    @Override // com.oplus.aiunit.vision.voe
    public void alarmClockRing(final PlatformClockInfo platformClockInfo) {
        o75.c("AlarmDataController", "[alarmClockRing] --> ");
        this.a = platformClockInfo;
        this.b.post(new Runnable() { // from class: com.oplus.aiunit.vision.rz
            @Override // java.lang.Runnable
            public final void run() {
                this.i.i(platformClockInfo);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.voe
    public void dismissClock(long j) {
        if (((Boolean) ur5.d(lo4.managerApi.getCurrentConnectId()).a(new t6k())).booleanValue()) {
            o75.c("AlarmDataController", "[dismissClock] --> old type");
            k(7);
        } else {
            o75.c("AlarmDataController", "[dismissClock] --> new type");
            k(22);
        }
    }

    public void f() {
        o75.c("AlarmDataController", "[closePhoneAlarm] --> ");
        if (this.a == null) {
            o75.b("AlarmDataController", "[closePhoneAlarm] --> closePhoneAlarm is null");
        } else {
            PlatformClockManager.e().d();
        }
    }

    public void g() {
        o75.c("AlarmDataController", "[delayPhoneAlarm] --> ");
        if (this.a != null) {
            PlatformClockManager.e().i();
        } else {
            o75.b("AlarmDataController", "delayPhoneAlarm is null");
            o75.b("AlarmDataController", "[delayPhoneAlarm] --> delayPhoneAlarm is null");
        }
    }

    public final void h() {
        HandlerThread handlerThread = new HandlerThread("AlarmDataController");
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
    }

    public final /* synthetic */ void i(PlatformClockInfo platformClockInfo) {
        ClockMessageProto$AlarmMessage clockMessageProto$AlarmMessageN = n(platformClockInfo);
        if (clockMessageProto$AlarmMessageN == null) {
            o75.b("AlarmDataController", "[alarmClockRing] --> AlarmMessage is null.");
        } else {
            l(clockMessageProto$AlarmMessageN);
        }
    }

    public final void j(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.coloros.alarmclock.service.rebind_clock_services");
        ContextCompat.registerReceiver(context, new a(), intentFilter, null, null, 4);
        o75.c("AlarmDataController", "[registerClockBroadcastReceiver] --> ");
    }

    public void k(int i) {
        ip4 ip4Var = lo4.managerApi;
        if (!ip4Var.isCurrentConnected()) {
            o75.b("AlarmDataController", "[sendAlarmCommand] --> BT disconnect.");
        } else {
            lo4.deviceMultiple.messageApi.i(ip4Var.m(), new MessageEvent(10, i, ClockMessageProto$AlarmCommand.newBuilder().setAlarmOperation(ClockMessageProto$Operation.DEFAULT).build().toByteArray()), new jp4.b() { // from class: com.oplus.aiunit.vision.tz
                @Override // com.oplus.aiunit.vision.jp4.b
                public final void a(boolean z, int i2) {
                    o75.c("AlarmDataController", "[sendAlarmCommand] --> status:" + i2);
                }
            });
        }
    }

    public final void l(ClockMessageProto$AlarmMessage clockMessageProto$AlarmMessage) {
        if (clockMessageProto$AlarmMessage != null) {
            ip4 ip4Var = lo4.managerApi;
            if (ip4Var.isCurrentConnected()) {
                MessageEvent messageEvent = new MessageEvent(10, 6, clockMessageProto$AlarmMessage.toByteArray());
                o75.c("AlarmDataController", "messageEvent length size:" + messageEvent.getData().length);
                lo4.deviceMultiple.messageApi.i(ip4Var.m(), messageEvent, new jp4.b() { // from class: com.oplus.aiunit.vision.sz
                    @Override // com.oplus.aiunit.vision.jp4.b
                    public final void a(boolean z, int i) {
                        o75.c("AlarmDataController", "[sendAlarmMessage] --> status:" + i);
                    }
                });
                return;
            }
        }
        o75.b("AlarmDataController", "[sendAlarmMessage] --> devices offline");
    }

    public final void m(Context context) throws PackageManager.NameNotFoundException {
        PlatformClockManager.e().h(this);
        PlatformClockManager.e().c(context);
        o75.c("AlarmDataController", "[setClockListener] --> setClockListener finish");
    }

    public final ClockMessageProto$AlarmMessage n(PlatformClockInfo platformClockInfo) {
        if (platformClockInfo == null) {
            o75.b("AlarmDataController", "[transferAlarmClockToAlarmMessage] --> PlatformClockInfo is null.");
            return null;
        }
        o75.c("AlarmDataController", "[transferAlarmClockToAlarmMessage] --> " + platformClockInfo.toString());
        return ClockMessageProto$AlarmMessage.newBuilder().setAlarmId((int) platformClockInfo.getScheduleId()).setAlarmName(platformClockInfo.getTagName()).setAlarmTime(platformClockInfo.getAlarmTime()).setAlarmLaterEnable(platformClockInfo.isDelayReminder() ? 1 : 0).build();
    }

    @Override // com.oplus.aiunit.vision.voe
    public void onDataChanged(int i, int i2, long j) {
    }

    @Override // com.oplus.aiunit.vision.voe
    public void snoozeClock(long j) {
        if (((Boolean) ur5.d(lo4.managerApi.getCurrentConnectId()).a(new t6k())).booleanValue()) {
            o75.c("AlarmDataController", "[snoozeClock] --> old type");
            k(8);
        } else {
            o75.c("AlarmDataController", "[snoozeClock] --> new type");
            k(23);
        }
    }
}
