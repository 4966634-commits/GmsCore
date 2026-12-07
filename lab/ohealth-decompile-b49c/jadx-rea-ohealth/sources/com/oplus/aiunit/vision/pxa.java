package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.oxa;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class pxa extends oxa.c {
    public static final kpc.c a = kpc.c.a(new a());

    public static final class a {
        public String toString() {
            return "service config is unused";
        }
    }

    public abstract String b();

    public abstract int c();

    public abstract boolean d();

    public kpc.c e(Map<String, ?> map) {
        return a;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        return com.google.common.base.a.c(this).d("policy", b()).b("priority", c()).e("available", d()).toString();
    }
}
