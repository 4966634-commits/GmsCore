package com.oplus.aiunit.vision;

import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class us3 {
    public static us3 d;
    public boolean a;
    public boolean b;
    public List<ss3> c = Collections.EMPTY_LIST;

    public static synchronized us3 b() {
        try {
            if (d == null) {
                d = new us3();
            }
        } catch (Throwable th) {
            throw th;
        }
        return d;
    }

    public synchronized List<ss3> a() {
        this.b = true;
        return this.c;
    }

    public synchronized boolean c() {
        return this.a;
    }
}
