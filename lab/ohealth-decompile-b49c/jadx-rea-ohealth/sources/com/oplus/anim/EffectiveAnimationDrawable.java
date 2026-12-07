package com.oplus.anim;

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
import com.oplus.aiunit.vision.eac;
import com.oplus.aiunit.vision.et6;
import com.oplus.aiunit.vision.ima;
import com.oplus.aiunit.vision.lsa;
import com.oplus.aiunit.vision.o38;
import com.oplus.aiunit.vision.o6n;
import com.oplus.aiunit.vision.o9b;
import com.oplus.aiunit.vision.ou6;
import com.oplus.aiunit.vision.p2b;
import com.oplus.aiunit.vision.q38;
import com.oplus.aiunit.vision.qbe;
import com.oplus.aiunit.vision.s38;
import com.oplus.aiunit.vision.tpa;
import com.oplus.aiunit.vision.tt6;
import com.oplus.aiunit.vision.tu6;
import com.oplus.aiunit.vision.uu6;
import com.oplus.aiunit.vision.wka;
import com.oplus.aiunit.vision.wz9;
import com.oplus.aiunit.vision.yz9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class EffectiveAnimationDrawable extends Drawable implements Drawable.Callback, Animatable {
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
    public et6 i;
    public final tu6 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public OnVisibleAction n;
    public final ArrayList<b> o;
    public final ValueAnimator.AnimatorUpdateListener p;

    @Nullable
    public yz9 q;

    @Nullable
    public String r;

    @Nullable
    public s38 s;

    @Nullable
    public Map<String, Typeface> t;

    @Nullable
    public String u;
    public boolean v;
    public boolean w;
    public boolean x;

    @Nullable
    public com.oplus.anim.model.layer.b y;
    public int z;

    public enum OnVisibleAction {
        NONE,
        PLAY,
        RESUME
    }

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (EffectiveAnimationDrawable.this.y != null) {
                EffectiveAnimationDrawable.this.y.K(EffectiveAnimationDrawable.this.j.k());
            }
        }
    }

    public interface b {
        void a(et6 et6Var);
    }

    public EffectiveAnimationDrawable() {
        tu6 tu6Var = new tu6();
        this.j = tu6Var;
        this.k = true;
        this.l = false;
        this.m = false;
        this.n = OnVisibleAction.NONE;
        this.o = new ArrayList<>();
        a aVar = new a();
        this.p = aVar;
        this.w = false;
        this.x = true;
        this.z = 255;
        this.D = RenderMode.AUTOMATIC;
        this.E = false;
        this.F = new Matrix();
        this.d0 = false;
        tu6Var.addUpdateListener(aVar);
    }

    @MainThread
    public void A() {
        this.o.clear();
        this.j.j();
        if (isVisible()) {
            return;
        }
        this.n = OnVisibleAction.NONE;
    }

    public void A0(boolean z) {
        if (this.B == z) {
            return;
        }
        this.B = z;
        com.oplus.anim.model.layer.b bVar = this.y;
        if (bVar != null) {
            bVar.I(z);
        }
    }

    public final void B(int i, int i2) {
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

    public void B0(boolean z) {
        this.A = z;
        et6 et6Var = this.i;
        if (et6Var != null) {
            et6Var.v(z);
        }
    }

    public final void C() {
        if (this.H != null) {
            return;
        }
        this.H = new Canvas();
        this.X = new RectF();
        this.Y = new Matrix();
        this.Z = new Matrix();
        this.I = new Rect();
        this.L = new RectF();
        this.M = new tpa();
        this.Q = new Rect();
        this.R = new Rect();
        this.W = new RectF();
    }

    public void C0(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) final float f) {
        if (this.i == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.jt6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var) {
                    this.a.C0(f);
                }
            });
            return;
        }
        ima.a("Drawable#setProgress");
        this.j.C(this.i.h(f));
        ima.b("Drawable#setProgress");
    }

    @Nullable
    public Bitmap D(String str) {
        yz9 yz9VarJ = J();
        if (yz9VarJ != null) {
            return yz9VarJ.a(str);
        }
        return null;
    }

    public void D0(RenderMode renderMode) {
        this.D = renderMode;
        u();
    }

    public boolean E() {
        return this.x;
    }

    public void E0(int i) {
        this.j.setRepeatCount(i);
    }

    public et6 F() {
        return this.i;
    }

    public void F0(int i) {
        this.j.setRepeatMode(i);
    }

    @Nullable
    public final Context G() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public void G0(boolean z) {
        this.m = z;
    }

    public final s38 H() {
        if (getCallback() == null) {
            return null;
        }
        if (this.s == null) {
            s38 s38Var = new s38(getCallback(), null);
            this.s = s38Var;
            String str = this.u;
            if (str != null) {
                s38Var.c(str);
            }
        }
        return this.s;
    }

    public void H0(float f) {
        this.j.G(f);
    }

    public int I() {
        return (int) this.j.l();
    }

    public void I0(Boolean bool) {
        this.k = bool.booleanValue();
    }

    public final yz9 J() {
        yz9 yz9Var = this.q;
        if (yz9Var != null && !yz9Var.b(G())) {
            this.q = null;
        }
        if (this.q == null) {
            this.q = new yz9(getCallback(), this.r, null, this.i.j());
        }
        return this.q;
    }

    public void J0(o6n o6nVar) {
    }

    @Nullable
    public String K() {
        return this.r;
    }

    public void K0(boolean z) {
        this.j.H(z);
    }

    @Nullable
    public ou6 L(String str) {
        et6 et6Var = this.i;
        if (et6Var == null) {
            return null;
        }
        return et6Var.j().get(str);
    }

    public boolean L0() {
        return this.t == null && this.i.c().size() > 0;
    }

    public boolean M() {
        return this.w;
    }

    public float N() {
        return this.j.n();
    }

    public float O() {
        return this.j.o();
    }

    @Nullable
    public qbe P() {
        et6 et6Var = this.i;
        if (et6Var != null) {
            return et6Var.n();
        }
        return null;
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float Q() {
        return this.j.k();
    }

    public RenderMode R() {
        return this.E ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    public int S() {
        return this.j.getRepeatCount();
    }

    @SuppressLint({"WrongConstant"})
    public int T() {
        return this.j.getRepeatMode();
    }

    public float U() {
        return this.j.p();
    }

    @Nullable
    public o6n V() {
        return null;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Typeface W(o38 o38Var) {
        Map<String, Typeface> map = this.t;
        if (map != null) {
            String strA = o38Var.a();
            if (map.containsKey(strA)) {
                return map.get(strA);
            }
            String strB = o38Var.b();
            if (map.containsKey(strB)) {
                return map.get(strB);
            }
            String str = o38Var.a() + "-" + o38Var.c();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        s38 s38VarH = H();
        if (s38VarH != null) {
            return s38VarH.b(o38Var);
        }
        return null;
    }

    public final boolean X() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (((View) callback).getParent() instanceof ViewGroup) {
            return !((ViewGroup) r2).getClipChildren();
        }
        return false;
    }

    public boolean Y() {
        tu6 tu6Var = this.j;
        if (tu6Var == null) {
            return false;
        }
        return tu6Var.isRunning();
    }

    public boolean Z() {
        if (isVisible()) {
            return this.j.isRunning();
        }
        OnVisibleAction onVisibleAction = this.n;
        return onVisibleAction == OnVisibleAction.PLAY || onVisibleAction == OnVisibleAction.RESUME;
    }

    public boolean a0() {
        return this.C;
    }

    public void b0() {
        this.o.clear();
        this.j.t();
        if (isVisible()) {
            return;
        }
        this.n = OnVisibleAction.NONE;
    }

    @MainThread
    public void c0() {
        if (this.y == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.mt6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var) {
                    this.a.c0();
                }
            });
            return;
        }
        u();
        if (q() || S() == 0) {
            if (isVisible()) {
                this.j.u();
                this.n = OnVisibleAction.NONE;
            } else {
                this.n = OnVisibleAction.PLAY;
            }
        }
        if (q()) {
            return;
        }
        n0((int) (U() < 0.0f ? O() : N()));
        this.j.j();
        if (isVisible()) {
            return;
        }
        this.n = OnVisibleAction.NONE;
    }

    public final void d0(Canvas canvas, com.oplus.anim.model.layer.b bVar) {
        if (this.i == null || bVar == null) {
            return;
        }
        C();
        canvas.getMatrix(this.Y);
        canvas.getClipBounds(this.I);
        v(this.I, this.L);
        this.Y.mapRect(this.L);
        w(this.L, this.I);
        if (this.x) {
            this.X.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            bVar.a(this.X, null, false);
        }
        this.Y.mapRect(this.X);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        g0(this.X, fWidth, fHeight);
        if (!X()) {
            RectF rectF = this.X;
            Rect rect = this.I;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.X.width());
        int iCeil2 = (int) Math.ceil(this.X.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        B(iCeil, iCeil2);
        if (this.d0) {
            this.F.set(this.Y);
            this.F.preScale(fWidth, fHeight);
            Matrix matrix = this.F;
            RectF rectF2 = this.X;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.G.eraseColor(0);
            bVar.c(this.H, this.F, this.z);
            this.Y.invert(this.Z);
            this.Z.mapRect(this.W, this.X);
            w(this.W, this.R);
        }
        this.Q.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.G, this.Q, this.R, this.M);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        ima.a("Drawable#draw");
        if (this.m) {
            try {
                if (this.E) {
                    d0(canvas, this.y);
                } else {
                    x(canvas);
                }
            } catch (Throwable th) {
                p2b.b("Lottie crashed in draw!", th);
            }
        } else if (this.E) {
            d0(canvas, this.y);
        } else {
            x(canvas);
        }
        this.d0 = false;
        ima.b("Drawable#draw");
    }

    public List<wka> e0(wka wkaVar) {
        if (this.y == null) {
            p2b.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.y.h(wkaVar, 0, arrayList, new wka(new String[0]));
        return arrayList;
    }

    @MainThread
    public void f0() {
        if (this.y == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.ot6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var) {
                    this.a.f0();
                }
            });
            return;
        }
        u();
        if (q() || S() == 0) {
            if (isVisible()) {
                this.j.y();
                this.n = OnVisibleAction.NONE;
            } else {
                this.n = OnVisibleAction.RESUME;
            }
        }
        if (q()) {
            return;
        }
        n0((int) (U() < 0.0f ? O() : N()));
        this.j.j();
        if (isVisible()) {
            return;
        }
        this.n = OnVisibleAction.NONE;
    }

    public final void g0(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        et6 et6Var = this.i;
        if (et6Var == null) {
            return -1;
        }
        return et6Var.b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        et6 et6Var = this.i;
        if (et6Var == null) {
            return -1;
        }
        return et6Var.b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h0(boolean z) {
        this.C = z;
    }

    public void i0(boolean z) {
        if (z != this.x) {
            this.x = z;
            com.oplus.anim.model.layer.b bVar = this.y;
            if (bVar != null) {
                bVar.N(z);
            }
            invalidateSelf();
        }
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
        if (this.d0) {
            return;
        }
        this.d0 = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return Y();
    }

    public boolean j0(et6 et6Var) {
        if (this.i == et6Var) {
            return false;
        }
        this.d0 = true;
        t();
        this.i = et6Var;
        r();
        this.j.A(et6Var);
        C0(this.j.getAnimatedFraction());
        Iterator it = new ArrayList(this.o).iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar != null) {
                bVar.a(et6Var);
            }
            it.remove();
        }
        this.o.clear();
        et6Var.v(this.A);
        u();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void k0(String str) {
        this.u = str;
        s38 s38VarH = H();
        if (s38VarH != null) {
            s38VarH.c(str);
        }
    }

    public void l0(q38 q38Var) {
        s38 s38Var = this.s;
        if (s38Var != null) {
            s38Var.d(q38Var);
        }
    }

    public void m0(@Nullable Map<String, Typeface> map) {
        if (map == this.t) {
            return;
        }
        this.t = map;
        invalidateSelf();
    }

    public void n0(final int i) {
        if (this.i == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.lt6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var) {
                    this.a.n0(i);
                }
            });
        } else {
            this.j.C(i);
        }
    }

    public void o0(boolean z) {
        this.l = z;
    }

    public <T> void p(final wka wkaVar, final T t, @Nullable final uu6<T> uu6Var) {
        com.oplus.anim.model.layer.b bVar = this.y;
        if (bVar == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.ht6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var) {
                    this.a.p(wkaVar, t, uu6Var);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (wkaVar == wka.c) {
            bVar.g(t, uu6Var);
        } else if (wkaVar.d() != null) {
            wkaVar.d().g(t, uu6Var);
        } else {
            List<wka> listE0 = e0(wkaVar);
            for (int i = 0; i < listE0.size(); i++) {
                listE0.get(i).d().g(t, uu6Var);
            }
            zIsEmpty = true ^ listE0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t == tt6.E) {
                C0(Q());
            }
        }
    }

    public void p0(wz9 wz9Var) {
        yz9 yz9Var = this.q;
        if (yz9Var != null) {
            yz9Var.d(wz9Var);
        }
    }

    public final boolean q() {
        return this.k || this.l;
    }

    public void q0(@Nullable String str) {
        this.r = str;
    }

    public final void r() {
        et6 et6Var = this.i;
        if (et6Var == null) {
            return;
        }
        com.oplus.anim.model.layer.b bVar = new com.oplus.anim.model.layer.b(this, lsa.a(et6Var), et6Var.k(), et6Var);
        this.y = bVar;
        if (this.B) {
            bVar.I(true);
        }
        this.y.N(this.x);
    }

    public void r0(boolean z) {
        this.w = z;
    }

    public void s() {
        this.o.clear();
        this.j.cancel();
        if (isVisible()) {
            return;
        }
        this.n = OnVisibleAction.NONE;
    }

    public void s0(final int i) {
        if (this.i == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.gt6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var) {
                    this.a.s0(i);
                }
            });
        } else {
            this.j.D(i + 0.99f);
        }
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
        this.z = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        p2b.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            OnVisibleAction onVisibleAction = this.n;
            if (onVisibleAction == OnVisibleAction.PLAY) {
                c0();
                return visible;
            }
            if (onVisibleAction == OnVisibleAction.RESUME) {
                f0();
                return visible;
            }
        } else {
            if (this.j.isRunning()) {
                b0();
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
        c0();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        A();
    }

    public void t() {
        if (this.j.isRunning()) {
            this.j.cancel();
            if (!isVisible()) {
                this.n = OnVisibleAction.NONE;
            }
        }
        this.i = null;
        this.y = null;
        this.q = null;
        this.j.i();
        invalidateSelf();
    }

    public void t0(final String str) {
        et6 et6Var = this.i;
        if (et6Var == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.ft6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var2) {
                    this.a.t0(str);
                }
            });
            return;
        }
        o9b o9bVarL = et6Var.l(str);
        if (o9bVarL != null) {
            s0((int) (o9bVarL.b + o9bVarL.c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public final void u() {
        et6 et6Var = this.i;
        if (et6Var == null) {
            return;
        }
        this.E = this.D.useSoftwareRendering(Build.VERSION.SDK_INT, et6Var.q(), et6Var.m());
    }

    public void u0(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) final float f) {
        et6 et6Var = this.i;
        if (et6Var == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.kt6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var2) {
                    this.a.u0(f);
                }
            });
        } else {
            this.j.D(eac.i(et6Var.p(), this.i.f(), f));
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

    public final void v(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void v0(final int i, final int i2) {
        if (this.i == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.it6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var) {
                    this.a.v0(i, i2);
                }
            });
        } else {
            this.j.E(i, i2 + 0.99f);
        }
    }

    public final void w(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public void w0(final String str) {
        et6 et6Var = this.i;
        if (et6Var == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.nt6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var2) {
                    this.a.w0(str);
                }
            });
            return;
        }
        o9b o9bVarL = et6Var.l(str);
        if (o9bVarL != null) {
            int i = (int) o9bVarL.b;
            v0(i, ((int) o9bVarL.c) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public final void x(Canvas canvas) {
        com.oplus.anim.model.layer.b bVar = this.y;
        et6 et6Var = this.i;
        if (bVar == null || et6Var == null) {
            return;
        }
        this.F.reset();
        if (!getBounds().isEmpty()) {
            this.F.preScale(r2.width() / et6Var.b().width(), r2.height() / et6Var.b().height());
            this.F.preTranslate(r2.left, r2.top);
        }
        bVar.c(canvas, this.F, this.z);
    }

    public void x0(final int i) {
        if (this.i == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.pt6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var) {
                    this.a.x0(i);
                }
            });
        } else {
            this.j.F(i);
        }
    }

    public void y(boolean z) {
        if (this.v == z) {
            return;
        }
        this.v = z;
        if (this.i != null) {
            r();
        }
    }

    public void y0(final String str) {
        et6 et6Var = this.i;
        if (et6Var == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.qt6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var2) {
                    this.a.y0(str);
                }
            });
            return;
        }
        o9b o9bVarL = et6Var.l(str);
        if (o9bVarL != null) {
            x0((int) o9bVarL.b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public boolean z() {
        return this.v;
    }

    public void z0(final float f) {
        et6 et6Var = this.i;
        if (et6Var == null) {
            this.o.add(new b() { // from class: com.oplus.aiunit.vision.rt6
                @Override // com.oplus.anim.EffectiveAnimationDrawable.b
                public final void a(et6 et6Var2) {
                    this.a.z0(f);
                }
            });
        } else {
            x0((int) eac.i(et6Var.p(), this.i.f(), f));
        }
    }
}
