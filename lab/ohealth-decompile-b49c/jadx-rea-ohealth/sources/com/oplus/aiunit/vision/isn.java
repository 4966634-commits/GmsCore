package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.OneTimeSport;

/* loaded from: classes7.dex */
public class isn {
    public static isn b;
    public OneTimeSport a;

    public static isn a() {
        if (b == null) {
            synchronized (isn.class) {
                b = new isn();
            }
        }
        return b;
    }

    public synchronized OneTimeSport b() {
        return this.a;
    }

    public synchronized void c(OneTimeSport oneTimeSport) {
        this.a = oneTimeSport;
    }
}
