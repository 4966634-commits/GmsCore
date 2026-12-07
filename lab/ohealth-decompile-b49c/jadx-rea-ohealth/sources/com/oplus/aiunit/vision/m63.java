package com.oplus.aiunit.vision;

import android.view.Choreographer;

/* loaded from: classes12.dex */
public class m63 {
    public a d;
    public Choreographer.FrameCallback b = new Choreographer.FrameCallback() { // from class: com.oplus.aiunit.vision.l63
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            this.i.b(j);
        }
    };
    public boolean c = false;
    public Choreographer a = Choreographer.getInstance();

    public interface a {
        void doFrame(long j);
    }

    public void b(long j) {
        this.c = false;
        if (this.d != null) {
            if (l75.a()) {
                l75.d("PhysicsWorld-Frame", "doFrame ----------------------- frameTime =:" + j);
            }
            this.d.doFrame(j);
        }
    }

    public void c() {
        if (this.c || this.d == null) {
            return;
        }
        this.a.postFrameCallback(this.b);
        if (l75.a()) {
            l75.d("PhysicsWorld-Frame", "scheduleNextFrame ----------------------- ");
        }
        this.c = true;
    }

    public void d(a aVar) {
        this.d = aVar;
    }

    public void e() {
        if (this.c) {
            if (l75.a()) {
                l75.d("PhysicsWorld-Frame", "unScheduleNextFrame ----------------------- ");
            }
            this.a.removeFrameCallback(this.b);
            this.c = false;
        }
    }
}
