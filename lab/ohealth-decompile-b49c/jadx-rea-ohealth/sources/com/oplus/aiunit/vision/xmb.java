package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.operations.bean.MedalListBean;
import java.io.File;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class xmb {
    public static String a = "xmb";

    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        try {
            return new File(str).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public static long b(MedalListBean medalListBean) {
        return medalListBean.getRecordDuration();
    }

    public static boolean c(String str) {
        return Pattern.compile("^[-\\+]?[\\d]*$").matcher(str).matches();
    }

    public static float d(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            f2b.g(a, e.getMessage());
            return 0.0f;
        }
    }

    public static int e(String str) {
        return Integer.parseInt(str);
    }

    public static long f(String str) {
        if (str == null || !c(str)) {
            return 0L;
        }
        return Long.parseLong(str);
    }
}
