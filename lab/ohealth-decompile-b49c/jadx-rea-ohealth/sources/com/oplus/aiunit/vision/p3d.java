package com.oplus.aiunit.vision;

import android.util.Log;
import com.heytap.accessory.logging.CommonLog;

/* loaded from: classes10.dex */
public class p3d implements CommonLog.LogProxy {
    @Override // com.heytap.accessory.logging.CommonLog.LogProxy
    public void println(int i, String str, String str2) {
        if (i == 2) {
            f2b.u(str, str2);
            return;
        }
        if (i == 3) {
            f2b.c(str, str2);
            return;
        }
        if (i == 4) {
            f2b.o(str, str2);
            return;
        }
        if (i == 5) {
            f2b.v(str, str2);
        } else if (i != 6) {
            f2b.c(str, str2);
        } else {
            f2b.g(str, str2);
        }
    }

    @Override // com.heytap.accessory.logging.CommonLog.LogProxy
    public void println(int i, String str, String str2, Throwable th) {
        println(i, str, str2 + Log.getStackTraceString(th));
    }
}
