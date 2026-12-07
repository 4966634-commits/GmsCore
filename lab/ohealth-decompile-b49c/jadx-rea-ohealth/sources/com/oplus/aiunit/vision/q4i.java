package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;

/* loaded from: classes7.dex */
public class q4i {
    public static q4i d = new q4i();
    public String a = null;
    public final long b = SDKConfig.ACCOUNT_INTERVAL_TIME;
    public long c = System.currentTimeMillis();

    public static q4i c() {
        return d;
    }

    public long a() {
        return SDKConfig.ACCOUNT_INTERVAL_TIME;
    }

    public long b() {
        return this.c;
    }

    public String d() {
        return this.a;
    }

    public Boolean e() {
        return System.currentTimeMillis() - this.c > SDKConfig.ACCOUNT_INTERVAL_TIME ? Boolean.TRUE : Boolean.FALSE;
    }

    public Boolean f() {
        String str = this.a;
        return (str == null || str.length() == 0) ? Boolean.TRUE : Boolean.FALSE;
    }

    public void g(long j) {
        this.c = j;
    }

    public void h(String str) {
        this.a = str;
    }
}
