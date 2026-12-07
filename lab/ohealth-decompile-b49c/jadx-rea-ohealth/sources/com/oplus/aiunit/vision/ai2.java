package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes9.dex */
public abstract class ai2 {
    public static ai2 c;
    public static ai2 d;
    public final HandlerThread a;
    public Handler b;

    public static class b extends ai2 {
        public b() {
            super();
        }

        @Override // com.oplus.aiunit.vision.ai2
        public HandlerThread g() {
            return new HandlerThread("COUIAudioWorkHandler", -16);
        }
    }

    public static class c extends ai2 {
        public c() {
            super();
        }

        @Override // com.oplus.aiunit.vision.ai2
        public HandlerThread g() {
            return new HandlerThread("COUIDefaultWorkHandler", 0);
        }
    }

    public static ai2 e() {
        return f(0);
    }

    public static ai2 f(int i) {
        if (1 == i) {
            if (d == null) {
                d = new b();
            }
            return d;
        }
        if (c == null) {
            c = new c();
        }
        return c;
    }

    public final void a() {
        if (Looper.myLooper() != null && Looper.myLooper() != Looper.getMainLooper()) {
            throw new RuntimeException("Current thread is not origin thread!");
        }
    }

    public final void b() {
        if (c() != null || d().getLooper() == null) {
            return;
        }
        h(new Handler(d().getLooper()));
    }

    public Handler c() {
        return this.b;
    }

    public HandlerThread d() {
        return this.a;
    }

    public abstract HandlerThread g();

    public void h(Handler handler) {
        this.b = handler;
    }

    @MainThread
    public void i(Runnable runnable) {
        a();
        b();
        c().post(runnable);
    }

    public ai2() {
        HandlerThread handlerThreadG = g();
        this.a = handlerThreadG;
        handlerThreadG.start();
    }
}
