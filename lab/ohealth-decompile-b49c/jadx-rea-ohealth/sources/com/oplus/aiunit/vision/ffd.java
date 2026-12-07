package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes7.dex */
public class ffd {
    public final SparseArray<e6> a;

    public static class a {
        public static ffd a = new ffd();
    }

    public static ffd b() {
        return a.a;
    }

    public static void c() {
        fjm.a("init OlinkStableCourierManager ------->>>>> ");
        new pi8();
    }

    @SuppressLint({"DefaultLocale"})
    public synchronized void a(MessageEvent messageEvent) {
        int serviceId;
        e6 e6Var;
        synchronized (this.a) {
            serviceId = (messageEvent.getServiceId() << 8) | messageEvent.getCommandId();
            e6Var = this.a.get(serviceId);
        }
        if (e6Var != null) {
            fjm.a(String.format("DMMessageApi.MessageListener ===Olink Stable===onMessageReceived===>type: %d ==>SID: %d ==>CID: %s ==>thread:%s", Integer.valueOf(serviceId), Integer.valueOf(messageEvent.getServiceId()), Integer.valueOf(messageEvent.getCommandId()), Thread.currentThread().getName()));
            e6Var.n(messageEvent);
        }
    }

    public void d(e6 e6Var) {
        synchronized (this.a) {
            try {
                fjm.a("mStableCouriers " + e6Var);
                for (int i : e6Var.g()) {
                    fjm.a(i + " --> mStableCouriers " + e6Var);
                    this.a.put(i, e6Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ffd() {
        this.a = new SparseArray<>();
    }
}
