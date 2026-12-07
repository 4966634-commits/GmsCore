package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class sjc {
    public Map<String, Runnable> a = new HashMap();
    public Map<String, i7> b;
    public Handler c;

    public sjc() {
        HandlerThread handlerThread = new HandlerThread("message_timeout_thread");
        handlerThread.start();
        this.c = new Handler(handlerThread.getLooper());
    }

    public void b(final String str, final i7 i7Var) {
        cro.a("AppStoreMsgTimeoutManager", "[addTimeout] the send message is timeout,actionAnchor = " + str);
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.rjc
            @Override // java.lang.Runnable
            public final void run() {
                this.i.c(i7Var, str);
            }
        };
        this.c.postDelayed(runnable, 10000L);
        this.a.put(str, runnable);
    }

    public final /* synthetic */ void c(i7 i7Var, String str) {
        if (i7Var != null) {
            i7Var.getResponse().onFail(-3);
            this.b.remove(str);
            this.a.remove(str);
        }
    }

    public void d(String str) {
        cro.a("AppStoreMsgTimeoutManager", "[removeTimeout] remove timeout,actionAnchor = " + str);
        Runnable runnable = this.a.get(str);
        if (runnable != null) {
            this.c.removeCallbacks(runnable);
            this.a.remove(str);
        }
    }

    public void e(Map<String, i7> map) {
        this.b = map;
    }
}
