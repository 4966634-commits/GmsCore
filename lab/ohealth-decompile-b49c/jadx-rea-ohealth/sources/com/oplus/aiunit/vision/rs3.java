package com.oplus.aiunit.vision;

import com.heytap.health.base.app.ConfigKeys;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class rs3 {
    public static final HashMap<Object, Object> a = new HashMap<>();

    public static class a {
        public static final rs3 a = new rs3();
    }

    public static rs3 e() {
        return a.a;
    }

    public final void a() {
        if (!((Boolean) a.get(ConfigKeys.CONFIG_READY)).booleanValue()) {
            throw new RuntimeException("Configuration is not ready,call configure");
        }
    }

    public final void b() {
        a.put(ConfigKeys.CONFIG_READY, Boolean.TRUE);
    }

    public final <T> T c(Object obj) {
        a();
        HashMap<Object, Object> map = a;
        if (map.get(obj) != null) {
            return (T) map.get(obj);
        }
        throw new NullPointerException(obj.toString() + " IS NULL");
    }

    public final HashMap<Object, Object> d() {
        return a;
    }

    public rs3() {
        a.put(ConfigKeys.CONFIG_READY, Boolean.FALSE);
    }
}
