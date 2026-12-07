package com.coui.appcompat.animation.dynamicanimation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import androidx.camera.video.AudioStats;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* loaded from: classes9.dex */
public final class b extends COUIDynamicAnimation<b> {
    public c G;
    public float H;
    public boolean I;

    public b(FloatValueHolder floatValueHolder) {
        super(floatValueHolder);
        this.G = null;
        this.H = Float.MAX_VALUE;
        this.I = false;
    }

    public c A() {
        return this.G;
    }

    public boolean B(float f, float f2) {
        return this.G.f(f, f2);
    }

    public void C() {
        if (!y()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        c();
        float f = this.H;
        if (f != Float.MAX_VALUE) {
            this.G.k(f);
            this.H = Float.MAX_VALUE;
        }
        this.d = this.G.b();
        this.c = 0.0f;
        this.I = false;
    }

    public final void D() {
        c cVar = this.G;
        if (cVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dB = cVar.b();
        if (dB > this.k) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dB < this.l) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    public b E(c cVar) {
        this.G = cVar;
        return this;
    }

    public void F() {
        if (!y()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!this.h && Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.j) {
            this.I = true;
        }
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public boolean h(long j) {
        return ((float) j) >= (A().c() * 1000.0f) + 50.0f;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public void j(long j) {
        super.j(j);
        float fA = A().a();
        if (fA > 0.0f) {
            float f = j;
            r(this.d);
            s(this.c);
            if (f >= fA) {
                A().p(A().c());
                A().h(0.0f);
                return;
            }
            float fD = A().d();
            A().p(fD + ((A().c() - fD) * (f / fA)));
            A().h(fA - f);
        }
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public void t(float f) {
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public void u() {
        D();
        this.G.n(g());
        super.u();
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public boolean w(long j) {
        if (this.I) {
            float f = this.H;
            if (f != Float.MAX_VALUE) {
                this.G.k(f);
                this.H = Float.MAX_VALUE;
            }
            this.d = this.G.b();
            this.c = 0.0f;
            this.I = false;
            return true;
        }
        if (this.H != Float.MAX_VALUE) {
            this.G.b();
            long j2 = j / 2;
            COUIDynamicAnimation.p pVarQ = this.G.q(this.d, this.c, j2);
            this.G.k(this.H);
            this.H = Float.MAX_VALUE;
            COUIDynamicAnimation.p pVarQ2 = this.G.q(pVarQ.a, pVarQ.b, j2);
            this.d = pVarQ2.a;
            this.c = pVarQ2.b;
        } else {
            COUIDynamicAnimation.p pVarQ3 = this.G.q(this.d, this.c, j);
            this.d = pVarQ3.a;
            this.c = pVarQ3.b;
        }
        float fMax = Math.max(this.d, this.l);
        this.d = fMax;
        float fMin = Math.min(fMax, this.k);
        this.d = fMin;
        if (!B(fMin, this.c)) {
            return false;
        }
        this.d = this.G.b();
        this.c = 0.0f;
        return true;
    }

    public void x(float f) {
        if (i()) {
            this.H = f;
            return;
        }
        if (this.G == null) {
            this.G = new c(f);
        }
        this.G.k(f);
        u();
    }

    public boolean y() {
        return this.G.b > AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    public void z() {
        super.c();
        this.H = Float.MAX_VALUE;
        this.c = 0.0f;
        this.I = false;
    }

    public <K> b(K k, FloatPropertyCompat<K> floatPropertyCompat) {
        super(k, floatPropertyCompat);
        this.G = null;
        this.H = Float.MAX_VALUE;
        this.I = false;
    }

    public <K> b(K k, FloatPropertyCompat<K> floatPropertyCompat, float f) {
        super(k, floatPropertyCompat);
        this.G = null;
        this.H = Float.MAX_VALUE;
        this.I = false;
        this.G = new c(f);
    }
}
