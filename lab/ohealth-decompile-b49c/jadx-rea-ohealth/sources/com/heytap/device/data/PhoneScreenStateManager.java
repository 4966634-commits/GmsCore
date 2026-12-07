package com.heytap.device.data;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Process;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nth;
import com.oplus.aiunit.vision.orf;

/* loaded from: classes8.dex */
public class PhoneScreenStateManager extends BroadcastReceiver {
    public final String a = "PhoneScreenStateManager";
    public final String b = "android.intent.action.SCREEN_ON";
    public final String c = "android.intent.action.SCREEN_OFF";
    public final String d = "screen_state_data";
    public final nth e = new nth();
    public int f;

    public PhoneScreenStateManager() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        orf.a(jf8.a(), this, intentFilter, 2);
        this.f = hnh.l().p("key_screen_state_last_pid", -1);
    }

    public final boolean b() {
        int iMyPid = Process.myPid();
        f2b.o("PhoneScreenStateManager", "Current pid=" + iMyPid + ", lastPid=" + this.f);
        int i = this.f;
        if (iMyPid == i) {
            return true;
        }
        if (i == -1) {
            this.f = iMyPid;
            hnh.l().z("key_screen_state_last_pid", iMyPid);
            return true;
        }
        this.f = iMyPid;
        hnh.l().z("key_screen_state_last_pid", iMyPid);
        return false;
    }

    public final /* synthetic */ void c(int i, Integer num) throws Throwable {
        this.e.c(i, (int) (System.currentTimeMillis() / 1000));
    }

    @SuppressLint({"CheckResult"})
    public final void d(final int i) {
        lki.r(1).y(mqh.d()).w(new a04() { // from class: com.oplus.aiunit.vision.ufe
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.c(i, (Integer) obj);
            }
        });
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        int i = 2;
        if ("android.intent.action.SCREEN_ON".equals(action)) {
            f2b.o("PhoneScreenStateManager", "Screen is ON");
            if (b()) {
                i = 1;
            }
        } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
            f2b.o("PhoneScreenStateManager", "Screen is OFF");
            if (b()) {
                i = 0;
            }
        } else {
            i = -1;
        }
        if (i != -1) {
            d(i);
        }
    }
}
