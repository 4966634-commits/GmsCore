package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ewe {
    public static final Map<String, dv9> a = new HashMap();
    public static final Map<String, dv9> b = new HashMap();
    public static final Map<String, dv9> c = new HashMap();

    public static dv9 a(Context context, String str) {
        Map<String, dv9> map = c;
        dv9 dv9Var = map.get(str);
        if (dv9Var != null) {
            return dv9Var;
        }
        Context applicationContext = context.getApplicationContext();
        qo1 qo1Var = new qo1(applicationContext, new to1(applicationContext), new po1(applicationContext, str));
        map.put(str, qo1Var);
        return qo1Var;
    }

    public static dv9 b(Context context, String str) {
        Map<String, dv9> map = b;
        dv9 dv9Var = map.get(str);
        if (dv9Var != null) {
            return dv9Var;
        }
        Context applicationContext = context.getApplicationContext();
        xp2 xp2Var = new xp2(applicationContext, new dq2(applicationContext), new wp2(applicationContext, str));
        map.put(str, xp2Var);
        return xp2Var;
    }

    public static dv9 c(Context context, String str) {
        Map<String, dv9> map = a;
        dv9 dv9Var = map.get(str);
        if (dv9Var != null) {
            return dv9Var;
        }
        Context applicationContext = context.getApplicationContext();
        r44 r44Var = new r44(applicationContext, new l54(applicationContext), new p44(applicationContext, str));
        map.put(str, r44Var);
        return r44Var;
    }
}
