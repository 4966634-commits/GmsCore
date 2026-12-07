package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.band.utils.Bandsp;
import java.io.File;

/* loaded from: classes8.dex */
public class rx5 {
    public static final String a = hp7.c;
    public static String b = ".lzo.lsf";

    public static File a(String str) {
        if (!TextUtils.isEmpty(str) && 1.0f == Bandsp.c(Bandsp.SpName.OTA).j(b(str))) {
            File file = new File(a, b(str));
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    public static String b(String str) {
        return v6b.a(str) + b;
    }

    public static void c(String str, Float f) {
        Bandsp.c(Bandsp.SpName.OTA).y(str, f.floatValue());
    }
}
