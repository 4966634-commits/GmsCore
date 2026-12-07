package com.oplus.aiunit.vision;

import android.app.Application;
import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes8.dex */
public final class esh {
    public static synchronized String a(String str) {
        f2b.c("SchemeRegister", "getSchemeByPageCode() called with: pageCode = [" + str + "]");
        if (TextUtils.isEmpty(str)) {
            f2b.o("SchemeRegister", "pageCode is null or empty");
            return "";
        }
        if (hsh.a.size() == 0) {
            f2b.g("SchemeRegister", "Scheme horse map size is 0");
            hsh.b(jf8.b(), hsh.a);
        }
        for (Map.Entry<String, String> entry : hsh.a.entrySet()) {
            if (str.equalsIgnoreCase(entry.getKey())) {
                f2b.o("SchemeRegister", "scheme founded success: key=" + entry.getKey() + " ---> value=" + entry.getValue());
                return entry.getValue();
            }
        }
        return "";
    }

    public static synchronized void b(Application application) {
        f2b.o("SchemeRegister", "scheme register init begin");
        c(application);
    }

    public static void c(Application application) {
        hsh.b(application, hsh.a);
        f2b.o("SchemeRegister", "loadScheme: " + hsh.a.size());
    }
}
