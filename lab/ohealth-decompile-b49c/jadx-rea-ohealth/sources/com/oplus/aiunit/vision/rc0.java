package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.os.SystemClock;
import android.view.Choreographer;

/* loaded from: classes9.dex */
public abstract class rc0 {

    @TargetApi(16)
    public static class a extends v3l {
        public final Choreographer b;
        public final Choreographer.FrameCallback c = new ChoreographerFrameCallbackC0555a();
        public boolean d;
        public long e;

        /* renamed from: com.oplus.aiunit.vision.rc0$a$a, reason: collision with other inner class name */
        public class ChoreographerFrameCallbackC0555a implements Choreographer.FrameCallback {
            public ChoreographerFrameCallbackC0555a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                if (!a.this.d || a.this.a == null) {
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                a.this.a.e(jUptimeMillis - r0.e);
                a.this.e = jUptimeMillis;
                a.this.b.postFrameCallback(a.this.c);
            }
        }

        public a(Choreographer choreographer) {
            this.b = choreographer;
        }

        public static a i() {
            return new a(Choreographer.getInstance());
        }

        @Override // com.oplus.aiunit.vision.v3l
        public void b() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.e = SystemClock.uptimeMillis();
            this.b.removeFrameCallback(this.c);
            this.b.postFrameCallback(this.c);
        }

        @Override // com.oplus.aiunit.vision.v3l
        public void c() {
            this.d = false;
            this.b.removeFrameCallback(this.c);
        }
    }

    public static v3l a() {
        return a.i();
    }
}
