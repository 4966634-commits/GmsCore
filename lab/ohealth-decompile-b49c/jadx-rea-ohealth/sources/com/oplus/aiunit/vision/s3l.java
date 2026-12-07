package com.oplus.aiunit.vision;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class s3l {
    public static final s3l b = new s3l(true);
    public final Map<r3l, String> a = new HashMap();

    public s3l(boolean z) {
        if (z) {
            a(r3l.c, "default config");
        }
    }

    public static s3l c() {
        return b;
    }

    public boolean a(r3l r3lVar, String str) {
        if (r3lVar == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        if (str == null) {
            throw new IllegalArgumentException("configName is required");
        }
        if (this.a.containsKey(r3lVar)) {
            return false;
        }
        this.a.put(r3lVar, str);
        return true;
    }

    public Map<r3l, String> b() {
        return Collections.unmodifiableMap(this.a);
    }
}
