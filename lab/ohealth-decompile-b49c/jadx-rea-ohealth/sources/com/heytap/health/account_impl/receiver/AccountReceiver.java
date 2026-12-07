package com.heytap.health.account_impl.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.xs9;
import com.oplus.aiunit.vision.zoh;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class AccountReceiver extends BroadcastReceiver implements xs9 {
    public static final String j = "AccountReceiver";
    public static long k = -1;
    public final AtomicBoolean i = new AtomicBoolean(false);

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(String str) {
        f2b.o(j, "onLoginFailed");
        this.i.set(false);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() {
        f2b.o(j, "onLoginCancel");
        this.i.set(false);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Q6() {
        f2b.o(j, "onLoginSuccess(),account login success");
        bm.a().t(this);
        this.i.set(false);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void onLogout() {
        f2b.o(j, "onLogout");
        bm.a().t(this);
        bt.j().i();
        this.i.set(false);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (zoh.INSTANCE.b(jf8.a())) {
            f2b.o(j, "account reLogin ignored in sales mode");
            return;
        }
        String str = j;
        f2b.o(str, "account reLogin begin");
        if (System.currentTimeMillis() - k < 10000) {
            f2b.o(str, "account reLogin begin intercept");
            return;
        }
        k = System.currentTimeMillis();
        if (this.i.compareAndSet(false, true)) {
            f2b.o(str, "account reLogin...");
            bm.a().w(this);
            bm.a().h();
        }
    }
}
