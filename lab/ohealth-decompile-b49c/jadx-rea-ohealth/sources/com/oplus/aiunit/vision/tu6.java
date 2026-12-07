package com.oplus.aiunit.vision;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.AudioStats;
import com.oplus.wrapper.os.Trace;

/* loaded from: classes7.dex */
public class tu6 extends i41 implements Choreographer.FrameCallback {
    public String l;

    @Nullable
    public et6 u;
    public float m = 1.0f;
    public boolean n = false;
    public long o = 0;
    public float p = 0.0f;
    public float q = 0.0f;
    public int r = 0;
    public float s = -2.1474836E9f;
    public float t = 2.1474836E9f;

    @VisibleForTesting
    public boolean v = false;
    public boolean w = false;

    public tu6() {
        this.l = "";
        this.l = fao.g();
    }

    public void A(et6 et6Var) {
        boolean z = this.u == null;
        this.u = et6Var;
        if (z) {
            E(Math.max(this.s, et6Var.p()), Math.min(this.t, et6Var.f()));
        } else {
            E((int) et6Var.p(), (int) et6Var.f());
        }
        float f = this.q;
        this.q = 0.0f;
        this.p = 0.0f;
        C((int) f);
        g();
    }

    public void C(float f) {
        if (this.p == f) {
            return;
        }
        float fB = eac.b(f, o(), n());
        this.p = fB;
        if (this.w) {
            fB = (float) Math.floor(fB);
        }
        this.q = fB;
        this.o = 0L;
        g();
    }

    public void D(float f) {
        E(this.s, f);
    }

    public void E(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        et6 et6Var = this.u;
        float fP = et6Var == null ? -3.4028235E38f : et6Var.p();
        et6 et6Var2 = this.u;
        float f3 = et6Var2 == null ? Float.MAX_VALUE : et6Var2.f();
        float fB = eac.b(f, fP, f3);
        float fB2 = eac.b(f2, fP, f3);
        if (fB == this.s && fB2 == this.t) {
            return;
        }
        this.s = fB;
        this.t = fB2;
        C((int) eac.b(this.q, fB, fB2));
    }

    public void F(int i) {
        E(i, (int) this.t);
    }

    public void G(float f) {
        this.m = f;
    }

    public void H(boolean z) {
        this.w = z;
    }

    public final void I() {
        if (this.u == null) {
            return;
        }
        float f = this.q;
        if (f < this.s || f > this.t) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.s), Float.valueOf(this.t), Float.valueOf(this.q)));
        }
    }

    @Override // com.oplus.aiunit.vision.i41
    public void a() {
        super.a();
        b(q());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        r();
        a();
        w();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        v();
        if (this.u == null || !isRunning()) {
            return;
        }
        ima.a("LottieValueAnimator#doFrame");
        float fM = (this.o != 0 ? j - r1 : 0L) / m();
        float f = this.p;
        if (q()) {
            fM = -fM;
        }
        float f2 = f + fM;
        boolean zD = eac.d(f2, o(), n());
        float f3 = this.p;
        float fB = eac.b(f2, o(), n());
        this.p = fB;
        if (this.w) {
            fB = (float) Math.floor(fB);
        }
        this.q = fB;
        this.o = j;
        if (!this.w || this.p != f3) {
            g();
        }
        if (!zD) {
            if (getRepeatCount() == -1 || this.r < getRepeatCount()) {
                s();
                d();
                this.r++;
                if (getRepeatMode() == 2) {
                    this.n = !this.n;
                    z();
                } else {
                    float fN = q() ? n() : o();
                    this.p = fN;
                    this.q = fN;
                }
                this.o = j;
            } else {
                float fO = this.m < 0.0f ? o() : n();
                this.p = fO;
                this.q = fO;
                w();
                r();
                b(q());
            }
        }
        I();
        ima.b("LottieValueAnimator#doFrame");
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float getAnimatedFraction() {
        float fO;
        float fN;
        float fO2;
        if (this.u == null) {
            return 0.0f;
        }
        if (q()) {
            fO = n() - this.q;
            fN = n();
            fO2 = o();
        } else {
            fO = this.q - o();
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
        et6 et6Var = this.u;
        if (et6Var == null) {
            return 0L;
        }
        return (long) et6Var.d();
    }

    public void i() {
        this.u = null;
        this.s = -2.1474836E9f;
        this.t = 2.1474836E9f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.v;
    }

    @MainThread
    public void j() {
        w();
        r();
        b(q());
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float k() {
        et6 et6Var = this.u;
        if (et6Var == null) {
            return 0.0f;
        }
        return (this.q - et6Var.p()) / (this.u.f() - this.u.p());
    }

    public float l() {
        return this.q;
    }

    public final float m() {
        et6 et6Var = this.u;
        if (et6Var == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / et6Var.i()) / Math.abs(this.m);
    }

    public float n() {
        et6 et6Var = this.u;
        if (et6Var == null) {
            return 0.0f;
        }
        float f = this.t;
        return f == 2.1474836E9f ? et6Var.f() : f;
    }

    public float o() {
        et6 et6Var = this.u;
        if (et6Var == null) {
            return 0.0f;
        }
        float f = this.s;
        return f == -2.1474836E9f ? et6Var.p() : f;
    }

    public float p() {
        return this.m;
    }

    public final boolean q() {
        return p() < 0.0f;
    }

    public final void r() {
        if (this.l.isEmpty()) {
            return;
        }
        try {
            Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "lottie_animator", System.identityHashCode(this));
        } catch (Error | Exception unused) {
        }
    }

    public final void s() {
        if (this.l.isEmpty()) {
            return;
        }
        try {
            Trace.traceBegin(Trace.TRACE_TAG_VIEW, "AnimatorStart " + this.l);
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
            Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, "lottie_animator", System.identityHashCode(this));
        } catch (Error | Exception unused) {
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.n) {
            return;
        }
        this.n = false;
        z();
    }

    @MainThread
    public void t() {
        w();
        r();
        c();
    }

    @MainThread
    public void u() {
        this.v = true;
        s();
        f(q());
        C((int) (q() ? n() : o()));
        this.o = 0L;
        this.r = 0;
        v();
    }

    public void v() {
        if (isRunning()) {
            x(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    public void w() {
        x(true);
    }

    @MainThread
    public void x(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.v = false;
        }
    }

    @MainThread
    public void y() {
        this.v = true;
        v();
        this.o = 0L;
        if (q() && l() == o()) {
            C(n());
        } else if (!q() && l() == n()) {
            C(o());
        }
        s();
        e();
    }

    public void z() {
        G(-p());
    }
}
