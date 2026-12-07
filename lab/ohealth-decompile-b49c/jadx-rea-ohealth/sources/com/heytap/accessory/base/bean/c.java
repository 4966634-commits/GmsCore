package com.heytap.accessory.base.bean;

/* loaded from: classes3.dex */
public class c {
    public static c b;
    public boolean a;

    public static c a() {
        synchronized (c.class) {
            try {
                if (b == null) {
                    b = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    public boolean b() {
        return this.a;
    }

    public void a(boolean z) {
        this.a = z;
    }
}
