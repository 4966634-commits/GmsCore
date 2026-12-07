package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class jcs {
    public Map<String, Callable<? extends gnq>> a = new HashMap();

    public final ioq a(String str) {
        if (!this.a.containsKey(str)) {
            return ioq.P;
        }
        try {
            return this.a.get(str).call();
        } catch (Exception unused) {
            throw new IllegalStateException("Failed to create API implementation: " + str);
        }
    }

    public final void b(String str, Callable<? extends gnq> callable) {
        this.a.put(str, callable);
    }
}
