package com.oplus.aiunit.vision;

import android.os.HandlerThread;
import android.os.Looper;

/* loaded from: classes12.dex */
public class dx3 {
    public static Looper a;

    public static synchronized Looper a() {
        try {
            if (a == null) {
                HandlerThread handlerThread = new HandlerThread("ConnThread");
                handlerThread.start();
                a = handlerThread.getLooper();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
