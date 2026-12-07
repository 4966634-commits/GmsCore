package com.oplus.aiunit.vision;

import android.os.Build;
import java.io.File;

/* loaded from: classes8.dex */
public class trj {
    public static final String a;

    static {
        String str = jf8.a().getFilesDir().getAbsolutePath() + "/so/";
        a = str;
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        f2b.o("SoLoader", "[static mkdir] --> mkdir=" + file.mkdir());
    }

    public static boolean a() {
        try {
            for (String str : Build.SUPPORTED_64_BIT_ABIS) {
                if ("arm64-v8a".equals(str)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
