package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.camera.video.AudioStats;
import java.lang.reflect.Method;

/* loaded from: classes9.dex */
public class w3l extends OverScroller implements jd2 {
    public static float p = 12.19f;
    public static boolean q;
    public static float r;
    public c a;
    public c b;
    public Interpolator c;
    public int d;
    public Context e;
    public boolean f;
    public int g;
    public long h;
    public float i;
    public boolean j;
    public long k;
    public long l;
    public boolean m;
    public bi2 n;
    public final Choreographer.FrameCallback o;

    public class a implements Choreographer.FrameCallback {
        public a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            c cVar = w3l.this.a;
            if (cVar != null) {
                cVar.O(j);
            }
            c cVar2 = w3l.this.b;
            if (cVar2 != null) {
                cVar2.O(j);
            }
            w3l w3lVar = w3l.this;
            w3lVar.k = w3lVar.l;
            w3l.this.l = j;
            w3l.this.m = true;
            if (w3l.this.j) {
                return;
            }
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public static class b implements Interpolator {
        public static final float a;
        public static final float b;

        static {
            float fA = 1.0f / a(1.0f);
            a = fA;
            b = 1.0f - (fA * a(1.0f));
        }

        public static float a(float f) {
            float f2 = f * 8.0f;
            return f2 < 1.0f ? f2 - (1.0f - ((float) Math.exp(-f2))) : ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f) + 0.36787945f;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float fA = a * a(f);
            return fA > 0.0f ? fA + b : fA;
        }
    }

    public static class c {
        public static float O = 1.0f;
        public static double P = 2.5d;
        public static double Q = 2.5d;
        public static float R = 0.2f;
        public long A;
        public boolean B;
        public boolean C;
        public Choreographer D;
        public double E;
        public int F;
        public int G;
        public int H;
        public int I;
        public int J;
        public boolean K;
        public boolean L;
        public xg2 M;
        public Method N;
        public b a;
        public b b;
        public b c;
        public a d = new a();
        public a e = new a();
        public a f = new a();
        public C0581c g = new C0581c(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE);
        public float h;
        public double i;
        public double j;
        public double k;
        public double l;
        public int m;
        public int n;
        public int o;
        public long p;
        public int q;
        public boolean r;
        public boolean s;
        public boolean t;
        public float u;
        public long v;
        public long w;
        public long x;
        public long y;
        public long z;

        public static class a {
            public double a;
            public double b;
        }

        public static class b {
            public double a;
            public double b;

            public b(double d, double d2) {
                this.a = a((float) d);
                this.b = d((float) d2);
            }

            public final float a(float f) {
                if (f == 0.0f) {
                    return 0.0f;
                }
                return ((f - 8.0f) * 3.0f) + 25.0f;
            }

            public void b(double d) {
                this.a = a((float) d);
            }

            public void c(double d) {
                this.b = d((float) d);
            }

            public final double d(float f) {
                return f == 0.0f ? AudioStats.AUDIO_AMPLITUDE_NONE : ((f - 30.0f) * 3.62f) + 194.0f;
            }
        }

        /* renamed from: com.oplus.aiunit.vision.w3l$c$c, reason: collision with other inner class name */
        public static class C0581c {
            public double a;
            public double b;
            public double c;
            public double d;

            public C0581c(double d, double d2, double d3, double d4) {
                this.a = d;
                this.b = d2;
                this.c = d3;
                this.d = d4;
            }
        }

        public c() {
            float f = R;
            this.h = f;
            this.i = 20.0d;
            this.j = 0.05d;
            this.q = 1;
            this.r = false;
            this.u = 0.83f;
            this.b = new b(f, AudioStats.AUDIO_AMPLITUDE_NONE);
            this.c = new b(12.1899995803833d, 16.0d);
            H(this.b);
            this.K = true;
            int iF = uxn.f();
            if (iF == 2) {
                P = 3.799999952316284d;
                Q = 3.4000000953674316d;
            } else if (iF >= 3) {
                P = 4.5d;
                Q = 4.0d;
                R = 0.24f;
            }
        }

        public final float A() {
            return 5.0f;
        }

        public double B() {
            return this.d.b;
        }

        public void C(int i, int i2) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.v = jCurrentAnimationTimeMillis;
            this.w = jCurrentAnimationTimeMillis;
            this.q = 1;
            O = 1.0f;
            this.b.b(this.h);
            this.b.c(AudioStats.AUDIO_AMPLITUDE_NONE);
            H(this.b);
            I(i, true);
            K(i2);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.x = jElapsedRealtime;
            this.y = jElapsedRealtime;
        }

        public boolean D() {
            if (Math.abs(this.d.b) <= x()) {
                return r(this.d) <= s() || this.a.b == AudioStats.AUDIO_AMPLITUDE_NONE;
            }
            return false;
        }

        public final boolean E() {
            if (Math.abs(this.d.b) >= A()) {
                return false;
            }
            if (!w3l.q) {
                return true;
            }
            Log.d("SpringOverScroller", this + " lostVelocity");
            return true;
        }

        public void F(int i, int i2, int i3) {
            a aVar = this.d;
            aVar.a = i;
            a aVar2 = this.e;
            aVar2.a = AudioStats.AUDIO_AMPLITUDE_NONE;
            aVar2.b = AudioStats.AUDIO_AMPLITUDE_NONE;
            a aVar3 = this.f;
            aVar3.a = i2;
            aVar3.b = aVar.b;
        }

        public void G() {
            a aVar = this.d;
            double d = aVar.a;
            this.l = d;
            this.f.a = d;
            aVar.b = AudioStats.AUDIO_AMPLITUDE_NONE;
            this.s = false;
            this.C = true;
        }

        public void H(b bVar) {
            if (bVar == null) {
                throw new IllegalArgumentException("springConfig is required");
            }
            this.a = bVar;
        }

        public void I(double d, boolean z) {
            this.k = d;
            if (!this.r) {
                this.e.a = AudioStats.AUDIO_AMPLITUDE_NONE;
                this.f.a = AudioStats.AUDIO_AMPLITUDE_NONE;
            }
            this.d.a = d;
            if (z) {
                G();
            }
        }

        public void J(double d) {
            if (this.l == d) {
                return;
            }
            this.k = q();
            this.l = d;
            this.K = false;
        }

        public void K(double d) {
            if (Math.abs(d - this.d.b) < 1.0000000116860974E-7d) {
                return;
            }
            this.d.b = d;
        }

        public boolean L(int i, int i2, int i3, boolean z) {
            double d = i;
            I(d, false);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.x = jElapsedRealtime;
            this.y = jElapsedRealtime;
            if (i <= i3 && i >= i2 && !z) {
                H(new b(this.h, AudioStats.AUDIO_AMPLITUDE_NONE));
                return false;
            }
            if (i > i3) {
                J(i3);
            } else if (i < i2) {
                J(i2);
            } else if (z) {
                J(d);
            }
            this.s = true;
            this.c.b(w3l.p);
            this.c.c(this.u * 16.0f);
            H(this.c);
            return true;
        }

        public void M(int i, int i2, int i3, long j) {
            this.m = i;
            int i4 = i + i2;
            this.o = i4;
            this.l = i4;
            this.n = i3;
            this.p = j;
            H(this.b);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.x = jElapsedRealtime;
            this.y = jElapsedRealtime;
        }

        public boolean N() {
            c cVar;
            n();
            if (this.s) {
                if (D()) {
                    return false;
                }
                a aVar = this.d;
                double d = aVar.a;
                double dR = r(aVar);
                if (!this.t && dR < 180.0d) {
                    this.t = true;
                } else if (dR < 0.25d) {
                    this.d.a = this.l;
                    this.t = false;
                    this.s = false;
                    this.C = true;
                    return false;
                }
                while (true) {
                    C0581c c0581c = this.g;
                    a aVar2 = this.d;
                    c0581c.a = aVar2.a;
                    c0581c.b = aVar2.b;
                    c0581c.c = this.f.a;
                    cVar = this;
                    C0581c c0581cO = cVar.o(c0581c, this.a, this.l, w3l.r);
                    a aVar3 = cVar.f;
                    aVar3.b = c0581cO.d;
                    aVar3.a = c0581cO.c;
                    a aVar4 = cVar.d;
                    aVar4.b = c0581cO.b;
                    double d2 = c0581cO.a;
                    aVar4.a = d2;
                    if (Math.abs(d - d2) > 0.5d || !cVar.s || cVar.D()) {
                        break;
                    }
                    this = cVar;
                }
                cVar.q++;
            } else {
                if (D()) {
                    this.C = true;
                    return false;
                }
                long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float fW = w();
                if (fW != 0.0f) {
                    float unused = w3l.r = Math.min((fW / 1000.0f) / 1000000.0f, (jCurrentAnimationTimeMillis - this.w) / 1000.0f);
                }
                this.w = jCurrentAnimationTimeMillis;
                double d3 = this.d.a;
                if (!this.L || this.s) {
                    m();
                } else {
                    if (this.H <= 0) {
                        if (w3l.q) {
                            Log.d("SpringOverScroller", this + " update end : SPLINE OSpring error duration");
                        }
                        return false;
                    }
                    k(Math.max(jCurrentAnimationTimeMillis - this.v, 0.0f) / this.H);
                }
                double d4 = this.d.a;
                double dAbs = Math.abs(d4 - d3);
                if (!this.L && dAbs < this.E && w3l.r != 0.0f) {
                    if (w3l.q) {
                        Log.d("SpringOverScroller", this + " update end : deltaPosition < 0.2");
                    }
                    return false;
                }
                if (this.L && E()) {
                    if (w3l.q) {
                        Log.d("SpringOverScroller", this + " update end : lostVelocity when BALLISTIC (or only SPLINE)");
                    }
                    return false;
                }
                double d5 = this.l;
                if ((d3 - d5) * (d4 - d5) <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                    this.d.a = d5;
                    if (w3l.q) {
                        Log.d("SpringOverScroller", this + " update end : reaching final " + this.l);
                    }
                    return false;
                }
                if (Double.isNaN(this.d.b) || Double.isNaN(this.d.a)) {
                    if (w3l.q) {
                        Log.d("SpringOverScroller", this + " update end : mVelocity or mPosition NaN ");
                    }
                    return false;
                }
                cVar = this;
            }
            if (w3l.q) {
                Log.d("SpringOverScroller", cVar + " <<< FLING_MODE: update mSplineDuration:" + cVar.G + " ,elapsedInternalTime:" + (cVar.w - cVar.v) + " ,mFinal:" + cVar.l + " ,position:" + cVar.d.a + " ,velocity:" + cVar.d.b + " ,tension: " + cVar.a.b + " ,friction: " + cVar.a.a + " ,mOplusCount:" + cVar.q + " >>> ");
            }
            return true;
        }

        public final void O(long j) {
            this.z = this.A;
            this.A = j;
            this.B = true;
        }

        public void P(float f) {
            a aVar = this.d;
            int i = this.m;
            aVar.a = i + Math.round(f * (this.o - i));
        }

        public final void i() {
            if (this.s || this.q != 1) {
                return;
            }
            if (Math.abs(this.d.b) > 4000.0d && Math.abs(this.d.b) < 10000.0d) {
                this.a.a = P;
            } else if (Math.abs(this.d.b) <= 4000.0d) {
                this.a.a = Q;
            }
        }

        public void j(float f) {
            int i = (int) f;
            this.J = i;
            this.l = this.k + i;
            if (w3l.q) {
                Log.d("SpringOverScroller", "adjustSimulateSplineDistance: StartValue = " + this.k + " EndValue = " + this.l + " SimulateSplineDistance = " + this.J);
            }
        }

        public final void k(float f) {
            float interpolation = this.M.getInterpolation(f);
            a aVar = this.d;
            aVar.a = (this.J * interpolation) + this.k;
            aVar.b = ((this.M.b(f) * this.J) / this.H) * 1000.0f;
            if (w3l.q) {
                Log.d("SpringOverScroller", " calculateCurStateWithInterpolator fraction:" + f + ", ratio: " + interpolation + ", position : " + this.d.a + ", mVelocity: " + this.d.b);
            }
            this.q++;
        }

        public final int[] l(double d, boolean z) {
            float f;
            boolean z2;
            a aVar = this.d;
            int i = (int) aVar.a;
            int i2 = (int) aVar.b;
            int i3 = this.q;
            boolean z3 = this.K;
            a aVar2 = this.f;
            double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
            aVar2.a = AudioStats.AUDIO_AMPLITUDE_NONE;
            aVar2.b = AudioStats.AUDIO_AMPLITUDE_NONE;
            float f2 = 1000.0f;
            float unused = w3l.r = (w() / 1000000.0f) / 1000.0f;
            if (w3l.r == 0.0f) {
                n();
            }
            if (w3l.q) {
                Log.d("SpringOverScroller", this + " calculateFinalPosition finalValue " + d + " savedPosition " + i + " savedVelocity " + i2 + ", mRefreshTime: " + w3l.r);
            }
            boolean z4 = true;
            this.q = 1;
            boolean z5 = false;
            while (!this.K) {
                double d3 = this.d.a;
                if (z) {
                    f = f2;
                    k(((this.q * w3l.r) * f2) / this.H);
                } else {
                    f = f2;
                    m();
                }
                double d4 = d2;
                double d5 = this.d.a;
                double dAbs = Math.abs(d5 - d3);
                if (E()) {
                    if (w3l.q) {
                        Log.d("SpringOverScroller", this + " calculateFinalPosition lostVelocity");
                    }
                    this.K = z4;
                }
                if (dAbs < this.E) {
                    if (w3l.q) {
                        Log.d("SpringOverScroller", this + " calculateFinalPosition deltaPosition < " + this.E);
                    }
                    z2 = true;
                    this.K = true;
                } else {
                    z2 = true;
                }
                if (d != -1.0d && !z5 && (d3 - d) * (d5 - d) <= d4) {
                    this.d.a = d;
                    if (z) {
                        this.n = (int) (this.q * w3l.r * f);
                    } else {
                        this.F = (int) (this.q * w3l.r * f);
                    }
                    if (w3l.q) {
                        Log.d("SpringOverScroller", this + " calculateFinalPosition reaching edge" + d);
                    }
                    z5 = z2;
                }
                z4 = z2;
                f2 = f;
                d2 = d4;
            }
            double d6 = d2;
            int i4 = (int) this.d.a;
            float f3 = this.q * w3l.r;
            a aVar3 = this.d;
            aVar3.a = i;
            aVar3.b = i2;
            this.q = i3;
            a aVar4 = this.f;
            aVar4.a = d6;
            aVar4.b = d6;
            this.K = z3;
            return new int[]{i4, (int) (f3 * f2)};
        }

        public final void m() {
            i();
            C0581c c0581c = this.g;
            a aVar = this.d;
            c0581c.a = aVar.a;
            c0581c.b = aVar.b;
            c0581c.c = this.f.a;
            C0581c c0581cO = o(c0581c, this.a, this.l, w3l.r);
            this.q++;
            a aVar2 = this.d;
            aVar2.a = c0581cO.a;
            aVar2.b = c0581cO.b;
            a aVar3 = this.f;
            aVar3.a = c0581cO.c;
            aVar3.b = c0581cO.d;
        }

        public void n() {
            this.y = SystemClock.elapsedRealtime();
            if (this.B) {
                this.B = false;
                if (w3l.q) {
                    Log.d("SpringOverScroller", "update if: " + ((this.A - this.z) / 1.0E9f));
                }
                float unused = w3l.r = Math.max(0.008f, (this.A - this.z) / 1.0E9f);
            } else {
                if (w3l.q) {
                    Log.d("SpringOverScroller", "update else: " + ((this.y - this.x) / 1000.0f));
                }
                float unused2 = w3l.r = Math.max(0.008f, (this.y - this.x) / 1000.0f);
            }
            if (w3l.r > 0.025f) {
                if (w3l.q) {
                    Log.d("SpringOverScroller", "update: error mRefreshTime = " + w3l.r);
                }
                float unused3 = w3l.r = 0.008f;
            }
            if (w3l.q) {
                Log.d("SpringOverScroller", "update: mRefreshTime = " + w3l.r + " mLastComputeTime = " + this.x);
            }
            this.x = this.y;
        }

        public final C0581c o(C0581c c0581c, b bVar, double d, float f) {
            double d2 = c0581c.a;
            double d3 = c0581c.b;
            double d4 = c0581c.c;
            double d5 = bVar.b;
            double d6 = bVar.a;
            double d7 = (d - d4) * d5;
            double d8 = f;
            double d9 = d3 + ((d7 * d8) / 2.0d);
            double d10 = ((d - (((d3 * d8) / 2.0d) + d2)) * d5) - (d6 * d9);
            double d11 = d3 + ((d10 * d8) / 2.0d);
            double d12 = ((d - (d2 + ((d9 * d8) / 2.0d))) * d5) - (d6 * d11);
            double d13 = d2 + (d11 * d8);
            double d14 = d3 + (d12 * d8);
            double d15 = (d7 + ((d10 + d12) * 2.0d) + (((d - d13) * d5) - (d6 * d14))) * 0.16699999570846558d;
            double d16 = d2 + ((d3 + ((d9 + d11) * 2.0d) + d14) * 0.16699999570846558d * d8);
            double d17 = d3 + (d8 * d15);
            c0581c.a = d16;
            c0581c.b = d17;
            c0581c.c = d13;
            c0581c.d = d14;
            if (w3l.q) {
                Log.d("SpringOverScroller", " calculateOnceWithRebound, position : " + d16 + ", mVelocity: " + d17 + ",tempPosition:" + d13 + ",tempVelocity:" + d14 + ",tension:" + d5 + ",friction:" + d6 + ",refreshTime:" + f);
            }
            return c0581c;
        }

        public void p(int i, int i2, int i3, int i4, int i5) {
            if (w3l.q) {
                Log.d("SpringOverScroller", this + " fling start " + i + " min " + i2 + " max " + i3 + " velocity " + i4 + " over " + i5);
            }
            this.E = z(Math.abs(i4));
            this.K = false;
            C(i, i4);
            this.G = 0;
            this.n = 0;
            this.H = 0;
            this.F = 0;
            this.M = new xg2(40.0d, 1.15d, i4, 1.0f, 15000.0f, true);
            C(i, i4);
            float fU = u(Math.abs(i4));
            float fT = t(Math.abs(i4));
            double d = i4 >= 0 ? i3 : i2;
            int[] iArrL = l(d, false);
            int i6 = iArrL[0] - i;
            int i7 = iArrL[1];
            int i8 = this.F;
            if (i8 == 0) {
                i8 = i7;
            }
            this.F = i8;
            this.J = (int) (i6 * fT);
            this.H = (int) (i7 * fU);
            int[] iArrL2 = l(d, true);
            this.I = iArrL2[0] - i;
            int i9 = iArrL2[1];
            this.G = i9;
            int i10 = this.n;
            if (i10 == 0) {
                i10 = i9;
            }
            this.n = i10;
            this.L = i9 == i10;
            if (w3l.q) {
                Log.d("SpringOverScroller", this + " fling mStartTime " + this.v + " mStart " + this.k + " edge " + d + " distanceScale " + fT + " durationScale " + fU + " mWithSpring " + this.L + " [ Distance_old " + i6 + " Distance_new " + this.I + " ] [ SplineDuration_old " + i7 + " Duration_old " + this.F + " SplineDuration_new " + this.G + " mSimulateSplineDistance " + this.J + " Duration_new " + this.n + " ]");
            }
            if (this.L) {
                this.l = Math.max(Math.min(r15, i3), i2);
                return;
            }
            this.I = i6;
            this.G = i7;
            this.n = this.F;
            this.l = Math.max(Math.min(r11, i3), i2);
        }

        public double q() {
            return this.d.a;
        }

        public double r(a aVar) {
            return Math.abs(this.l - aVar.a);
        }

        public double s() {
            return this.j;
        }

        public final float t(float f) {
            float f2;
            float f3 = 1.0f;
            if (f <= 2000.0f) {
                return 1.0f;
            }
            if (f <= 6000.0f) {
                f2 = ((f - 2000.0f) / 4000.0f) * 0.19999999f;
            } else {
                f3 = 0.8f;
                if (f <= 10000.0f) {
                    return 0.8f;
                }
                if (f > 20000.0f) {
                    return 0.4f;
                }
                f2 = ((f - 10000.0f) / 10000.0f) * 0.4f;
            }
            return f3 - f2;
        }

        public final float u(float f) {
            float f2;
            float f3;
            float f4 = 1.3f;
            if (f <= 2000.0f) {
                return 1.3f;
            }
            if (f <= 6000.0f) {
                f2 = (f - 2000.0f) / 4000.0f;
                f3 = 0.49999994f;
            } else {
                f4 = 0.8f;
                if (f <= 10000.0f) {
                    return 0.8f;
                }
                if (f > 20000.0f) {
                    return 0.5f;
                }
                f2 = (f - 10000.0f) / 10000.0f;
                f3 = 0.3f;
            }
            return f4 - (f2 * f3);
        }

        public double v() {
            return this.l;
        }

        public final long w() throws NoSuchMethodException, SecurityException {
            try {
                if (this.D == null) {
                    this.D = Choreographer.getInstance();
                }
                if (this.N == null) {
                    Method declaredMethod = Class.forName("android.view.Choreographer").getDeclaredMethod("getFrameIntervalNanos", null);
                    this.N = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                return ((Long) this.N.invoke(this.D, null)).longValue();
            } catch (Exception e) {
                if (!w3l.q) {
                    return 0L;
                }
                Log.e("SpringOverScroller", "getFrameIntervalNanos error" + e);
                return 0L;
            }
        }

        public double x() {
            return this.i;
        }

        public int y() {
            return this.J;
        }

        public double z(float f) {
            double d = f;
            if (d <= 5000.0d) {
                return 0.2d;
            }
            return d <= 8000.0d ? 0.3d : 0.35d;
        }
    }

    static {
        q = sd2.b || sd2.e("SpringOverScroller", 3);
    }

    public w3l(Context context, Interpolator interpolator) {
        super(context, interpolator);
        this.d = 2;
        this.f = true;
        this.i = 1.0f;
        this.m = false;
        this.o = new a();
        this.a = new c();
        this.b = new c();
        if (interpolator == null) {
            this.c = new b();
        } else {
            this.c = interpolator;
        }
        F(0.016f);
        this.e = context;
        this.n = new bi2(false);
    }

    public static synchronized void I(float f) {
        p = f;
    }

    public void A() {
        if (q) {
            Log.d("SpringOverScroller", "removeChoreographerCallback: remove Callback");
        }
        Choreographer.getInstance().removeFrameCallback(this.o);
    }

    public final void B() {
        this.h = 0L;
        this.g = 0;
        this.i = 1.0f;
    }

    public void C(boolean z) {
        q = z;
    }

    public void D(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        B();
    }

    public void E(boolean z) {
        this.a.r = z;
        this.b.r = z;
    }

    public final void F(float f) {
        r = f;
    }

    public void G(float f) {
        I(f);
    }

    public void H(float f) {
        this.a.u = f;
        this.b.u = f;
    }

    public void J() {
        A();
        z();
        this.j = false;
        this.a.C = false;
        this.b.C = false;
    }

    @Override // com.oplus.aiunit.vision.jd2
    public final int a() {
        return (int) Math.round(this.a.q());
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void abortAnimation() {
        if (q) {
            Log.d("SpringOverScroller", "abortAnimation", new Throwable());
        }
        this.d = 2;
        this.a.G();
        this.b.G();
        this.j = true;
        this.n.b(false);
    }

    @Override // com.oplus.aiunit.vision.jd2
    public final int b() {
        return (int) this.b.v();
    }

    @Override // com.oplus.aiunit.vision.jd2
    public final int c() {
        return (int) this.a.v();
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public boolean computeScrollOffset() {
        if (f()) {
            this.j = this.a.C && this.b.C;
            return false;
        }
        int i = this.d;
        if (i == 0) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.a.p;
            int i2 = this.a.n;
            if (jCurrentAnimationTimeMillis < i2) {
                float interpolation = this.c.getInterpolation(jCurrentAnimationTimeMillis / i2);
                this.a.P(interpolation);
                this.b.P(interpolation);
            } else {
                this.a.P(1.0f);
                this.b.P(1.0f);
                abortAnimation();
            }
        } else if (i == 1 && !this.a.N() && !this.b.N()) {
            abortAnimation();
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.jd2
    public final int d() {
        return (int) Math.round(this.b.q());
    }

    @Override // com.oplus.aiunit.vision.jd2
    public void e(int i) {
    }

    @Override // com.oplus.aiunit.vision.jd2
    public final boolean f() {
        boolean zD = this.a.D();
        boolean zD2 = this.b.D();
        if (q) {
            Log.d("SpringOverScroller", "scrollX is rest: " + this.a.D() + "  scrollY is rest: " + this.b.D() + "  mMode = " + this.d);
        }
        return zD && zD2 && this.d != 0;
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Override // com.oplus.aiunit.vision.jd2
    public float g() {
        return (float) this.a.B();
    }

    @Override // android.widget.OverScroller
    public float getCurrVelocity() {
        double dB = this.a.B();
        double dB2 = this.b.B();
        return (int) Math.sqrt((dB * dB) + (dB2 * dB2));
    }

    @Override // com.oplus.aiunit.vision.jd2
    public float h() {
        return (float) this.b.B();
    }

    @Override // com.oplus.aiunit.vision.jd2
    public void i(float f) {
        this.a.d.b = f;
    }

    @Override // com.oplus.aiunit.vision.jd2
    public void j(float f) {
        this.b.d.b = f;
    }

    @Override // com.oplus.aiunit.vision.jd2
    public void k(Interpolator interpolator) {
        if (interpolator == null) {
            this.c = new b();
        } else {
            this.c = interpolator;
        }
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void notifyHorizontalEdgeReached(int i, int i2, int i3) {
        this.a.F(i, i2, i3);
        springBack(i, 0, 0, i2, 0, 0);
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void notifyVerticalEdgeReached(int i, int i2, int i3) {
        this.b.F(i, i2, i3);
        springBack(0, i, 0, 0, 0, i2);
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public boolean springBack(int i, int i2, int i3, int i4, int i5, int i6) {
        if (q) {
            Log.d("SpringOverScroller", "springBack startX = " + i + " startY = " + i2 + " minX = " + i3 + " minY = " + i5 + " maxY = " + i6, new Throwable());
        }
        boolean zL = this.a.L(i, i3, i4, false);
        boolean zL2 = this.b.L(i2, i5, i6, false);
        if (zL || zL2) {
            this.d = 1;
        }
        return zL || zL2;
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, 250);
    }

    public void u() {
        this.j = true;
    }

    public void v(boolean z) {
        this.n.a(z);
    }

    public void w(int i, int i2, int i3, int i4) {
        if (q) {
            Log.d("SpringOverScroller", "fling startX = " + i + " startY = " + i2 + " velocityX = " + i3 + " velocityY = " + i4, new Throwable());
        }
        this.d = 1;
        this.a.p(i, Integer.MIN_VALUE, Integer.MAX_VALUE, x(i3), 0);
        this.b.p(i2, Integer.MIN_VALUE, Integer.MAX_VALUE, x(i4), 0);
        this.n.b(true);
    }

    public final int x(int i) {
        if (this.f) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i2 = this.g;
            if (i2 > 0) {
                if (jCurrentTimeMillis - this.h > 500 || i < 8000) {
                    B();
                    return i;
                }
                this.h = jCurrentTimeMillis;
                int i3 = i2 + 1;
                this.g = i3;
                if (i3 > 4) {
                    float f = this.i * 1.4f;
                    this.i = f;
                    return Math.max(-70000, Math.min((int) (i * f), 70000));
                }
            } else if (i2 == 0) {
                this.g = i2 + 1;
                this.h = jCurrentTimeMillis;
            }
        }
        return i;
    }

    public boolean y() {
        return this.f;
    }

    public void z() {
        if (q) {
            Log.d("SpringOverScroller", "postChoreographerCallback: post Callback");
        }
        Choreographer.getInstance().postFrameCallback(this.o);
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        w(i, i2, i3, i4);
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (q) {
            Log.d("SpringOverScroller", "startScroll startX = " + i + " startY = " + i2 + " dx = " + i3 + " dy = " + i4 + " duration = " + i5, new Throwable());
        }
        this.d = 0;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.a.M(i, i3, i5, jCurrentAnimationTimeMillis);
        this.b.M(i2, i4, i5, jCurrentAnimationTimeMillis);
        this.n.b(true);
    }

    public w3l(Context context) {
        this(context, null);
    }
}
