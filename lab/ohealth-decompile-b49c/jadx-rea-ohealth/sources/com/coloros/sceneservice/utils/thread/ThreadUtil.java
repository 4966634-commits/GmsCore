package com.coloros.sceneservice.utils.thread;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes9.dex */
public class ThreadUtil {
    private static Handler mHandler = new Handler(Looper.getMainLooper());

    public static void io(Runnable runnable) {
        DefaultPoolExecutor.getInstance().execute(runnable);
    }

    public static void ui(Runnable runnable) {
        mHandler.post(runnable);
    }
}
