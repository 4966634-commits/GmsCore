package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes2.dex */
public class w34 {
    public static volatile w34 b;
    public final hnh a = hnh.m("contact_sync_sp");

    public w34(Context context) {
    }

    public static w34 d(Context context) {
        if (b == null) {
            synchronized (w34.class) {
                try {
                    if (b == null) {
                        b = new w34(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(String str) {
        this.a.H("sp_key_prefix_last_check_sync_time" + str);
    }

    public void b(String str) {
        this.a.H("sp_key_contactssource" + str);
    }

    public void c(String str) {
        this.a.H("sp_key_prefix_sync_mac_address" + str);
    }

    public String e() {
        return this.a.u("sp_key_last_check_sync_mac_address", "");
    }

    public int f(String str) {
        return this.a.p("sp_key_contactssource" + str, 0);
    }

    public String g() {
        return this.a.u("sp_key_sync_macs", "");
    }

    public boolean h(String str) {
        return this.a.h("sp_key_prefix_sync_mac_address" + str, false);
    }

    public void i(String str) {
        this.a.B("sp_key_last_check_sync_mac_address", str);
    }

    public void j(String str, long j) {
        this.a.A("sp_key_prefix_last_check_sync_time" + str, j);
    }

    public void k(String str, int i) {
        this.a.z("sp_key_contactssource" + str, i);
    }

    public void l(String str) {
        this.a.B("sp_key_sync_macs", str);
    }

    public void m(String str) {
        this.a.D("sp_key_prefix_sync_mac_address" + str, true);
    }
}
