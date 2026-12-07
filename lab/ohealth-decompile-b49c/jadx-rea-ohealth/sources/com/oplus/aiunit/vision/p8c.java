package com.oplus.aiunit.vision;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes12.dex */
public final class p8c {
    public static p8c d;
    public final Object a = new Object();
    public final Set<String> b = new HashSet();
    public o8c[] c = new o8c[5];

    public static synchronized p8c a() {
        try {
            if (d == null) {
                d = new p8c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return d;
    }
}
