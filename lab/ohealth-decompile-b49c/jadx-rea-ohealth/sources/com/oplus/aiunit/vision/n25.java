package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;

/* loaded from: classes8.dex */
public class n25 implements Runnable {
    public final String i = "Data-Sync";
    public final e00 j;

    public static class a {
        public static final n25 a = new n25();
    }

    public n25() {
        e00 e00Var = new e00(jf8.a(), SDKConfig.ACCOUNT_INTERVAL_TIME);
        this.j = e00Var;
        e00Var.j(this);
    }

    public static n25 a() {
        return a.a;
    }

    public synchronized void b() {
        f2b.o("Data-Sync", "Update data sync alarm");
        this.j.m();
        this.j.l();
    }

    @Override // java.lang.Runnable
    public void run() {
        f2b.o("Data-Sync", "On data sync scheduler call, call data sync...");
        os5.g(true, 4);
    }
}
