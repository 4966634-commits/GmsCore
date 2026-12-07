package com.heytap.health.sleep.receiver;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.viewmodel.a;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class SleepStateReceiver extends BroadcastReceiver {
    public long a;

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void f(List<SleepDayBean> list) {
        f2b.o("SleepStateReceiver", "sleepDataObserver result:" + list.size());
    }

    @SuppressLint({"CheckResult"})
    public final void d() {
        ocd.N0(300000L, TimeUnit.MILLISECONDS).D0(mqh.d()).h0(mqh.d()).d(new a04() { // from class: com.oplus.aiunit.vision.ffj
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.g((Long) obj);
            }
        });
    }

    public final boolean e() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f2b.o("SleepStateReceiver", "isFilter currentTime = " + jCurrentTimeMillis);
        int hour = LocalDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis), ZoneId.systemDefault()).getHour();
        if (hour < 23 && hour >= 6) {
            int i = h55.i(this.a);
            int iP = hnh.m("health_sleep_share_preference").p("sleep_out_show_notify", -1);
            f2b.o("SleepStateReceiver", "isFilter date:" + i + "/lastShowDate:" + iP);
            if (iP != i) {
                hnh.m("health_sleep_share_preference").z("sleep_out_show_notify", i);
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ void g(Long l) throws Throwable {
        f2b.c("SleepStateReceiver", "aLong2:" + l + "/" + Thread.currentThread());
        new a().d(h55.q(this.a), h55.p(this.a), new a.InterfaceC0386a() { // from class: com.oplus.aiunit.vision.gfj
            @Override // com.heytap.health.sleep.day.viewmodel.a.InterfaceC0386a
            public final void a(List list) {
                this.a.f(list);
            }
        });
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        f2b.o("SleepStateReceiver", "onReceive, action = " + intent.getAction() + "/package:" + intent.getPackage());
        if (TextUtils.equals(intent.getPackage(), "com.heytap.health") && TextUtils.equals(intent.getAction(), "action_broadcast_device_sleep_wakeup")) {
            if (!hnh.m("SPNotifyPermanent").h("SPSleepNotify", true)) {
                f2b.o("SleepStateReceiver", "no sleep notification permission");
                return;
            }
            try {
                int intExtra = intent.getIntExtra("KEY_SLEEP_START_TIME", 0);
                int intExtra2 = intent.getIntExtra("KEY_SLEEP_END_TIME", 0);
                f2b.o("SleepStateReceiver", "sleepStartTimeSecond = " + intExtra + ", sleepEndTimeSecond = " + intExtra2);
                long j = ((long) intExtra2) * 1000;
                this.a = j;
                if (j == 0) {
                    this.a = System.currentTimeMillis();
                }
                if (e()) {
                    return;
                }
                d();
            } catch (Exception e) {
                f2b.g("SleepStateReceiver", e.getMessage());
            }
        }
    }
}
