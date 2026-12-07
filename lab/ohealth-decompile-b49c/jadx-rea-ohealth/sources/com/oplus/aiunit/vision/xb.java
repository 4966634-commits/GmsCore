package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes4.dex */
public class xb {
    public static volatile xb d;
    public Context a;
    public SharedPreferences b;
    public SharedPreferences.Editor c;

    public xb(Context context) {
        this.a = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("ac_net_request", 0);
        this.b = sharedPreferences;
        this.c = sharedPreferences.edit();
    }

    public static xb b(Context context) {
        if (d == null) {
            synchronized (xb.class) {
                try {
                    if (d == null) {
                        d = new xb(context);
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public String a(String str) {
        return this.b.getString("key_host_config" + str, "");
    }

    public long c() {
        return this.b.getLong("key_last_fetch_config_time", 0L);
    }

    public long d() {
        return this.b.getLong("key_refresh_config_interval", 0L);
    }

    public String e() {
        return this.b.getString("key_rsa_pubkey", "");
    }

    public String f() {
        return this.b.getString("key_user_region", "");
    }

    public void g(String str, String str2) {
        this.c.putString("key_host_config" + str, str2);
        this.c.commit();
    }

    public void h(long j) {
        this.c.putLong("key_last_fetch_config_time", j);
        this.c.commit();
    }

    public void i(long j) {
        this.c.putLong("key_refresh_config_interval", j);
        this.c.commit();
    }

    public void j(String str) {
        this.c.putString("key_rsa_pubkey", str);
        this.c.commit();
    }

    public void k(String str) {
        this.c.putString("key_user_region", str);
        this.c.commit();
    }
}
