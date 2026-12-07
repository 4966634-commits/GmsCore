package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes10.dex */
public class ggl {
    public static final String a;

    static {
        a = xt7.k() ? "模拟数据" : "";
    }

    public static String a(Object obj) {
        if (obj != null && !TextUtils.isEmpty(obj.toString())) {
            return obj.toString();
        }
        return a;
    }
}
