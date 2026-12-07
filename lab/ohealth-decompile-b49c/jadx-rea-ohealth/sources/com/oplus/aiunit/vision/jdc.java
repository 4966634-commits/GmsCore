package com.oplus.aiunit.vision;

import android.os.HandlerThread;
import android.os.Looper;

/* loaded from: classes8.dex */
public class jdc {
    public static volatile Looper a;

    public static Looper a() {
        if (a == null) {
            synchronized (jdc.class) {
                try {
                    if (a == null) {
                        HandlerThread handlerThread = new HandlerThread("oaf-bg");
                        handlerThread.start();
                        a = handlerThread.getLooper();
                    }
                } finally {
                }
            }
        }
        return a;
    }
}
