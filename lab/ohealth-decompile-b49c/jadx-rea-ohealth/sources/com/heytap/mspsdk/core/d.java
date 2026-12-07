package com.heytap.mspsdk.core;

/* loaded from: classes9.dex */
public class d {
    public static volatile boolean a = false;
    public static volatile boolean b = false;
    public static volatile boolean c;

    public static void a() {
        if (c) {
            b();
        }
    }

    public static void b() {
        b = false;
        a = false;
        c = false;
    }
}
