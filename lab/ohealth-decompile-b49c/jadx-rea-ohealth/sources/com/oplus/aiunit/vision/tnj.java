package com.oplus.aiunit.vision;

import com.heytap.health.sleep.formula.formula.jni.HealthLogProxy;
import com.heytap.health.sleep.formula.formula.jni.OsaAlgorithm;

/* loaded from: classes11.dex */
public class tnj {
    public static boolean a = false;

    public class a implements HealthLogProxy {
        @Override // com.heytap.health.sleep.formula.formula.jni.HealthLogProxy
        public void debug(String str) {
            f2b.c("CToJavaLog", str);
        }

        @Override // com.heytap.health.sleep.formula.formula.jni.HealthLogProxy
        public void error(String str) {
            f2b.g("CToJavaLog", str);
        }

        @Override // com.heytap.health.sleep.formula.formula.jni.HealthLogProxy
        public void info(String str) {
            f2b.o("CToJavaLog", str);
        }
    }

    public static void a() {
        if (a) {
            f2b.o("SnoreLogManager", "already init health log success");
        } else if (OsaAlgorithm.initHealthLog(new a()) == 0) {
            f2b.o("SnoreLogManager", "init health log success");
            a = true;
        }
    }
}
