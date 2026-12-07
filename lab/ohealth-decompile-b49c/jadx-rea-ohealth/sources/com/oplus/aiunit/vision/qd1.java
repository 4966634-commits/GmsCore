package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.oplus.aiunit.vision.qd1;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class qd1<T extends qd1<T>> implements Cloneable {
    public boolean B;

    @Nullable
    public Resources.Theme C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean H;
    public int i;

    @Nullable
    public Drawable m;
    public int n;

    @Nullable
    public Drawable o;
    public int p;
    public boolean u;

    @Nullable
    public Drawable w;
    public int x;
    public float j = 1.0f;

    @NonNull
    public ta6 k = ta6.e;

    @NonNull
    public Priority l = Priority.NORMAL;
    public boolean q = true;
    public int r = -1;
    public int s = -1;

    @NonNull
    public nka t = dw6.c();
    public boolean v = true;

    @NonNull
    public npd y = new npd();

    @NonNull
    public Map<Class<?>, gtn<?>> z = new CachedHashCodeArrayMap();

    @NonNull
    public Class<?> A = Object.class;
    public boolean G = true;

    public static boolean M(int i, int i2) {
        return (i & i2) != 0;
    }

    public final float A() {
        return this.j;
    }

    @Nullable
    public final Resources.Theme C() {
        return this.C;
    }

    @NonNull
    public final Map<Class<?>, gtn<?>> D() {
        return this.z;
    }

    public final boolean E() {
        return this.H;
    }

    public final boolean F() {
        return this.E;
    }

    public final boolean G() {
        return this.D;
    }

    public final boolean H(qd1<?> qd1Var) {
        return Float.compare(qd1Var.j, this.j) == 0 && this.n == qd1Var.n && e9o.e(this.m, qd1Var.m) && this.p == qd1Var.p && e9o.e(this.o, qd1Var.o) && this.x == qd1Var.x && e9o.e(this.w, qd1Var.w) && this.q == qd1Var.q && this.r == qd1Var.r && this.s == qd1Var.s && this.u == qd1Var.u && this.v == qd1Var.v && this.E == qd1Var.E && this.F == qd1Var.F && this.k.equals(qd1Var.k) && this.l == qd1Var.l && this.y.equals(qd1Var.y) && this.z.equals(qd1Var.z) && this.A.equals(qd1Var.A) && e9o.e(this.t, qd1Var.t) && e9o.e(this.C, qd1Var.C);
    }

    public final boolean I() {
        return this.q;
    }

    public final boolean J() {
        return L(8);
    }

    public boolean K() {
        return this.G;
    }

    public final boolean L(int i) {
        return M(this.i, i);
    }

    public final boolean N() {
        return this.v;
    }

    public final boolean O() {
        return this.u;
    }

    public final boolean P() {
        return L(2048);
    }

    public final boolean Q() {
        return e9o.v(this.s, this.r);
    }

    @NonNull
    public T R() {
        this.B = true;
        return (T) j0();
    }

    @NonNull
    @CheckResult
    public T U() {
        return (T) a0(DownsampleStrategy.e, new p13());
    }

    @NonNull
    @CheckResult
    public T V() {
        return (T) Z(DownsampleStrategy.d, new r13());
    }

    @NonNull
    @CheckResult
    public T X() {
        return (T) Z(DownsampleStrategy.c, new yt7());
    }

    @NonNull
    public final T Z(@NonNull DownsampleStrategy downsampleStrategy, @NonNull gtn<Bitmap> gtnVar) {
        return (T) i0(downsampleStrategy, gtnVar, false);
    }

    @NonNull
    @CheckResult
    public T a(@NonNull qd1<?> qd1Var) {
        if (this.D) {
            return (T) clone().a(qd1Var);
        }
        if (M(qd1Var.i, 2)) {
            this.j = qd1Var.j;
        }
        if (M(qd1Var.i, 262144)) {
            this.E = qd1Var.E;
        }
        if (M(qd1Var.i, 1048576)) {
            this.H = qd1Var.H;
        }
        if (M(qd1Var.i, 4)) {
            this.k = qd1Var.k;
        }
        if (M(qd1Var.i, 8)) {
            this.l = qd1Var.l;
        }
        if (M(qd1Var.i, 16)) {
            this.m = qd1Var.m;
            this.n = 0;
            this.i &= -33;
        }
        if (M(qd1Var.i, 32)) {
            this.n = qd1Var.n;
            this.m = null;
            this.i &= -17;
        }
        if (M(qd1Var.i, 64)) {
            this.o = qd1Var.o;
            this.p = 0;
            this.i &= -129;
        }
        if (M(qd1Var.i, 128)) {
            this.p = qd1Var.p;
            this.o = null;
            this.i &= -65;
        }
        if (M(qd1Var.i, 256)) {
            this.q = qd1Var.q;
        }
        if (M(qd1Var.i, 512)) {
            this.s = qd1Var.s;
            this.r = qd1Var.r;
        }
        if (M(qd1Var.i, 1024)) {
            this.t = qd1Var.t;
        }
        if (M(qd1Var.i, 4096)) {
            this.A = qd1Var.A;
        }
        if (M(qd1Var.i, 8192)) {
            this.w = qd1Var.w;
            this.x = 0;
            this.i &= -16385;
        }
        if (M(qd1Var.i, 16384)) {
            this.x = qd1Var.x;
            this.w = null;
            this.i &= -8193;
        }
        if (M(qd1Var.i, 32768)) {
            this.C = qd1Var.C;
        }
        if (M(qd1Var.i, 65536)) {
            this.v = qd1Var.v;
        }
        if (M(qd1Var.i, 131072)) {
            this.u = qd1Var.u;
        }
        if (M(qd1Var.i, 2048)) {
            this.z.putAll(qd1Var.z);
            this.G = qd1Var.G;
        }
        if (M(qd1Var.i, 524288)) {
            this.F = qd1Var.F;
        }
        if (!this.v) {
            this.z.clear();
            int i = this.i;
            this.u = false;
            this.i = i & (-133121);
            this.G = true;
        }
        this.i |= qd1Var.i;
        this.y.d(qd1Var.y);
        return (T) k0();
    }

    @NonNull
    public final T a0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull gtn<Bitmap> gtnVar) {
        if (this.D) {
            return (T) clone().a0(downsampleStrategy, gtnVar);
        }
        i(downsampleStrategy);
        return (T) t0(gtnVar, false);
    }

    @NonNull
    public T b() {
        if (this.B && !this.D) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.D = true;
        return (T) R();
    }

    @NonNull
    @CheckResult
    public T b0(int i) {
        return (T) c0(i, i);
    }

    @NonNull
    @CheckResult
    public T c() {
        return (T) r0(DownsampleStrategy.e, new p13());
    }

    @NonNull
    @CheckResult
    public T c0(int i, int i2) {
        if (this.D) {
            return (T) clone().c0(i, i2);
        }
        this.s = i;
        this.r = i2;
        this.i |= 512;
        return (T) k0();
    }

    @Override // 
    @CheckResult
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t = (T) super.clone();
            npd npdVar = new npd();
            t.y = npdVar;
            npdVar.d(this.y);
            CachedHashCodeArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            t.z = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll(this.z);
            t.B = false;
            t.D = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    @CheckResult
    public T d0(@DrawableRes int i) {
        if (this.D) {
            return (T) clone().d0(i);
        }
        this.p = i;
        int i2 = this.i | 128;
        this.o = null;
        this.i = i2 & (-65);
        return (T) k0();
    }

    @NonNull
    @CheckResult
    public T e(@NonNull Class<?> cls) {
        if (this.D) {
            return (T) clone().e(cls);
        }
        this.A = (Class) pse.d(cls);
        this.i |= 4096;
        return (T) k0();
    }

    @NonNull
    @CheckResult
    public T e0(@Nullable Drawable drawable) {
        if (this.D) {
            return (T) clone().e0(drawable);
        }
        this.o = drawable;
        int i = this.i | 64;
        this.p = 0;
        this.i = i & (-129);
        return (T) k0();
    }

    public boolean equals(Object obj) {
        if (obj instanceof qd1) {
            return H((qd1) obj);
        }
        return false;
    }

    @NonNull
    @CheckResult
    public T f(@NonNull ta6 ta6Var) {
        if (this.D) {
            return (T) clone().f(ta6Var);
        }
        this.k = (ta6) pse.d(ta6Var);
        this.i |= 4;
        return (T) k0();
    }

    @NonNull
    @CheckResult
    public T f0(@NonNull Priority priority) {
        if (this.D) {
            return (T) clone().f0(priority);
        }
        this.l = (Priority) pse.d(priority);
        this.i |= 8;
        return (T) k0();
    }

    @NonNull
    @CheckResult
    public T g() {
        return (T) l0(td8.b, Boolean.TRUE);
    }

    public T g0(@NonNull epd<?> epdVar) {
        if (this.D) {
            return (T) clone().g0(epdVar);
        }
        this.y.e(epdVar);
        return (T) k0();
    }

    @NonNull
    public final T h0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull gtn<Bitmap> gtnVar) {
        return (T) i0(downsampleStrategy, gtnVar, true);
    }

    public int hashCode() {
        return e9o.q(this.C, e9o.q(this.t, e9o.q(this.A, e9o.q(this.z, e9o.q(this.y, e9o.q(this.l, e9o.q(this.k, e9o.r(this.F, e9o.r(this.E, e9o.r(this.v, e9o.r(this.u, e9o.p(this.s, e9o.p(this.r, e9o.r(this.q, e9o.q(this.w, e9o.p(this.x, e9o.q(this.o, e9o.p(this.p, e9o.q(this.m, e9o.p(this.n, e9o.m(this.j)))))))))))))))))))));
    }

    @NonNull
    @CheckResult
    public T i(@NonNull DownsampleStrategy downsampleStrategy) {
        return (T) l0(DownsampleStrategy.h, pse.d(downsampleStrategy));
    }

    @NonNull
    public final T i0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull gtn<Bitmap> gtnVar, boolean z) {
        T t = z ? (T) r0(downsampleStrategy, gtnVar) : (T) a0(downsampleStrategy, gtnVar);
        t.G = true;
        return t;
    }

    @NonNull
    @CheckResult
    public T j(@DrawableRes int i) {
        if (this.D) {
            return (T) clone().j(i);
        }
        this.n = i;
        int i2 = this.i | 32;
        this.m = null;
        this.i = i2 & (-17);
        return (T) k0();
    }

    public final T j0() {
        return this;
    }

    @NonNull
    @CheckResult
    public T k() {
        return (T) h0(DownsampleStrategy.c, new yt7());
    }

    @NonNull
    public final T k0() {
        if (this.B) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) j0();
    }

    @NonNull
    @CheckResult
    public T l(@NonNull DecodeFormat decodeFormat) {
        pse.d(decodeFormat);
        return (T) l0(com.bumptech.glide.load.resource.bitmap.a.f, decodeFormat).l0(td8.a, decodeFormat);
    }

    @NonNull
    @CheckResult
    public <Y> T l0(@NonNull epd<Y> epdVar, @NonNull Y y) {
        if (this.D) {
            return (T) clone().l0(epdVar, y);
        }
        pse.d(epdVar);
        pse.d(y);
        this.y.f(epdVar, y);
        return (T) k0();
    }

    @NonNull
    public final ta6 m() {
        return this.k;
    }

    @NonNull
    @CheckResult
    public T m0(@NonNull nka nkaVar) {
        if (this.D) {
            return (T) clone().m0(nkaVar);
        }
        this.t = (nka) pse.d(nkaVar);
        this.i |= 1024;
        return (T) k0();
    }

    public final int n() {
        return this.n;
    }

    @NonNull
    @CheckResult
    public T n0(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        if (this.D) {
            return (T) clone().n0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.j = f;
        this.i |= 2;
        return (T) k0();
    }

    @Nullable
    public final Drawable o() {
        return this.m;
    }

    @NonNull
    @CheckResult
    public T o0(boolean z) {
        if (this.D) {
            return (T) clone().o0(true);
        }
        this.q = !z;
        this.i |= 256;
        return (T) k0();
    }

    @Nullable
    public final Drawable p() {
        return this.w;
    }

    @NonNull
    @CheckResult
    public T p0(@Nullable Resources.Theme theme) {
        if (this.D) {
            return (T) clone().p0(theme);
        }
        this.C = theme;
        if (theme != null) {
            this.i |= 32768;
            return (T) l0(n0h.b, theme);
        }
        this.i &= -32769;
        return (T) g0(n0h.b);
    }

    public final int q() {
        return this.x;
    }

    @NonNull
    @CheckResult
    public T q0(@IntRange(from = 0) int i) {
        return (T) l0(en9.b, Integer.valueOf(i));
    }

    public final boolean r() {
        return this.F;
    }

    @NonNull
    @CheckResult
    public final T r0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull gtn<Bitmap> gtnVar) {
        if (this.D) {
            return (T) clone().r0(downsampleStrategy, gtnVar);
        }
        i(downsampleStrategy);
        return (T) s0(gtnVar);
    }

    @NonNull
    public final npd s() {
        return this.y;
    }

    @NonNull
    @CheckResult
    public T s0(@NonNull gtn<Bitmap> gtnVar) {
        return (T) t0(gtnVar, true);
    }

    public final int t() {
        return this.r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public T t0(@NonNull gtn<Bitmap> gtnVar, boolean z) {
        if (this.D) {
            return (T) clone().t0(gtnVar, z);
        }
        dl6 dl6Var = new dl6(gtnVar, z);
        u0(Bitmap.class, gtnVar, z);
        u0(Drawable.class, dl6Var, z);
        u0(BitmapDrawable.class, dl6Var.c(), z);
        u0(GifDrawable.class, new od8(gtnVar), z);
        return (T) k0();
    }

    public final int u() {
        return this.s;
    }

    @NonNull
    public <Y> T u0(@NonNull Class<Y> cls, @NonNull gtn<Y> gtnVar, boolean z) {
        if (this.D) {
            return (T) clone().u0(cls, gtnVar, z);
        }
        pse.d(cls);
        pse.d(gtnVar);
        this.z.put(cls, gtnVar);
        int i = this.i;
        this.v = true;
        this.i = 67584 | i;
        this.G = false;
        if (z) {
            this.i = i | 198656;
            this.u = true;
        }
        return (T) k0();
    }

    @Nullable
    public final Drawable v() {
        return this.o;
    }

    @NonNull
    @CheckResult
    public T v0(boolean z) {
        if (this.D) {
            return (T) clone().v0(z);
        }
        this.H = z;
        this.i |= 1048576;
        return (T) k0();
    }

    public final int w() {
        return this.p;
    }

    @NonNull
    public final Priority x() {
        return this.l;
    }

    @NonNull
    public final Class<?> y() {
        return this.A;
    }

    @NonNull
    public final nka z() {
        return this.t;
    }
}
