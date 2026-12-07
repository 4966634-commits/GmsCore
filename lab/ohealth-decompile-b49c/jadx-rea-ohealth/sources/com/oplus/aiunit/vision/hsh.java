package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class hsh {
    public static boolean b;
    public static Map<String, String> a = new HashMap();
    public static Map<String, String> c = new HashMap();

    public static void a() {
        b = false;
        e();
    }

    public static void b(Context context, Map<String, String> map) {
        a();
        if (b) {
            f2b.o("Schemehourse", "loadByPlugin");
            d(map);
        } else {
            f2b.o("Schemehourse", "loadByDexFind");
            c(context, map);
        }
    }

    public static synchronized void c(Context context, Map<String, String> map) {
        try {
            if (!c.isEmpty()) {
                f2b.o("Schemehourse", "loadByDexFind for cache");
                map.putAll(c);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Pattern patternCompile = Pattern.compile("^com.heytap.health.scheme.SchemeRegister\\$\\$\\w+$");
            for (String str : k73.a(context, "com.heytap.health.scheme")) {
                f2b.o("Schemehourse", "loadByDexFind: " + str);
                if (patternCompile.matcher(str).matches()) {
                    Class.forName(str).getMethod("registerScheme", Map.class).invoke(null, c);
                    f2b.o("Schemehourse", "loadByDexFind matches:" + str);
                }
            }
            map.putAll(c);
            f2b.o("Schemehourse", "loadByDexFind cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e) {
            throw new RuntimeException("StaticConfig_ loadByDexFind file " + e.getMessage());
        }
    }

    public static void d(Map<String, String> map) {
        nrh.a(map);
        vrh.a(map);
        rrh.a(map);
        mrh.a(map);
        ash.a(map);
        jrh.a(map);
        bsh.a(map);
        xrh.a(map);
        urh.a(map);
        lrh.a(map);
        orh.a(map);
        wrh.a(map);
        csh.a(map);
        trh.a(map);
        prh.a(map);
        qrh.a(map);
        srh.a(map);
        zrh.a(map);
        krh.a(map);
        yrh.a(map);
        dsh.a(map);
    }

    public static void e() {
        b = true;
    }
}
