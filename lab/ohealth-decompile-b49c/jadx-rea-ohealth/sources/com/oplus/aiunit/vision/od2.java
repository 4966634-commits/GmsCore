package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.camera.video.AudioStats;

/* loaded from: classes9.dex */
public class od2 extends OverScroller implements jd2 {
    public static final Interpolator f = new a();
    public b a;
    public b b;
    public Interpolator c;
    public int d;
    public bi2 e;

    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    public static class b {
        public static final float r = (float) (Math.log(0.78d) / Math.log(0.9d));
        public static final float[] s = new float[101];
        public static final float[] t = new float[101];
        public int a;
        public int b;
        public int c;
        public int d;
        public float e;
        public float f;
        public long g;
        public int h;
        public int k;
        public int l;
        public int n;
        public float q;
        public float i = 1.0f;
        public float j = 1.0f;
        public float o = ViewConfiguration.getScrollFriction() * 2.5f;
        public int p = 0;
        public boolean m = true;

        static {
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11 = 0.0f;
            int i = 0;
            float f12 = 0.0f;
            while (true) {
                float f13 = 1.0f;
                if (i >= 100) {
                    s[100] = 1.0f;
                    t[100] = 1.0f;
                    return;
                }
                float f14 = i / 100.0f;
                float f15 = 1.0f;
                while (true) {
                    f = ((f15 - f11) / 2.0f) + f11;
                    f2 = f13 - f;
                    f3 = f * 3.0f * f2;
                    f4 = f * f * f;
                    float f16 = (((f2 * 0.175f) + (f * 0.35000002f)) * f3) + f4;
                    f5 = f13;
                    f6 = f14;
                    if (Math.abs(f16 - f14) < 1.0E-5d) {
                        break;
                    }
                    if (f16 > f6) {
                        f15 = f;
                    } else {
                        f11 = f;
                    }
                    f13 = f5;
                    f14 = f6;
                }
                s[i] = (f3 * ((f2 * 0.5f) + f)) + f4;
                float f17 = f5;
                while (true) {
                    f7 = ((f17 - f12) / 2.0f) + f12;
                    f8 = f5 - f7;
                    f9 = f7 * 3.0f * f8;
                    f10 = f7 * f7 * f7;
                    float f18 = (((f8 * 0.5f) + f7) * f9) + f10;
                    if (Math.abs(f18 - f6) < 1.0E-5d) {
                        break;
                    } else if (f18 > f6) {
                        f17 = f7;
                    } else {
                        f12 = f7;
                    }
                }
                t[i] = (f9 * ((f8 * 0.175f) + (f7 * 0.35000002f))) + f10;
                i++;
            }
        }

        public b(Context context) {
            this.q = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        }

        public static float o(int i) {
            return i > 0 ? -2000.0f : 2000.0f;
        }

        public final void A(int i, int i2, int i3) {
            this.m = false;
            this.p = 1;
            this.b = i;
            this.a = i;
            this.c = i2;
            int i4 = i - i2;
            this.f = o(i4);
            this.d = -i4;
            this.n = Math.abs(i4);
            this.h = (int) (Math.sqrt((i4 * (-2.0f)) / this.f) * 1000.0d);
        }

        public boolean B() {
            float f;
            float f2;
            double d;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.g;
            if (jCurrentAnimationTimeMillis == 0) {
                return this.h > 0;
            }
            int i = this.h;
            if (jCurrentAnimationTimeMillis > i) {
                return false;
            }
            int i2 = this.p;
            if (i2 == 0) {
                int i3 = this.k;
                float f3 = jCurrentAnimationTimeMillis / i3;
                int i4 = (int) (f3 * 100.0f);
                if (i4 >= 100 || i4 < 0) {
                    f = 1.0f;
                    f2 = 0.0f;
                } else {
                    float f4 = i4 / 100.0f;
                    int i5 = i4 + 1;
                    float[] fArr = s;
                    float f5 = fArr[i4];
                    f2 = (fArr[i5] - f5) / ((i5 / 100.0f) - f4);
                    f = f5 + ((f3 - f4) * f2);
                }
                int i6 = this.l;
                this.e = ((f2 * i6) / i3) * 1000.0f;
                d = f * i6;
            } else if (i2 == 1) {
                float f6 = jCurrentAnimationTimeMillis / i;
                float f7 = f6 * f6;
                float fSignum = Math.signum(this.d);
                int i7 = this.n;
                this.e = fSignum * i7 * 6.0f * ((-f6) + f7);
                d = i7 * fSignum * ((3.0f * f7) - ((2.0f * f6) * f7));
            } else if (i2 != 2) {
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
            } else {
                float f8 = jCurrentAnimationTimeMillis / 1000.0f;
                int i8 = this.d;
                float f9 = this.f;
                this.e = i8 + (f9 * f8);
                d = (i8 * f8) + (((f9 * f8) * f8) / 2.0f);
            }
            this.b = this.a + ((int) Math.round(d));
            return true;
        }

        public void C(float f) {
            this.b = this.a + Math.round(f * (this.c - r0));
        }

        public final void j(int i, int i2, int i3) {
            float fAbs = Math.abs((i3 - i) / (i2 - i));
            int i4 = (int) (fAbs * 100.0f);
            if (i4 >= 100 || i4 < 0) {
                return;
            }
            float f = i4 / 100.0f;
            int i5 = i4 + 1;
            float[] fArr = t;
            float f2 = fArr[i4];
            this.h = (int) (this.h * (f2 + (((fAbs - f) / ((i5 / 100.0f) - f)) * (fArr[i5] - f2))));
        }

        public boolean k() {
            int i = this.p;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                if (i == 2) {
                    this.g += this.h;
                    A(this.c, this.a, 0);
                }
            } else {
                if (this.h >= this.k) {
                    return false;
                }
                int i2 = this.c;
                this.b = i2;
                this.a = i2;
                int i3 = (int) this.e;
                this.d = i3;
                this.f = o(i3);
                this.g += this.h;
                t();
            }
            B();
            return true;
        }

        public void l() {
            this.b = this.c;
            this.m = true;
        }

        public final void m(int i, int i2, int i3) {
            float f = (-i3) / this.f;
            float f2 = i3;
            float fSqrt = (float) Math.sqrt((((((f2 * f2) / 2.0f) / Math.abs(r1)) + Math.abs(i2 - i)) * 2.0d) / Math.abs(this.f));
            this.g -= (int) ((fSqrt - f) * 1000.0f);
            this.b = i2;
            this.a = i2;
            this.d = (int) ((-this.f) * fSqrt);
        }

        public void n(int i, int i2, int i3, int i4, int i5) {
            double dQ;
            this.n = i5;
            this.m = false;
            float f = i2;
            this.e = f;
            this.d = i2;
            this.h = 0;
            this.k = 0;
            this.g = AnimationUtils.currentAnimationTimeMillis();
            this.b = i;
            this.a = i;
            if (i > i4 || i < i3) {
                x(i, i3, i4, i2);
                return;
            }
            float f2 = this.j;
            if (f2 != 1.0f) {
                i2 = (int) (f * f2);
                float f3 = i2;
                this.e = f3;
                this.d = Math.round(f3 * f2);
            }
            this.p = 0;
            if (i2 != 0) {
                int iRound = Math.round(r(i2) * this.i);
                this.h = iRound;
                this.k = iRound;
                dQ = q(i2);
            } else {
                dQ = AudioStats.AUDIO_AMPLITUDE_NONE;
            }
            int iSignum = (int) (dQ * Math.signum(i2));
            this.l = iSignum;
            int i6 = i + iSignum;
            this.c = i6;
            if (i6 < i3) {
                j(this.a, i6, i3);
                this.c = i3;
            }
            int i7 = this.c;
            if (i7 > i4) {
                j(this.a, i7, i4);
                this.c = i4;
            }
        }

        public final double p(int i) {
            return Math.log((Math.abs(i) * 0.35f) / (this.o * this.q));
        }

        public final double q(int i) {
            double dP = p(i);
            float f = r;
            return this.o * this.q * Math.exp((f / (f - 1.0d)) * dP);
        }

        public final int r(int i) {
            return (int) (Math.exp(p(i) / (r - 1.0f)) * 1000.0d);
        }

        public void s(int i, int i2, int i3) {
            if (this.p == 0) {
                this.n = i3;
                this.g = AnimationUtils.currentAnimationTimeMillis();
                x(i, i2, i2, (int) this.e);
            }
        }

        public final void t() {
            int i = this.d;
            float f = i * i;
            float fAbs = f / (Math.abs(this.f) * 2.0f);
            float fSignum = Math.signum(this.d);
            int i2 = this.n;
            if (fAbs > i2) {
                this.f = ((-fSignum) * f) / (i2 * 2.0f);
                fAbs = i2;
            }
            this.n = (int) fAbs;
            this.p = 2;
            int i3 = this.a;
            int i4 = this.d;
            if (i4 <= 0) {
                fAbs = -fAbs;
            }
            this.c = i3 + ((int) fAbs);
            this.h = -((int) ((i4 * 1000.0f) / this.f));
        }

        public void u(int i) {
            this.c = i;
            this.l = i - this.a;
            this.m = false;
        }

        public void v(float f) {
            this.o = f;
        }

        public boolean w(int i, int i2, int i3) {
            this.m = true;
            this.b = i;
            this.a = i;
            this.c = i;
            this.d = 0;
            this.g = AnimationUtils.currentAnimationTimeMillis();
            this.h = 0;
            if (i < i2) {
                A(i, i2, 0);
            } else if (i > i3) {
                A(i, i3, 0);
            }
            return !this.m;
        }

        public final void x(int i, int i2, int i3, int i4) {
            if (i > i2 && i < i3) {
                Log.e("COUILocateOverScroller", "startAfterEdge called from a valid position");
                this.m = true;
                return;
            }
            boolean z = i > i3;
            int i5 = z ? i3 : i2;
            if ((i - i5) * i4 >= 0) {
                y(i, i5, i4);
            } else if (q(i4) > Math.abs(r2)) {
                n(i, i4, z ? i2 : i, z ? i : i3, this.n);
            } else {
                A(i, i5, i4);
            }
        }

        public final void y(int i, int i2, int i3) {
            this.f = o(i3 == 0 ? i - i2 : i3);
            m(i, i2, i3);
            t();
        }

        public void z(int i, int i2, int i3) {
            this.m = false;
            this.b = i;
            this.a = i;
            this.c = i + i2;
            this.g = AnimationUtils.currentAnimationTimeMillis();
            this.h = i3;
            this.f = 0.0f;
            this.d = 0;
        }
    }

    public od2(Context context) {
        this(context, null);
    }

    @Override // com.oplus.aiunit.vision.jd2
    public int a() {
        return this.a.b;
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void abortAnimation() {
        this.a.l();
        this.b.l();
        this.e.b(false);
    }

    @Override // com.oplus.aiunit.vision.jd2
    public int b() {
        return this.b.c;
    }

    @Override // com.oplus.aiunit.vision.jd2
    public int c() {
        return this.a.c;
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public boolean computeScrollOffset() {
        if (f()) {
            return false;
        }
        int i = this.d;
        if (i == 0) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.a.g;
            int i2 = this.a.h;
            if (jCurrentAnimationTimeMillis < i2) {
                float interpolation = this.c.getInterpolation(jCurrentAnimationTimeMillis / i2);
                this.a.C(interpolation);
                this.b.C(interpolation);
            } else {
                abortAnimation();
            }
        } else if (i == 1) {
            if (!this.a.m && !this.a.B() && !this.a.k()) {
                this.a.l();
            }
            if (!this.b.m && !this.b.B() && !this.b.k()) {
                this.b.l();
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.jd2
    public int d() {
        return this.b.b;
    }

    @Override // com.oplus.aiunit.vision.jd2
    public void e(int i) {
        if (i == -1) {
            return;
        }
        this.a.u(i);
    }

    @Override // com.oplus.aiunit.vision.jd2
    public boolean f() {
        return this.a.m && this.b.m;
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fling(i, i2, i3, i4, i5, i6, i7, i8, 0, 0);
    }

    @Override // com.oplus.aiunit.vision.jd2
    public float g() {
        return this.a.e;
    }

    @Override // android.widget.OverScroller
    public float getCurrVelocity() {
        return (float) Math.hypot(this.a.e, this.b.e);
    }

    @Override // com.oplus.aiunit.vision.jd2
    public float h() {
        return this.b.e;
    }

    @Override // com.oplus.aiunit.vision.jd2
    public void i(float f2) {
        this.a.e = f2;
    }

    @Override // com.oplus.aiunit.vision.jd2
    public void j(float f2) {
        this.b.e = f2;
    }

    @Override // com.oplus.aiunit.vision.jd2
    public void k(Interpolator interpolator) {
        if (interpolator == null) {
            this.c = f;
        } else {
            this.c = interpolator;
        }
    }

    public void l(boolean z) {
        this.e.a(z);
    }

    public void m(int i, int i2, int i3, int i4) {
        this.d = 1;
        this.a.n(i, i3, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        this.b.n(i2, i4, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        this.e.b(true);
    }

    public void n(float f2) {
        this.a.i = f2;
        this.b.i = f2;
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void notifyHorizontalEdgeReached(int i, int i2, int i3) {
        this.a.s(i, i2, i3);
        springBack(i, 0, 0, 0, 0, 0);
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void notifyVerticalEdgeReached(int i, int i2, int i3) {
        this.b.s(i, i2, i3);
        springBack(0, i, 0, 0, 0, 0);
    }

    public void o(float f2) {
        this.a.v(f2);
        this.b.v(f2);
    }

    public void p(float f2) {
        this.a.j = f2;
    }

    public void q(float f2) {
        this.b.j = f2;
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public boolean springBack(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean zW = this.a.w(i, i3, i4);
        boolean zW2 = this.b.w(i2, i5, i6);
        if (zW || zW2) {
            this.d = 1;
        }
        return zW || zW2;
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, 250);
    }

    public od2(Context context, Interpolator interpolator) {
        super(context, interpolator);
        this.a = new b(context);
        this.b = new b(context);
        if (interpolator == null) {
            this.c = f;
        } else {
            this.c = interpolator;
        }
        this.e = new bi2(false);
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (i2 > i8 || i2 < i7) {
            springBack(i, i2, i5, i6, i7, i8);
        } else {
            m(i, i2, i3, i4);
        }
    }

    @Override // android.widget.OverScroller, com.oplus.aiunit.vision.jd2
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        this.d = 0;
        this.a.z(i, i3, i5);
        this.b.z(i2, i4, i5);
        this.e.b(true);
    }
}
