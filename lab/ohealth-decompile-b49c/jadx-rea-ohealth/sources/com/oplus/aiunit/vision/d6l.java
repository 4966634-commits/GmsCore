package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public class d6l {
    public static boolean a = false;
    public static List<qf0> b = new ArrayList();

    public static void a() {
        e();
    }

    public static void b(Context context, List<qf0> list) {
        a();
        if (a) {
            d(list);
        } else {
            c(context, list);
        }
    }

    public static synchronized void c(Context context, List<qf0> list) {
        try {
            if (!b.isEmpty()) {
                list.addAll(b);
                return;
            }
            System.currentTimeMillis();
            Pattern patternCompile = Pattern.compile("^com.oplus.health.apiprovider.interral.gen.Config_[\\w_]+_[\\w_]+_$");
            for (String str : k73.a(context, "com.oplus.health.apiprovider.interral.gen")) {
                if (patternCompile.matcher(str).matches()) {
                    Class.forName(str).getMethod("loadConfig", List.class).invoke(null, b);
                }
            }
            list.addAll(b);
        } catch (Exception e) {
            throw new RuntimeException("StaticConfig_ loadByDexFind file " + e.getMessage());
        }
    }

    public static void d(List<qf0> list) {
        ms3.a(list);
        rr3.a(list);
        ks3.a(list);
        js3.a(list);
        is3.a(list);
        hs3.a(list);
        vr3.a(list);
        fs3.a(list);
        es3.a(list);
        xr3.a(list);
        tr3.a(list);
        or3.a(list);
        ls3.a(list);
        bs3.a(list);
        wr3.a(list);
        gs3.a(list);
        ds3.a(list);
        cs3.a(list);
        pr3.a(list);
        as3.a(list);
        qr3.a(list);
        zr3.a(list);
        yr3.a(list);
        nr3.a(list);
        ur3.a(list);
        sr3.a(list);
    }

    public static void e() {
        a = true;
    }
}
