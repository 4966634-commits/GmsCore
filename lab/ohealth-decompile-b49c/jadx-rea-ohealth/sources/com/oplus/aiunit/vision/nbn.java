package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* loaded from: classes7.dex */
public class nbn {
    public static a a;

    public static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        public static a a() {
            HandlerThread handlerThread = new HandlerThread("monitor");
            handlerThread.start();
            return new a(handlerThread.getLooper());
        }

        public void b(Thread thread, long j, String str) {
            removeMessages(1, thread);
            Message messageObtainMessage = obtainMessage(1, thread);
            if (str != null) {
                messageObtainMessage.getData().putString("tag", str);
                messageObtainMessage.getData().putLong(TypedValues.TransitionType.S_TO, j);
            }
            sendMessageDelayed(messageObtainMessage, j);
        }

        public void c(Thread thread) {
            removeMessages(1, thread);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            String string;
            if (message.what == 1) {
                Bundle bundlePeekData = message.peekData();
                long j = 0;
                if (bundlePeekData != null) {
                    string = bundlePeekData.getString("tag");
                    j = bundlePeekData.getLong(TypedValues.TransitionType.S_TO, 0L);
                } else {
                    string = null;
                }
                StackTraceElement[] stackTrace = ((Thread) message.obj).getStackTrace();
                Throwable th = new Throwable();
                th.setStackTrace(stackTrace);
                f2b.w("ThreadMonitor", "TIMEOUT=" + j + " for {" + string + "} appVer=" + ml0.h() + ", at ", th);
            }
        }
    }

    public static synchronized a a() {
        try {
            if (a == null) {
                a = a.a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static void b(long j, String str) {
        c(Thread.currentThread(), j, str);
    }

    public static void c(Thread thread, long j, String str) {
        a().b(thread, j, str);
    }

    public static void d() {
        e(Thread.currentThread());
    }

    public static void e(Thread thread) {
        a().c(thread);
    }
}
