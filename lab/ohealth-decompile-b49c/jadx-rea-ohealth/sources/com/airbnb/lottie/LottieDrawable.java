package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;
import androidx.collection.ScatterMapKt;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.b;
import com.oplus.aiunit.vision.fac;
import com.oplus.aiunit.vision.g5b;
import com.oplus.aiunit.vision.j5b;
import com.oplus.aiunit.vision.ksa;
import com.oplus.aiunit.vision.p38;
import com.oplus.aiunit.vision.p5b;
import com.oplus.aiunit.vision.p6n;
import com.oplus.aiunit.vision.p9b;
import com.oplus.aiunit.vision.pbe;
import com.oplus.aiunit.vision.r38;
import com.oplus.aiunit.vision.t2b;
import com.oplus.aiunit.vision.t38;
import com.oplus.aiunit.vision.upa;
import com.oplus.aiunit.vision.v5b;
import com.oplus.aiunit.vision.vma;
import com.oplus.aiunit.vision.x3b;
import com.oplus.aiunit.vision.x5b;
import com.oplus.aiunit.vision.xka;
import com.oplus.aiunit.vision.xz9;
import com.oplus.aiunit.vision.y5b;
import com.oplus.aiunit.vision.zz9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {
    public static final boolean l0 = false;
    public static final List<String> m0 = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
    public static final Executor n0 = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new v5b());
    public boolean A;
    public boolean B;
    public boolean C;
    public RenderMode D;
    public boolean E;
    public final Matrix F;
    public Bitmap G;
    public Canvas H;
    public Rect I;
    public RectF L;
    public Paint M;
    public Rect Q;
    public Rect R;
    public RectF W;
    public RectF X;
    public Matrix Y;
    public Matrix Z;
    public boolean d0;

    @Nullable
    public AsyncUpdates e0;
    public final ValueAnimator.AnimatorUpdateListener f0;
    public final Semaphore g0;
    public Handler h0;
    public x3b i;
    public Runnable i0;
    public final x5b j;
    public final Runnable j0;
    public boolean k;
    public float k0;
    public boolean l;
    public boolean m;
    public OnVisibleAction n;
    public final ArrayList<a> o;

    @Nullable
    public zz9 p;

    @Nullable
    public String q;

    @Nullable
    public t38 r;

    @Nullable
    public Map<String, Typeface> s;

    @Nullable
    public String t;
    public final g5b u;
    public boolean v;
    public boolean w;

    @Nullable
    public b x;
    public int y;
    public boolean z;

    public enum OnVisibleAction {
        NONE,
        PLAY,
        RESUME
    }

    public interface a {
        void a(x3b x3bVar);
    }

    public LottieDrawable() {
        x5b x5bVar = new x5b();
        this.j = x5bVar;
        this.k = true;
        this.l = false;
        this.m = false;
        this.n = OnVisibleAction.NONE;
        this.o = new ArrayList<>();
        this.u = new g5b();
        this.v = false;
        this.w = true;
        this.y = 255;
        this.C = false;
        this.D = RenderMode.AUTOMATIC;
        this.E = false;
        this.F = new Matrix();
        this.d0 = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.x4b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LottieDrawable.h(this.i, valueAnimator);
            }
        };
        this.f0 = animatorUpdateListener;
        this.g0 = new Semaphore(1);
        this.j0 = new Runnable() { // from class: com.oplus.aiunit.vision.y4b
            @Override // java.lang.Runnable
            public final void run() {
                LottieDrawable.l(this.i);
            }
        };
        this.k0 = -3.4028235E38f;
        x5bVar.addUpdateListener(animatorUpdateListener);
    }

    public static /* synthetic */ void h(LottieDrawable lottieDrawable, ValueAnimator valueAnimator) {
        if (lottieDrawable.I()) {
            lottieDrawable.invalidateSelf();
            return;
        }
        b bVar = lottieDrawable.x;
        if (bVar != null) {
            bVar.L(lottieDrawable.j.k());
        }
    }

    public static /* synthetic */ void l(final LottieDrawable lottieDrawable) {
        b bVar = lottieDrawable.x;
        if (bVar == null) {
            return;
        }
        try {
            lottieDrawable.g0.acquire();
            bVar.L(lottieDrawable.j.k());
            if (l0 && lottieDrawable.d0) {
                if (lottieDrawable.h0 == null) {
                    lottieDrawable.h0 = new Handler(Looper.getMainLooper());
                    lottieDrawable.i0 = new Runnable() { // from class: com.oplus.aiunit.vision.s4b
                        @Override // java.lang.Runnable
                        public final void run() {
                            LottieDrawable.o(this.i);
                        }
                    };
                }
                lottieDrawable.h0.post(lottieDrawable.i0);
            }
            lottieDrawable.g0.release();
        } catch (InterruptedException unused) {
            lottieDrawable.g0.release();
        } catch (Throwable th) {
            lottieDrawable.g0.release();
            throw th;
        }
    }

    public static /* synthetic */ void o(LottieDrawable lottieDrawable) {
        Drawable.Callback callback = lottieDrawable.getCallback();
        if (callback != null) {
            callback.invalidateDrawable(lottieDrawable);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void A(Canvas canvas, Matrix matrix) {
        b bVar = this.x;
        x3b x3bVar = this.i;
        if (bVar == null || x3bVar == null) {
            return;
        }
        boolean zI = I();
        if (zI) {
            try {
                this.g0.acquire();
                if (Y0()) {
                    P0(this.j.k());
                }
            } catch (InterruptedException unused) {
                if (zI) {
                    this.g0.release();
                    if (bVar.O() != this.j.k()) {
                        n0.execute(this.j0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                if (zI) {
                    this.g0.release();
                    if (bVar.O() != this.j.k()) {
                        n0.execute(this.j0);
                    }
                }
                throw th;
            }
        }
        if (this.E) {
            canvas.save();
            canvas.concat(matrix);
            n0(canvas, bVar);
            canvas.restore();
        } else {
            bVar.c(canvas, matrix, this.y);
        }
        this.d0 = false;
        if (zI) {
            this.g0.release();
            if (bVar.O() != this.j.k()) {
                n0.execute(this.j0);
            }
        }
    }

    public void A0(boolean z) {
        this.l = z;
    }

    public final void B(Canvas canvas) {
        b bVar = this.x;
        x3b x3bVar = this.i;
        if (bVar == null || x3bVar == null) {
            return;
        }
        this.F.reset();
        if (!getBounds().isEmpty()) {
            this.F.preScale(r2.width() / x3bVar.b().width(), r2.height() / x3bVar.b().height());
            this.F.preTranslate(r2.left, r2.top);
        }
        bVar.c(canvas, this.F, this.y);
    }

    public void B0(xz9 xz9Var) {
        zz9 zz9Var = this.p;
        if (zz9Var != null) {
            zz9Var.d(xz9Var);
        }
    }

    public void C(LottieFeatureFlag lottieFeatureFlag, boolean z) {
        boolean zA = this.u.a(lottieFeatureFlag, z);
        if (this.i == null || !zA) {
            return;
        }
        u();
    }

    public void C0(@Nullable String str) {
        this.q = str;
    }

    @Deprecated
    public void D(boolean z) {
        boolean zA = this.u.a(LottieFeatureFlag.MergePathsApi19, z);
        if (this.i == null || !zA) {
            return;
        }
        u();
    }

    public void D0(boolean z) {
        this.v = z;
    }

    @MainThread
    public void E() {
        this.o.clear();
        this.j.j();
        if (isVisible()) {
            return;
        }
        this.n = OnVisibleAction.NONE;
    }

    public void E0(final int i) {
        if (this.i == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.n4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar) {
                    this.a.E0(i);
                }
            });
        } else {
            this.j.A(i + 0.99f);
        }
    }

    public final void F(int i, int i2) {
        Bitmap bitmap = this.G;
        if (bitmap == null || bitmap.getWidth() < i || this.G.getHeight() < i2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.G = bitmapCreateBitmap;
            this.H.setBitmap(bitmapCreateBitmap);
            this.d0 = true;
            return;
        }
        if (this.G.getWidth() > i || this.G.getHeight() > i2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.G, 0, 0, i, i2);
            this.G = bitmapCreateBitmap2;
            this.H.setBitmap(bitmapCreateBitmap2);
            this.d0 = true;
        }
    }

    public void F0(final String str) {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.v4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar2) {
                    this.a.F0(str);
                }
            });
            return;
        }
        p9b p9bVarL = x3bVar.l(str);
        if (p9bVarL != null) {
            E0((int) (p9bVarL.b + p9bVarL.c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public final void G() {
        if (this.H != null) {
            return;
        }
        this.H = new Canvas();
        this.X = new RectF();
        this.Y = new Matrix();
        this.Z = new Matrix();
        this.I = new Rect();
        this.L = new RectF();
        this.M = new upa();
        this.Q = new Rect();
        this.R = new Rect();
        this.W = new RectF();
    }

    public void G0(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) final float f) {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.q4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar2) {
                    this.a.G0(f);
                }
            });
        } else {
            this.j.A(fac.i(x3bVar.p(), this.i.f(), f));
        }
    }

    public AsyncUpdates H() {
        AsyncUpdates asyncUpdates = this.e0;
        return asyncUpdates != null ? asyncUpdates : vma.d();
    }

    public void H0(final int i, final int i2) {
        if (this.i == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.r4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar) {
                    this.a.H0(i, i2);
                }
            });
        } else {
            this.j.C(i, i2 + 0.99f);
        }
    }

    public boolean I() {
        return H() == AsyncUpdates.ENABLED;
    }

    public void I0(final String str) {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.m4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar2) {
                    this.a.I0(str);
                }
            });
            return;
        }
        p9b p9bVarL = x3bVar.l(str);
        if (p9bVarL != null) {
            int i = (int) p9bVarL.b;
            H0(i, ((int) p9bVarL.c) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    @Nullable
    public Bitmap J(String str) {
        zz9 zz9VarQ = Q();
        if (zz9VarQ != null) {
            return zz9VarQ.a(str);
        }
        return null;
    }

    public void J0(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) final float f, @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) final float f2) {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.t4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar2) {
                    this.a.J0(f, f2);
                }
            });
        } else {
            H0((int) fac.i(x3bVar.p(), this.i.f(), f), (int) fac.i(this.i.p(), this.i.f(), f2));
        }
    }

    public boolean K() {
        return this.C;
    }

    public void K0(final int i) {
        if (this.i == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.o4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar) {
                    this.a.K0(i);
                }
            });
        } else {
            this.j.D(i);
        }
    }

    public boolean L() {
        return this.w;
    }

    public void L0(final String str) {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.w4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar2) {
                    this.a.L0(str);
                }
            });
            return;
        }
        p9b p9bVarL = x3bVar.l(str);
        if (p9bVarL != null) {
            K0((int) p9bVarL.b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public x3b M() {
        return this.i;
    }

    public void M0(final float f) {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.a5b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar2) {
                    this.a.M0(f);
                }
            });
        } else {
            K0((int) fac.i(x3bVar.p(), this.i.f(), f));
        }
    }

    @Nullable
    public final Context N() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public void N0(boolean z) {
        if (this.A == z) {
            return;
        }
        this.A = z;
        b bVar = this.x;
        if (bVar != null) {
            bVar.J(z);
        }
    }

    public final t38 O() {
        if (getCallback() == null) {
            return null;
        }
        if (this.r == null) {
            t38 t38Var = new t38(getCallback(), null);
            this.r = t38Var;
            String str = this.t;
            if (str != null) {
                t38Var.c(str);
            }
        }
        return this.r;
    }

    public void O0(boolean z) {
        this.z = z;
        x3b x3bVar = this.i;
        if (x3bVar != null) {
            x3bVar.w(z);
        }
    }

    public int P() {
        return (int) this.j.l();
    }

    public void P0(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) final float f) {
        if (this.i == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.b5b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar) {
                    this.a.P0(f);
                }
            });
            return;
        }
        if (vma.g()) {
            vma.b("Drawable#setProgress");
        }
        this.j.z(this.i.h(f));
        if (vma.g()) {
            vma.c("Drawable#setProgress");
        }
    }

    public final zz9 Q() {
        zz9 zz9Var = this.p;
        if (zz9Var != null && !zz9Var.b(N())) {
            this.p = null;
        }
        if (this.p == null) {
            this.p = new zz9(getCallback(), this.q, null, this.i.j());
        }
        return this.p;
    }

    public void Q0(RenderMode renderMode) {
        this.D = renderMode;
        x();
    }

    @Nullable
    public String R() {
        return this.q;
    }

    public void R0(int i) {
        this.j.setRepeatCount(i);
    }

    @Nullable
    public j5b S(String str) {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            return null;
        }
        return x3bVar.j().get(str);
    }

    public void S0(int i) {
        this.j.setRepeatMode(i);
    }

    public boolean T() {
        return this.v;
    }

    public void T0(boolean z) {
        this.m = z;
    }

    public final p9b U() {
        Iterator<String> it = m0.iterator();
        p9b p9bVarL = null;
        while (it.hasNext()) {
            p9bVarL = this.i.l(it.next());
            if (p9bVarL != null) {
                break;
            }
        }
        return p9bVarL;
    }

    public void U0(float f) {
        this.j.E(f);
    }

    public float V() {
        return this.j.n();
    }

    public void V0(Boolean bool) {
        this.k = bool.booleanValue();
    }

    public float W() {
        return this.j.o();
    }

    public void W0(p6n p6nVar) {
    }

    @Nullable
    public pbe X() {
        x3b x3bVar = this.i;
        if (x3bVar != null) {
            return x3bVar.n();
        }
        return null;
    }

    public void X0(boolean z) {
        this.j.F(z);
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float Y() {
        return this.j.k();
    }

    public final boolean Y0() {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            return false;
        }
        float f = this.k0;
        float fK = this.j.k();
        this.k0 = fK;
        return Math.abs(fK - f) * x3bVar.d() >= 50.0f;
    }

    public RenderMode Z() {
        return this.E ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    public boolean Z0() {
        return this.s == null && this.i.c().size() > 0;
    }

    public int a0() {
        return this.j.getRepeatCount();
    }

    @SuppressLint({"WrongConstant"})
    public int b0() {
        return this.j.getRepeatMode();
    }

    public float c0() {
        return this.j.p();
    }

    @Nullable
    public p6n d0() {
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        b bVar = this.x;
        if (bVar == null) {
            return;
        }
        boolean zI = I();
        if (zI) {
            try {
                this.g0.acquire();
            } catch (InterruptedException unused) {
                if (vma.g()) {
                    vma.c("Drawable#draw");
                }
                if (!zI) {
                    return;
                }
                this.g0.release();
                if (bVar.O() == this.j.k()) {
                    return;
                }
            } catch (Throwable th) {
                if (vma.g()) {
                    vma.c("Drawable#draw");
                }
                if (zI) {
                    this.g0.release();
                    if (bVar.O() != this.j.k()) {
                        n0.execute(this.j0);
                    }
                }
                throw th;
            }
        }
        if (vma.g()) {
            vma.b("Drawable#draw");
        }
        if (zI && Y0()) {
            P0(this.j.k());
        }
        if (this.m) {
            try {
                if (this.E) {
                    n0(canvas, bVar);
                } else {
                    B(canvas);
                }
            } catch (Throwable th2) {
                t2b.b("Lottie crashed in draw!", th2);
            }
        } else if (this.E) {
            n0(canvas, bVar);
        } else {
            B(canvas);
        }
        this.d0 = false;
        if (vma.g()) {
            vma.c("Drawable#draw");
        }
        if (zI) {
            this.g0.release();
            if (bVar.O() == this.j.k()) {
                return;
            }
            n0.execute(this.j0);
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Typeface e0(p38 p38Var) {
        Map<String, Typeface> map = this.s;
        if (map != null) {
            String strA = p38Var.a();
            if (map.containsKey(strA)) {
                return map.get(strA);
            }
            String strB = p38Var.b();
            if (map.containsKey(strB)) {
                return map.get(strB);
            }
            String str = p38Var.a() + "-" + p38Var.c();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        t38 t38VarO = O();
        if (t38VarO != null) {
            return t38VarO.b(p38Var);
        }
        return null;
    }

    public final boolean f0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (((View) callback).getParent() instanceof ViewGroup) {
            return !((ViewGroup) r2).getClipChildren();
        }
        return false;
    }

    public boolean g0() {
        x5b x5bVar = this.j;
        if (x5bVar == null) {
            return false;
        }
        return x5bVar.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.y;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            return -1;
        }
        return x3bVar.b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            return -1;
        }
        return x3bVar.b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean h0() {
        if (isVisible()) {
            return this.j.isRunning();
        }
        OnVisibleAction onVisibleAction = this.n;
        return onVisibleAction == OnVisibleAction.PLAY || onVisibleAction == OnVisibleAction.RESUME;
    }

    public boolean i0() {
        return this.B;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.d0) {
            return;
        }
        this.d0 = true;
        if ((!l0 || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return g0();
    }

    public boolean j0(LottieFeatureFlag lottieFeatureFlag) {
        return this.u.b(lottieFeatureFlag);
    }

    public void k0() {
        this.o.clear();
        this.j.r();
        if (isVisible()) {
            return;
        }
        this.n = OnVisibleAction.NONE;
    }

    @MainThread
    public void l0() {
        if (this.x == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.z4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar) {
                    this.a.l0();
                }
            });
            return;
        }
        x();
        if (t() || a0() == 0) {
            if (isVisible()) {
                this.j.s();
                this.n = OnVisibleAction.NONE;
            } else {
                this.n = OnVisibleAction.PLAY;
            }
        }
        if (t()) {
            return;
        }
        p9b p9bVarU = U();
        if (p9bVarU != null) {
            z0((int) p9bVarU.b);
        } else {
            z0((int) (c0() < 0.0f ? W() : V()));
        }
        this.j.j();
        if (isVisible()) {
            return;
        }
        this.n = OnVisibleAction.NONE;
    }

    public void m0() {
        this.j.removeAllListeners();
    }

    public final void n0(Canvas canvas, b bVar) {
        if (this.i == null || bVar == null) {
            return;
        }
        G();
        canvas.getMatrix(this.Y);
        canvas.getClipBounds(this.I);
        y(this.I, this.L);
        this.Y.mapRect(this.L);
        z(this.L, this.I);
        if (this.w) {
            this.X.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            bVar.a(this.X, null, false);
        }
        this.Y.mapRect(this.X);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        q0(this.X, fWidth, fHeight);
        if (!f0()) {
            RectF rectF = this.X;
            Rect rect = this.I;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.X.width());
        int iCeil2 = (int) Math.ceil(this.X.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        F(iCeil, iCeil2);
        if (this.d0) {
            this.F.set(this.Y);
            this.F.preScale(fWidth, fHeight);
            Matrix matrix = this.F;
            RectF rectF2 = this.X;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.G.eraseColor(0);
            bVar.c(this.H, this.F, this.y);
            this.Y.invert(this.Z);
            this.Z.mapRect(this.W, this.X);
            z(this.W, this.R);
        }
        this.Q.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.G, this.Q, this.R, this.M);
    }

    public List<xka> o0(xka xkaVar) {
        if (this.x == null) {
            t2b.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.x.f(xkaVar, 0, arrayList, new xka(new String[0]));
        return arrayList;
    }

    @MainThread
    public void p0() {
        if (this.x == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.u4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar) {
                    this.a.p0();
                }
            });
            return;
        }
        x();
        if (t() || a0() == 0) {
            if (isVisible()) {
                this.j.w();
                this.n = OnVisibleAction.NONE;
            } else {
                this.n = OnVisibleAction.RESUME;
            }
        }
        if (t()) {
            return;
        }
        z0((int) (c0() < 0.0f ? W() : V()));
        this.j.j();
        if (isVisible()) {
            return;
        }
        this.n = OnVisibleAction.NONE;
    }

    public final void q0(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    public void r(Animator.AnimatorListener animatorListener) {
        this.j.addListener(animatorListener);
    }

    public void r0(boolean z) {
        this.B = z;
    }

    public <T> void s(final xka xkaVar, final T t, @Nullable final y5b<T> y5bVar) {
        b bVar = this.x;
        if (bVar == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.p4b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar) {
                    this.a.s(xkaVar, t, y5bVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (xkaVar == xka.c) {
            bVar.h(t, y5bVar);
        } else if (xkaVar.d() != null) {
            xkaVar.d().h(t, y5bVar);
        } else {
            List<xka> listO0 = o0(xkaVar);
            for (int i = 0; i < listO0.size(); i++) {
                listO0.get(i).d().h(t, y5bVar);
            }
            zIsEmpty = true ^ listO0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t == p5b.E) {
                P0(Y());
            }
        }
    }

    public void s0(@Nullable AsyncUpdates asyncUpdates) {
        this.e0 = asyncUpdates;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = ScatterMapKt.Sentinel) int i) {
        this.y = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        t2b.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            OnVisibleAction onVisibleAction = this.n;
            if (onVisibleAction == OnVisibleAction.PLAY) {
                l0();
                return visible;
            }
            if (onVisibleAction == OnVisibleAction.RESUME) {
                p0();
                return visible;
            }
        } else {
            if (this.j.isRunning()) {
                k0();
                this.n = OnVisibleAction.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.n = OnVisibleAction.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        l0();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        E();
    }

    public final boolean t() {
        return this.k || this.l;
    }

    public void t0(boolean z) {
        if (z != this.C) {
            this.C = z;
            invalidateSelf();
        }
    }

    public final void u() {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            return;
        }
        b bVar = new b(this, ksa.b(x3bVar), x3bVar.k(), x3bVar);
        this.x = bVar;
        if (this.A) {
            bVar.J(true);
        }
        this.x.P(this.w);
    }

    public void u0(boolean z) {
        if (z != this.w) {
            this.w = z;
            b bVar = this.x;
            if (bVar != null) {
                bVar.P(z);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public void v() {
        this.o.clear();
        this.j.cancel();
        if (isVisible()) {
            return;
        }
        this.n = OnVisibleAction.NONE;
    }

    public boolean v0(x3b x3bVar) {
        if (this.i == x3bVar) {
            return false;
        }
        this.d0 = true;
        w();
        this.i = x3bVar;
        u();
        this.j.y(x3bVar);
        P0(this.j.getAnimatedFraction());
        Iterator it = new ArrayList(this.o).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.a(x3bVar);
            }
            it.remove();
        }
        this.o.clear();
        x3bVar.w(this.z);
        x();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void w() {
        if (this.j.isRunning()) {
            this.j.cancel();
            if (!isVisible()) {
                this.n = OnVisibleAction.NONE;
            }
        }
        this.i = null;
        this.x = null;
        this.p = null;
        this.k0 = -3.4028235E38f;
        this.j.i();
        invalidateSelf();
    }

    public void w0(String str) {
        this.t = str;
        t38 t38VarO = O();
        if (t38VarO != null) {
            t38VarO.c(str);
        }
    }

    public final void x() {
        x3b x3bVar = this.i;
        if (x3bVar == null) {
            return;
        }
        this.E = this.D.useSoftwareRendering(Build.VERSION.SDK_INT, x3bVar.q(), x3bVar.m());
    }

    public void x0(r38 r38Var) {
        t38 t38Var = this.r;
        if (t38Var != null) {
            t38Var.d(r38Var);
        }
    }

    public final void y(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void y0(@Nullable Map<String, Typeface> map) {
        if (map == this.s) {
            return;
        }
        this.s = map;
        invalidateSelf();
    }

    public final void z(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public void z0(final int i) {
        if (this.i == null) {
            this.o.add(new a() { // from class: com.oplus.aiunit.vision.c5b
                @Override // com.airbnb.lottie.LottieDrawable.a
                public final void a(x3b x3bVar) {
                    this.a.z0(i);
                }
            });
        } else {
            this.j.z(i);
        }
    }
}
