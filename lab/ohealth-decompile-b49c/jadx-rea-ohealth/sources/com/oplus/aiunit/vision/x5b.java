package com.oplus.aiunit.vision;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.AudioStats;

/* loaded from: classes9.dex */
public class x5b extends ob1 implements Choreographer.FrameCallback {

    @Nullable
    public x3b t;
    public float l = 1.0f;
    public boolean m = false;
    public long n = 0;
    public float o = 0.0f;
    public float p = 0.0f;
    public int q = 0;
    public float r = -2.1474836E9f;
    public float s = 2.1474836E9f;

    @VisibleForTesting
    public boolean u = false;
    public boolean v = false;

    public void A(float f) {
        C(this.r, f);
    }

    public void C(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        x3b x3bVar = this.t;
        float fP = x3bVar == null ? -3.4028235E38f : x3bVar.p();
        x3b x3bVar2 = this.t;
        float f3 = x3bVar2 == null ? Float.MAX_VALUE : x3bVar2.f();
        float fB = fac.b(f, fP, f3);
        float fB2 = fac.b(f2, fP, f3);
        if (fB == this.r && fB2 == this.s) {
            return;
        }
        this.r = fB;
        this.s = fB2;
        z((int) fac.b(this.p, fB, fB2));
    }

    public void D(int i) {
        C(i, (int) this.s);
    }

    public void E(float f) {
        this.l = f;
    }

    public void F(boolean z) {
        this.v = z;
    }

    public final void G() {
        if (this.t == null) {
            return;
        }
        float f = this.p;
        if (f < this.r || f > this.s) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.r), Float.valueOf(this.s), Float.valueOf(this.p)));
        }
    }

    @Override // com.oplus.aiunit.vision.ob1
    public void a() {
        super.a();
        b(q());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        a();
        u();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        t();
        if (this.t == null || !isRunning()) {
            return;
        }
        if (vma.g()) {
            vma.b("LottieValueAnimator#doFrame");
        }
        float fM = (this.n != 0 ? j - r2 : 0L) / m();
        float f = this.o;
        if (q()) {
            fM = -fM;
        }
        float f2 = f + fM;
        boolean zD = fac.d(f2, o(), n());
        float f3 = this.o;
        float fB = fac.b(f2, o(), n());
        this.o = fB;
        if (this.v) {
            fB = (float) Math.floor(fB);
        }
        this.p = fB;
        this.n = j;
        if (!this.v || this.o != f3) {
            g();
        }
        if (!zD) {
            if (getRepeatCount() == -1 || this.q < getRepeatCount()) {
                d();
                this.q++;
                if (getRepeatMode() == 2) {
                    this.m = !this.m;
                    x();
                } else {
                    float fN = q() ? n() : o();
                    this.o = fN;
                    this.p = fN;
                }
                this.n = j;
            } else {
                float fO = this.l < 0.0f ? o() : n();
                this.o = fO;
                this.p = fO;
                u();
                b(q());
            }
        }
        G();
        if (vma.g()) {
            vma.c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float getAnimatedFraction() {
        float fO;
        float fN;
        float fO2;
        if (this.t == null) {
            return 0.0f;
        }
        if (q()) {
            fO = n() - this.p;
            fN = n();
            fO2 = o();
        } else {
            fO = this.p - o();
            fN = n();
            fO2 = o();
        }
        return fO / (fN - fO2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(k());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        x3b x3bVar = this.t;
        if (x3bVar == null) {
            return 0L;
        }
        return (long) x3bVar.d();
    }

    public void i() {
        this.t = null;
        this.r = -2.1474836E9f;
        this.s = 2.1474836E9f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.u;
    }

    @MainThread
    public void j() {
        u();
        b(q());
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float k() {
        x3b x3bVar = this.t;
        if (x3bVar == null) {
            return 0.0f;
        }
        return (this.p - x3bVar.p()) / (this.t.f() - this.t.p());
    }

    public float l() {
        return this.p;
    }

    public final float m() {
        x3b x3bVar = this.t;
        if (x3bVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / x3bVar.i()) / Math.abs(this.l);
    }

    public float n() {
        x3b x3bVar = this.t;
        if (x3bVar == null) {
            return 0.0f;
        }
        float f = this.s;
        return f == 2.1474836E9f ? x3bVar.f() : f;
    }

    public float o() {
        x3b x3bVar = this.t;
        if (x3bVar == null) {
            return 0.0f;
        }
        float f = this.r;
        return f == -2.1474836E9f ? x3bVar.p() : f;
    }

    public float p() {
        return this.l;
    }

    public final boolean q() {
        return p() < 0.0f;
    }

    @MainThread
    public void r() {
        u();
        c();
    }

    @MainThread
    public void s() {
        this.u = true;
        f(q());
        z((int) (q() ? n() : o()));
        this.n = 0L;
        this.q = 0;
        t();
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.m) {
            return;
        }
        this.m = false;
        x();
    }

    public void t() {
        if (isRunning()) {
            v(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    public void u() {
        v(true);
    }

    @MainThread
    public void v(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.u = false;
        }
    }

    @MainThread
    public void w() {
        this.u = true;
        t();
        this.n = 0L;
        if (q() && l() == o()) {
            z(n());
        } else if (!q() && l() == n()) {
            z(o());
        }
        e();
    }

    public void x() {
        E(-p());
    }

    public void y(x3b x3bVar) {
        boolean z = this.t == null;
        this.t = x3bVar;
        if (z) {
            C(Math.max(this.r, x3bVar.p()), Math.min(this.s, x3bVar.f()));
        } else {
            C((int) x3bVar.p(), (int) x3bVar.f());
        }
        float f = this.p;
        this.p = 0.0f;
        this.o = 0.0f;
        z((int) f);
        g();
    }

    public void z(float f) {
        if (this.o == f) {
            return;
        }
        float fB = fac.b(f, o(), n());
        this.o = fB;
        if (this.v) {
            fB = (float) Math.floor(fB);
        }
        this.p = fB;
        this.n = 0L;
        g();
    }
}
