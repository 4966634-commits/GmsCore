package com.oplus.aiunit.vision;

import java.util.logging.Logger;

/* loaded from: classes4.dex */
public final class vsa {
    public final Object a = new Object();
    public final String b;
    public volatile Logger c;

    public vsa(Class<?> cls) {
        this.b = cls.getName();
    }

    public Logger a() {
        Logger logger = this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.a) {
            try {
                Logger logger2 = this.c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.b);
                this.c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
