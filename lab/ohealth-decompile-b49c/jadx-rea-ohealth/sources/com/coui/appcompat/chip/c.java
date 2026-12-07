package com.coui.appcompat.chip;

import android.R;
import android.animation.ArgbEvaluator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleRes;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.text.BidiFormatter;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.dh2;
import com.oplus.aiunit.vision.gd2;
import com.oplus.aiunit.vision.og2;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.z5l;
import com.oplus.graphics.OplusPathAdapter;
import com.support.chip.R$dimen;
import com.support.chip.R$styleable;
import com.support.reddot.R$style;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes9.dex */
public class c extends Drawable implements Drawable.Callback, TextDrawableHelper.TextDrawableDelegate, z5l {
    public static final boolean U0;
    public static final int[] V0;
    public int A;
    public float A0;
    public int B;
    public float B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public float G0;
    public float H0;
    public float I0;
    public int J0;
    public int[] O0;
    public TextUtils.TruncateAt P0;
    public int Q;
    public int R;

    @SuppressLint({"RestrictedApi"})
    public TextAppearance R0;

    @SuppressLint({"RestrictedApi"})
    public TextAppearance S0;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;

    @NonNull
    @SuppressLint({"RestrictedApi"})
    public final TextDrawableHelper i;
    public final d n;
    public CharSequence n0;
    public final int o;
    public CharSequence o0;
    public final int p;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f80r0;
    public final vd2 s;
    public final vd2 t;
    public final dh2 u;
    public boolean u0;

    @Nullable
    public Paint v;
    public boolean v0;

    @NonNull
    public Context w;
    public float w0;
    public int x;
    public float x0;
    public int y;
    public float y0;
    public int z;
    public float z0;
    public final Paint.FontMetrics j = new Paint.FontMetrics();
    public final PointF k = new PointF();
    public final RectF l = new RectF();
    public final RectF m = new RectF();
    public final Paint q = new Paint(1);
    public final Path r = new Path();
    public float C = -1.0f;
    public float D = -1.0f;
    public float E = -1.0f;
    public float F = 0.0f;
    public float G = 0.0f;
    public float H = -1.0f;
    public float I = -1.0f;
    public float L = -1.0f;
    public float M = -1.0f;
    public e i0 = null;
    public C0173c j0 = null;
    public Drawable k0 = null;
    public Drawable l0 = new ColorDrawable(-16711936);
    public Drawable m0 = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
    public boolean p0 = false;
    public boolean q0 = false;
    public boolean s0 = false;
    public boolean t0 = true;
    public int K0 = 0;
    public int L0 = 0;
    public int M0 = Integer.MAX_VALUE;
    public int N0 = 255;
    public gd2 Q0 = null;

    @NonNull
    public WeakReference<a> T0 = new WeakReference<>(null);

    public interface a {
        void d(Typeface typeface);

        void f(float f, float f2);

        void g(int i);

        void onChipDrawableSizeChange();
    }

    public static abstract class b {
        public static final ArgbEvaluator e = new ArgbEvaluator();
        public final String a;
        public final FloatPropertyCompat<b> b;
        public com.coui.appcompat.animation.dynamicanimation.b c;
        public float d = 0.0f;

        public class a extends FloatPropertyCompat<b> {
            public a(String str) {
                super(str);
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public float getValue(b bVar) {
                return bVar.c();
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void setValue(b bVar, float f) {
                bVar.d(f);
            }
        }

        public b(String str) {
            this.a = str;
            this.b = new a(str);
        }

        @NonNull
        public com.coui.appcompat.animation.dynamicanimation.b a() {
            return this.c;
        }

        public float b() {
            return this.d / 10000.0f;
        }

        public float c() {
            return this.d;
        }

        public void d(float f) {
            this.d = f;
        }
    }

    /* renamed from: com.coui.appcompat.chip.c$c, reason: collision with other inner class name */
    public final class C0173c extends b {
        public C0173c() {
            super("CloseIconAnimation");
            com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar.i(0.0f);
            cVar.l(0.3f);
            com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, this.b);
            this.c = bVar;
            bVar.E(cVar);
            this.c.a(new COUIDynamicAnimation.q() { // from class: com.oplus.aiunit.vision.cb2
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
                public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                    com.coui.appcompat.chip.c.this.R0(0.0f, 0.0f);
                }
            });
        }

        @Override // com.coui.appcompat.chip.c.b
        public void d(float f) {
            super.d(f);
            c cVar = c.this;
            cVar.E = ((cVar.D - c.this.C) * b()) + c.this.C;
            if (!c.this.L0() && c.this.H != c.this.I) {
                c.this.R0(((int) (r0.H - c.this.I)) * (1.0f - b()), 0.0f);
            } else if (c.this.L0() && c.this.L != c.this.M) {
                c.this.R0(((int) (r0.L - c.this.M)) * (1.0f - b()), 0.0f);
            }
            if (f == 0.0f) {
                c.this.S0();
            }
            c.this.invalidateSelf();
        }

        public float f() {
            return (b() * 0.7f) + 0.3f;
        }
    }

    public final class d {
        public final int a;
        public OplusPathAdapter b;

        public d() {
            this.b = null;
            int iA = d6h.a();
            this.a = iA;
            if (iA == 1) {
                this.b = new OplusPathAdapter(c.this.r, iA);
            }
        }

        public OplusPathAdapter a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }

        public void c(float f) {
            og2.a(c.this.r, c.this.l, f);
        }
    }

    public final class e extends b {
        public e() {
            super("TintAnimation");
            com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar.i(0.0f);
            cVar.l(0.3f);
            com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, this.b);
            this.c = bVar;
            bVar.E(cVar);
        }

        @Override // com.coui.appcompat.chip.c.b
        public void d(float f) {
            super.d(f);
            c cVar = c.this;
            ArgbEvaluator argbEvaluator = b.e;
            cVar.B = ((Integer) argbEvaluator.evaluate(b(), Integer.valueOf(c.this.x), Integer.valueOf(c.this.y))).intValue();
            c.this.h0 = ((Integer) argbEvaluator.evaluate(b(), Integer.valueOf(c.this.d0), Integer.valueOf(c.this.e0))).intValue();
            c.this.Y = ((Integer) argbEvaluator.evaluate(b(), Integer.valueOf(c.this.Q), Integer.valueOf(c.this.R))).intValue();
            c cVar2 = c.this;
            cVar2.P0(cVar2.Y);
            c.this.invalidateSelf();
        }
    }

    static {
        U0 = sd2.b || sd2.e("COUIChipDrawable", 3);
        V0 = new int[]{R.attr.state_enabled};
    }

    @SuppressLint({"RestrictedApi"})
    public c(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        this.v = null;
        this.w = context;
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.i = textDrawableHelper;
        textDrawableHelper.getTextPaint().density = context.getResources().getDisplayMetrics().density;
        this.n0 = "";
        Paint paint = U0 ? new Paint(1) : null;
        this.v = paint;
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        int[] iArr = V0;
        q1(iArr);
        setState(iArr);
        this.n = new d();
        x1(true);
        vd2 vd2Var = new vd2(context, 0);
        this.s = vd2Var;
        dh2 dh2Var = new dh2(context);
        this.u = dh2Var;
        vd2Var.G(this);
        dh2Var.u(this);
        vd2 vd2Var2 = new vd2(context, 1);
        this.t = vd2Var2;
        vd2Var2.G(this);
        this.o = context.getResources().getDimensionPixelOffset(R$dimen.coui_chip_red_dot_offset_horizontal);
        this.p = context.getResources().getDimensionPixelOffset(R$dimen.coui_chip_red_dot_offset_vertical);
        N0(attributeSet, i, i2);
    }

    @NonNull
    public static c I(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        return new c(context, attributeSet, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0(float f, float f2) {
        this.F = f;
        this.G = f2;
        a aVar = this.T0.get();
        if (aVar != null) {
            aVar.f(f, f2);
        }
    }

    public final void A(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (O1()) {
            float fK0 = this.G0 + k0() + this.F0;
            if (L0()) {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + fK0;
            } else {
                float f = rect.right;
                rectF.right = f;
                rectF.left = f - fK0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public float A0() {
        return this.D0;
    }

    @SuppressLint({"RestrictedApi"})
    public void A1(@Nullable TextAppearance textAppearance) {
        if (!I0() || !this.q0) {
            this.i.setTextAppearance(textAppearance, this.w);
        }
        this.S0 = textAppearance;
    }

    public float B() {
        return this.F0 + this.y0 + this.G0;
    }

    @SuppressLint({"RestrictedApi"})
    public final float B0() {
        Object obj = (a) this.T0.get();
        if (M1() || !(obj instanceof TextView)) {
            return Math.min(this.i.getTextWidth(w0().toString()), this.Z);
        }
        TextView textView = (TextView) obj;
        if (TextUtils.isEmpty(textView.getText())) {
            return 0.0f;
        }
        return BoringLayout.isBoring(textView.getText(), textView.getPaint()) != null ? Math.min(r1.width, this.Z) : Math.min(O0(textView), this.Z);
    }

    public void B1(float f) {
        if (this.E0 != f) {
            this.E0 = f;
            invalidateSelf();
            S0();
        }
    }

    public final void C(@NonNull Rect rect, @NonNull RectF rectF) {
        if (M0()) {
            rectF.setEmpty();
            int iO = this.Q0.o(1, 0);
            int iN = this.Q0.n(1);
            if (!TextUtils.isEmpty(this.n0)) {
                D(rect, rectF);
            } else if (!N1()) {
                return;
            } else {
                x(rect, rectF);
            }
            if (L0()) {
                float f = rectF.left - this.o;
                rectF.right = f;
                rectF.left = f - iO;
            } else {
                float f2 = rectF.right + this.o;
                rectF.left = f2;
                rectF.right = f2 + iO;
            }
            float f3 = this.p;
            rectF.top = f3;
            rectF.bottom = f3 + iN;
        }
    }

    @ColorInt
    public int C0() {
        return this.x;
    }

    public void C1(@Px int i) {
        if (this.Z != i) {
            this.Z = i;
            invalidateSelf();
            S0();
        }
    }

    @SuppressLint({"RestrictedApi"})
    public final void D(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (this.n0 != null) {
            float fMeasureText = this.i.getTextPaint().measureText(w0().toString());
            float fY = (N1() ? y() : this.z0) + this.D0;
            float fB = ((O1() || H()) ? B() : this.A0) + this.E0;
            if (!TextUtils.isEmpty(w0().toString()) && (rect.width() - fB) - fY > fMeasureText) {
                float fWidth = (((rect.width() - fB) - fY) - fMeasureText) / 2.0f;
                fY += fWidth;
                fB += fWidth;
            }
            if (L0()) {
                rectF.left = rect.left + fB;
                rectF.right = rect.right - fY;
            } else {
                rectF.left = rect.left + fY;
                rectF.right = rect.right - fB;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    @ColorInt
    public int D0() {
        return this.d0;
    }

    @SuppressLint({"RestrictedApi"})
    public void D1(@Dimension float f) {
        TextAppearance textAppearance = this.S0;
        if (textAppearance != null) {
            textAppearance.setTextSize(f);
        }
        TextAppearance textAppearance2 = this.R0;
        if (textAppearance2 != null) {
            textAppearance2.setTextSize(f);
        }
        this.i.getTextPaint().setTextSize(f);
        this.i.setTextWidthDirty(true);
        onTextSizeChange();
    }

    @SuppressLint({"RestrictedApi"})
    public final float E() {
        this.i.getTextPaint().getFontMetrics(this.j);
        Paint.FontMetrics fontMetrics = this.j;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    @ColorInt
    public int E0() {
        return this.z;
    }

    public void E1(float f) {
        if (this.D0 != f) {
            this.D0 = f;
            invalidateSelf();
            S0();
        }
    }

    @NonNull
    public Paint.Align F(@NonNull Rect rect, @NonNull PointF pointF) {
        Paint.Align align = Paint.Align.LEFT;
        pointF.set(0.0f, 0.0f);
        if (this.n0 != null) {
            if (L0()) {
                pointF.x = rect.right - this.l.right;
                align = Paint.Align.RIGHT;
            } else {
                pointF.x = rect.left + this.l.left;
            }
            pointF.y = rect.centerY() - E();
        }
        return align;
    }

    @ColorInt
    public int F0() {
        return this.f0;
    }

    public void F1(boolean z) {
        if (z) {
            this.s.a();
        } else {
            this.s.f();
        }
    }

    public final void G(@NonNull Canvas canvas, float f) {
        canvas.save();
        this.r.reset();
        OplusPathAdapter oplusPathAdapterA = this.n.a();
        RectF rectF = this.l;
        oplusPathAdapterA.addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, f, f, Path.Direction.CCW);
        canvas.clipPath(this.r);
        canvas.drawColor(this.q.getColor());
        canvas.restore();
    }

    @ColorInt
    public int G0() {
        return this.W;
    }

    public void G1(@ColorInt int i) {
        if (this.x != i) {
            this.x = i;
            if (this.q0) {
                return;
            }
            e eVar = this.i0;
            if (eVar == null || !eVar.a().i()) {
                this.B = this.x;
                invalidateSelf();
            }
        }
    }

    public boolean H() {
        C0173c c0173c = this.j0;
        return c0173c != null && c0173c.b() > 0.0f;
    }

    @ColorInt
    public int H0() {
        return this.Q;
    }

    public void H1(@ColorInt int i) {
        if (this.d0 != i) {
            this.d0 = i;
            if (this.q0) {
                return;
            }
            e eVar = this.i0;
            if (eVar == null || !eVar.a().i()) {
                this.h0 = this.d0;
                invalidateSelf();
            }
        }
    }

    public boolean I0() {
        return this.p0;
    }

    public void I1(@ColorInt int i) {
        if (this.z != i) {
            this.z = i;
            if (this.q0) {
                return;
            }
            e eVar = this.i0;
            if (eVar == null || !eVar.a().i()) {
                this.B = this.z;
                invalidateSelf();
            }
        }
    }

    public final void J(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.E == -1.0f) {
            this.E = O1() ? this.D : this.C;
        }
        Drawable drawable = this.k0;
        if (drawable != null) {
            drawable.setBounds(rect);
            this.k0.draw(canvas);
            return;
        }
        this.q.setColor(this.B);
        if (this.m0 == null) {
            this.l.set(rect);
        } else if (L0()) {
            RectF rectF = this.l;
            int i = rect.right;
            rectF.set(i - this.E, rect.top, i, rect.bottom);
        } else {
            RectF rectF2 = this.l;
            int i2 = rect.left;
            rectF2.set(i2, rect.top, i2 + this.E, rect.bottom);
        }
        float fMin = this.w0;
        if (fMin < 0.0f) {
            fMin = Math.min(this.l.width(), this.l.height()) / 2.0f;
        }
        int iB = this.n.b();
        if (iB == 0) {
            P(canvas, fMin);
        } else if (iB != 1) {
            O(canvas, fMin);
        } else {
            G(canvas, fMin);
        }
    }

    public boolean J0() {
        return true;
    }

    public void J1(@ColorInt int i) {
        if (this.f0 != i) {
            this.f0 = i;
            if (this.q0) {
                return;
            }
            e eVar = this.i0;
            if (eVar == null || !eVar.a().i()) {
                this.h0 = this.f0;
                invalidateSelf();
            }
        }
    }

    public final void K(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (N1()) {
            x(rect, this.l);
            RectF rectF = this.l;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.l0.setBounds(0, 0, (int) this.l.width(), (int) this.l.height());
            if (this.s0) {
                this.l0.setTint(this.h0);
            }
            this.l0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    public boolean K0() {
        return this.u0;
    }

    public void K1(@ColorInt int i) {
        if (this.W != i) {
            this.W = i;
            if (this.q0) {
                return;
            }
            e eVar = this.i0;
            if (eVar == null || !eVar.a().i()) {
                this.Y = this.W;
                invalidateSelf();
            }
        }
    }

    public final void L(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (O1() || H()) {
            C0173c c0173c = this.j0;
            float fB = c0173c != null ? c0173c.b() : 1.0f;
            C0173c c0173c2 = this.j0;
            float f = c0173c2 != null ? c0173c2.f() : 1.0f;
            z(rect, this.l);
            RectF rectF = this.l;
            float f2 = rectF.left;
            float f3 = rectF.top;
            float fCenterX = ((L0() ? this.D - (this.E / 2.0f) : this.E / 2.0f) + (rectF.centerX() - (this.D / 2.0f))) - f2;
            float fHeight = (int) ((this.l.height() * (1.0f - f)) / 2.0f);
            canvas.translate(f2, f3);
            this.m0.setAlpha((int) (fB * 255.0f));
            this.m0.setBounds((int) (fCenterX - ((this.l.width() * f) / 2.0f)), (int) fHeight, (int) (((this.l.width() * f) / 2.0f) + fCenterX), (int) (fHeight + (this.l.height() * f)));
            RectF rectF2 = this.m;
            float f4 = fCenterX - ((this.I0 * f) / 2.0f);
            float fHeight2 = this.l.height() / 2.0f;
            float f5 = this.I0;
            rectF2.set(f4, fHeight2 - ((f5 * f) / 2.0f), fCenterX + ((f5 * f) / 2.0f), (this.l.height() / 2.0f) + ((this.I0 * f) / 2.0f));
            vd2 vd2Var = this.t;
            RectF rectF3 = this.m;
            vd2Var.D(rectF3, rectF3.width() / 2.0f, this.m.height() / 2.0f);
            this.t.draw(canvas);
            this.m0.draw(canvas);
            canvas.translate(-f2, -f3);
        }
    }

    public final boolean L0() {
        return DrawableCompat.getLayoutDirection(this) == 1;
    }

    public void L1(@ColorInt int i) {
        if (this.Q != i) {
            this.Q = i;
            if (this.q0) {
                return;
            }
            e eVar = this.i0;
            if (eVar == null || !eVar.a().i()) {
                this.Y = this.Q;
                invalidateSelf();
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    public final void M(@NonNull Canvas canvas, @NonNull Rect rect) {
        Paint paint = this.v;
        if (paint != null) {
            paint.setColor(ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, 127));
            canvas.drawRect(rect, this.v);
            if (N1()) {
                x(rect, this.l);
                canvas.drawRect(this.l, this.v);
            }
            if (O1() || H()) {
                z(rect, this.l);
                canvas.drawRect(this.l, this.v);
            }
            this.v.setColor(ColorUtils.setAlphaComponent(SupportMenu.CATEGORY_MASK, 127));
            A(rect, this.l);
            canvas.drawRect(this.l, this.v);
            if (this.n0 != null) {
                F(rect, this.k);
                float f = rect.left;
                float f2 = this.j.top;
                float f3 = this.k.y;
                canvas.drawLine(f, f2 + f3, rect.right, f2 + f3, this.v);
                float f4 = rect.left;
                float f5 = this.j.ascent;
                float f6 = this.k.y;
                canvas.drawLine(f4, f5 + f6, rect.right, f5 + f6, this.v);
                float f7 = rect.left;
                float f8 = this.j.descent;
                float f9 = this.k.y;
                canvas.drawLine(f7, f8 + f9, rect.right, f8 + f9, this.v);
                float f10 = rect.left;
                float f11 = this.j.bottom;
                float f12 = this.k.y;
                canvas.drawLine(f10, f11 + f12, rect.right, f11 + f12, this.v);
                float f13 = rect.left;
                float f14 = this.j.leading;
                float f15 = this.k.y;
                canvas.drawLine(f13, f14 + f15, rect.right, f14 + f15, this.v);
                this.v.setColor(ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, 127));
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.v);
            }
        }
    }

    public boolean M0() {
        return this.v0;
    }

    public boolean M1() {
        return this.f80r0;
    }

    public final void N(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (!this.v0 || this.Q0 == null) {
            return;
        }
        C(rect, this.l);
        this.Q0.g(canvas, 1, 1, this.l);
    }

    @SuppressLint({"RestrictedApi", "VisibleForTests"})
    public final void N0(@Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        if (attributeSet != null) {
            this.J0 = attributeSet.getStyleAttribute();
        }
        if (this.J0 == 0) {
            this.J0 = i;
        }
        TypedArray typedArrayObtainStyledAttributes = this.w.obtainStyledAttributes(attributeSet, R$styleable.COUIChip, i, i2);
        U0(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIChip_android_checkable, false));
        this.q0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIChip_android_checked, false);
        this.x = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedBackgroundColor, 0);
        this.y = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_checkedBackgroundColor, 0);
        this.z = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedDisabledBackgroundColor, 0);
        this.A = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_checkedDisabledBackgroundColor, 0);
        this.s0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIChip_chipIconApplyTint, true);
        this.d0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedChipIconTint, 0);
        this.e0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_checkedChipIconTint, 0);
        this.f0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedDisabledChipIconTint, 0);
        this.g0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_checkedDisabledChipIconTint, 0);
        this.Q = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedTextColor, 0);
        this.R = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_checkedTextColor, 0);
        this.W = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_uncheckedDisabledTextColor, 0);
        this.X = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIChip_checkedDisabledTextColor, 0);
        this.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChip_chipTextMaxWidth, Integer.MAX_VALUE);
        this.H0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_android_minHeight, 0.0f);
        this.L0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChip_android_minWidth, 0);
        this.M0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChip_android_maxWidth, Integer.MAX_VALUE);
        this.z0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_chipStartPadding, 0.0f);
        this.A0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_chipEndPadding, 0.0f);
        this.w0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_chipCornerRadius, -1.0f);
        this.l0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIChip_chipIcon);
        this.t0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIChip_chipIconVisible, false);
        this.x0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_chipIconSize, -1.0f);
        this.B0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_chipIconStartPadding, 0.0f);
        this.C0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_chipIconEndPadding, 0.0f);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.COUIChip_android_text);
        this.n0 = text;
        if (text == null) {
            this.n0 = "";
        }
        this.D0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_textStartPadding, 0.0f);
        this.E0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_textEndPadding, 0.0f);
        A1(MaterialResources.getTextAppearance(this.w, typedArrayObtainStyledAttributes, R$styleable.COUIChip_android_textAppearance));
        a1(MaterialResources.getTextAppearance(this.w, typedArrayObtainStyledAttributes, R$styleable.COUIChip_checkedTextAppearance));
        int i3 = R$styleable.COUIChip_android_textSize;
        TextAppearance textAppearance = this.S0;
        D1(typedArrayObtainStyledAttributes.getDimension(i3, textAppearance != null ? textAppearance.getTextSize() : 0.0f));
        int i4 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIChip_android_ellipsize, 0);
        if (i4 == 1) {
            v1(TextUtils.TruncateAt.START);
        } else if (i4 == 2) {
            v1(TextUtils.TruncateAt.MIDDLE);
        } else if (i4 == 3) {
            v1(TextUtils.TruncateAt.END);
        }
        this.m0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIChip_closeIcon);
        this.u0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIChip_closeIconVisible, false);
        this.y0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_closeIconSize, 0.0f);
        this.F0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_closeIconStartPadding, 0.0f);
        this.G0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIChip_closeIconEndPadding, 0.0f);
        this.I0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChip_closeIconTouchBoundsSize, 0);
        onTextSizeChange();
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean N1() {
        return this.t0 && this.l0 != null;
    }

    public final void O(@NonNull Canvas canvas, float f) {
        canvas.drawRoundRect(this.l, f, f, this.q);
    }

    @RequiresApi(api = 23)
    public final float O0(TextView textView) {
        float f = 0.0f;
        if (textView.getText() != null && !TextUtils.isEmpty(textView.getText().toString())) {
            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(textView.getText(), 0, textView.getText().length(), textView.getPaint(), Integer.MAX_VALUE).build();
            for (int i = 0; i < staticLayoutBuild.getLineCount(); i++) {
                float lineWidth = staticLayoutBuild.getLineWidth(i);
                if (lineWidth > f) {
                    f = lineWidth;
                }
            }
        }
        return f;
    }

    public final boolean O1() {
        return this.u0 && this.m0 != null;
    }

    public final void P(@NonNull Canvas canvas, float f) {
        canvas.save();
        this.r.reset();
        this.n.c(f);
        canvas.drawPath(this.r, this.q);
        canvas.restore();
    }

    @SuppressLint({"RestrictedApi"})
    public void P0(int i) {
        a aVar = this.T0.get();
        if (aVar != null) {
            aVar.g(i);
        }
        if (this.f80r0) {
            TextAppearance textAppearance = this.S0;
            if (textAppearance != null) {
                textAppearance.setTextColor(ColorStateList.valueOf(i));
            }
            TextAppearance textAppearance2 = this.R0;
            if (textAppearance2 != null) {
                textAppearance2.setTextColor(ColorStateList.valueOf(i));
            }
        }
        invalidateSelf();
    }

    public final void P1(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public final void Q(@NonNull Canvas canvas, @NonNull Rect rect) {
        float fMin = this.w0;
        if (fMin < 0.0f) {
            fMin = Math.min(rect.width(), rect.height()) / 2.0f;
        }
        if (this.k0 != null || this.m0 == null) {
            this.l.set(rect);
        } else if (L0()) {
            RectF rectF = this.l;
            int i = rect.right;
            rectF.set(i - this.E, rect.top, i, rect.bottom);
        } else {
            RectF rectF2 = this.l;
            int i2 = rect.left;
            rectF2.set(i2, rect.top, i2 + this.E, rect.bottom);
        }
        this.s.D(this.l, fMin, fMin);
        this.u.w(this.l, fMin, fMin);
        this.s.draw(canvas);
        this.u.draw(canvas);
    }

    @SuppressLint({"RestrictedApi", "VisibleForTests"})
    public void Q0() {
        a aVar = this.T0.get();
        if (aVar == null || this.i.getTextAppearance() == null) {
            return;
        }
        aVar.d(this.i.getTextAppearance().getFont(this.w));
    }

    @SuppressLint({"RestrictedApi"})
    public final void Q1(int i) {
        float fB0 = B0();
        float fY = (((this.C - (N1() ? y() : this.z0)) - this.D0) - this.E0) - this.A0;
        float fY2 = (((this.D - (N1() ? y() : this.z0)) - this.D0) - this.E0) - (this.m0 != null ? (this.F0 + this.y0) + this.G0 : this.A0);
        this.H = (N1() ? y() : this.z0) + this.D0 + (Math.max(fY - fB0, 0.0f) / 2.0f);
        this.I = (N1() ? y() : this.z0) + this.D0 + (Math.max(fY2 - fB0, 0.0f) / 2.0f);
        float f = i - fB0;
        this.L = Math.max(this.A0, f - this.H);
        this.M = Math.max(this.A0, f - this.I);
    }

    @SuppressLint({"RestrictedApi"})
    public final void R(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.n0 != null) {
            D(rect, this.l);
            Paint.Align alignF = F(rect, this.k);
            if (this.i.getTextAppearance() != null) {
                this.i.getTextPaint().drawableState = getState();
                this.i.updateTextPaintDrawState(this.w);
            }
            this.i.getTextPaint().setTextAlign(alignF);
            int iSave = 0;
            boolean z = Math.round(B0()) > Math.round(this.l.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.l);
            }
            CharSequence charSequenceEllipsize = this.n0;
            if (z && this.P0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.i.getTextPaint(), this.l.width(), this.P0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            canvas.translate(this.F, this.G);
            int length = charSequence.length();
            PointF pointF = this.k;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.i.getTextPaint());
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    public final void R1() {
        S1();
        T1();
        int iMin = Math.min(Math.max(Math.round((N1() ? y() : this.z0) + this.D0 + B0() + this.E0 + ((O1() || H()) ? B() : this.A0)), this.L0), this.M0);
        this.K0 = iMin;
        Q1(iMin);
    }

    public final boolean S(float f, float f2) {
        return Math.abs(f - f2) < 1.0E-8f;
    }

    public void S0() {
        R1();
        C0173c c0173c = this.j0;
        if (c0173c == null || !c0173c.a().i()) {
            this.E = -1.0f;
        }
        a aVar = this.T0.get();
        if (aVar != null) {
            aVar.onChipDrawableSizeChange();
        }
    }

    @SuppressLint({"RestrictedApi"})
    public final void S1() {
        this.C = Math.min(Math.max(Math.round((N1() ? y() : this.z0) + this.D0 + B0() + this.E0 + this.A0), this.L0), this.M0);
    }

    @ColorInt
    public int T() {
        return this.y;
    }

    @SuppressLint({"RestrictedApi"})
    public final boolean T0(@NonNull int[] iArr, @NonNull int[] iArr2) {
        TextAppearance textAppearance;
        boolean z = false;
        boolean z2 = false;
        for (int i : iArr2) {
            if (z && z2) {
                break;
            }
            if (i == 16843623) {
                z2 = true;
            } else if (i == 16842908) {
                z = true;
            }
        }
        int[] iArr3 = new int[iArr.length];
        boolean z3 = false;
        boolean z4 = false;
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 == 16842912) {
                z4 = true;
            } else if (i3 == 16842910) {
                z3 = true;
            }
            if ((!z || i3 != 16842908) && (!z2 || i3 != 16843623)) {
                iArr3[i2] = i3;
                i2++;
            }
        }
        super.onStateChange(iArr3);
        if (z3 && isVisible()) {
            if (z4 != this.q0 && this.i0 == null) {
                e eVar = new e();
                this.i0 = eVar;
                eVar.d(z4 ? 10000.0f : 0.0f);
            }
            e eVar2 = this.i0;
            if (eVar2 != null) {
                eVar2.a().x(z4 ? 10000.0f : 0.0f);
            } else {
                this.B = z4 ? this.y : this.x;
                int i4 = z4 ? this.R : this.Q;
                this.Y = i4;
                this.h0 = z4 ? this.e0 : this.d0;
                P0(i4);
            }
        } else {
            e eVar3 = this.i0;
            if (eVar3 != null) {
                eVar3.a().c();
                this.i0.a().r(z4 ? 10000.0f : 0.0f);
                this.i0.a().s(0.0f);
            }
            if (z3) {
                this.B = z4 ? this.y : this.x;
                this.Y = z4 ? this.R : this.Q;
                this.h0 = z4 ? this.e0 : this.d0;
            } else {
                this.B = z4 ? this.A : this.z;
                this.Y = z4 ? this.X : this.W;
                this.h0 = z4 ? this.g0 : this.f0;
            }
            P0(this.Y);
        }
        vd2 vd2Var = this.s;
        if (vd2Var != null) {
            vd2Var.setState(iArr3);
        }
        dh2 dh2Var = this.u;
        if (dh2Var != null) {
            dh2Var.setState(iArr3);
        }
        vd2 vd2Var2 = this.t;
        if (vd2Var2 != null) {
            vd2Var2.setState(iArr2);
        }
        if (this.t0) {
            w(this.l0);
        }
        if (this.u0) {
            w(this.m0);
        }
        if (z4 != this.q0) {
            if (z4 && (textAppearance = this.R0) != null && textAppearance != this.i.getTextAppearance()) {
                this.i.setTextAppearance(this.R0, this.w);
                Q0();
            } else if (!z4 && this.S0 != this.i.getTextAppearance()) {
                this.i.setTextAppearance(this.S0, this.w);
                Q0();
            }
        }
        this.q0 = z4;
        return true;
    }

    @SuppressLint({"RestrictedApi"})
    public final void T1() {
        this.D = Math.min(Math.max(Math.round((N1() ? y() : this.z0) + this.D0 + B0() + this.E0 + (this.m0 != null ? this.F0 + this.y0 + this.G0 : this.A0)), this.L0), this.M0);
    }

    @ColorInt
    public int U() {
        return this.e0;
    }

    public void U0(boolean z) {
        if (this.p0 != z) {
            this.p0 = z;
            if (z || !this.q0) {
                return;
            }
            this.q0 = false;
        }
    }

    @ColorInt
    public int V() {
        return this.A;
    }

    public void V0(@ColorInt int i) {
        if (this.y != i) {
            this.y = i;
            if (this.q0) {
                e eVar = this.i0;
                if (eVar == null || !eVar.a().i()) {
                    this.B = this.y;
                    invalidateSelf();
                }
            }
        }
    }

    @ColorInt
    public int W() {
        return this.g0;
    }

    public void W0(@ColorInt int i) {
        if (this.e0 != i) {
            this.e0 = i;
            if (this.q0) {
                e eVar = this.i0;
                if (eVar == null || !eVar.a().i()) {
                    this.h0 = this.e0;
                    invalidateSelf();
                }
            }
        }
    }

    @ColorInt
    public int X() {
        return this.X;
    }

    public void X0(@ColorInt int i) {
        if (this.A != i) {
            this.A = i;
            if (this.q0) {
                e eVar = this.i0;
                if (eVar == null || !eVar.a().i()) {
                    this.B = this.A;
                    invalidateSelf();
                }
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    public TextAppearance Y() {
        return this.R0;
    }

    public void Y0(@ColorInt int i) {
        if (this.g0 != i) {
            this.g0 = i;
            if (this.q0) {
                e eVar = this.i0;
                if (eVar == null || !eVar.a().i()) {
                    this.h0 = this.g0;
                    invalidateSelf();
                }
            }
        }
    }

    @ColorInt
    public int Z() {
        return this.R;
    }

    public void Z0(@ColorInt int i) {
        if (this.X != i) {
            this.X = i;
            if (this.q0) {
                e eVar = this.i0;
                if (eVar == null || !eVar.a().i()) {
                    this.Y = this.X;
                    invalidateSelf();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.z5l
    public void a() {
        invalidateSelf();
    }

    public float a0() {
        return this.w0;
    }

    @SuppressLint({"RestrictedApi"})
    public void a1(@Nullable TextAppearance textAppearance) {
        if (I0() && this.q0) {
            this.i.setTextAppearance(textAppearance, this.w);
        }
        this.R0 = textAppearance;
    }

    public Drawable b0() {
        Drawable drawable = this.l0;
        if (drawable != null) {
            return DrawableCompat.unwrap(drawable);
        }
        return null;
    }

    public void b1(@ColorInt int i) {
        if (this.R != i) {
            this.R = i;
            if (this.q0) {
                e eVar = this.i0;
                if (eVar == null || !eVar.a().i()) {
                    this.Y = this.R;
                    invalidateSelf();
                }
            }
        }
    }

    public float c0() {
        return this.C0;
    }

    public void c1(float f) {
        this.w0 = f;
        invalidateSelf();
    }

    public float d0() {
        return this.x0;
    }

    public void d1(float f) {
        if (this.A0 != f) {
            this.A0 = f;
            invalidateSelf();
            S0();
        }
    }

    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"RestrictedApi"})
    public void draw(@NonNull Canvas canvas) {
        Canvas canvas2;
        int iSaveLayerAlpha;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = this.N0;
        if (i < 255.0f) {
            canvas2 = canvas;
            iSaveLayerAlpha = CanvasCompat.saveLayerAlpha(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        J(canvas2, bounds);
        Q(canvas2, bounds);
        K(canvas2, bounds);
        if (this.f80r0) {
            R(canvas2, bounds);
        }
        L(canvas2, bounds);
        N(canvas2, bounds);
        M(canvas2, bounds);
        if (this.N0 < 255.0f) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    public float e0() {
        return this.B0;
    }

    public void e1(Drawable drawable) {
        Drawable drawable2 = this.l0;
        if (drawable2 != drawable) {
            float fY = y();
            this.l0 = drawable;
            float fY2 = y();
            P1(drawable2);
            w(this.l0);
            onStateChange(getState());
            if (fY != fY2) {
                S0();
            }
        }
    }

    public float f0() {
        return this.H0;
    }

    public void f1(float f) {
        if (this.C0 != f) {
            this.C0 = f;
            invalidateSelf();
            S0();
        }
    }

    public float g0() {
        return this.z0;
    }

    public void g1(float f) {
        if (this.x0 != f) {
            float fY = y();
            this.x0 = f;
            float fY2 = y();
            invalidateSelf();
            if (!N1() || fY == fY2) {
                return;
            }
            S0();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.N0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.H0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        R1();
        return this.K0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Nullable
    public Drawable h0() {
        Drawable drawable = this.m0;
        if (drawable != null) {
            return DrawableCompat.unwrap(drawable);
        }
        return null;
    }

    public void h1(float f) {
        if (this.B0 != f) {
            this.B0 = f;
            invalidateSelf();
            S0();
        }
    }

    @Nullable
    public CharSequence i0() {
        return this.o0;
    }

    public void i1(boolean z) {
        if (this.t0 != z) {
            boolean zN1 = N1();
            this.t0 = z;
            boolean zN12 = N1();
            if (zN1 != zN12) {
                if (zN12) {
                    w(this.l0);
                } else {
                    P1(this.l0);
                }
                invalidateSelf();
                S0();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"RestrictedApi"})
    public boolean isStateful() {
        return true;
    }

    public float j0() {
        return this.G0;
    }

    public void j1(float f) {
        if (this.H0 != f) {
            this.H0 = f;
            invalidateSelf();
            S0();
        }
    }

    public float k0() {
        return this.y0;
    }

    public void k1(float f) {
        if (this.z0 != f) {
            this.z0 = f;
            invalidateSelf();
            S0();
        }
    }

    public float l0() {
        return this.F0;
    }

    public void l1(Drawable drawable) {
        Drawable drawable2 = this.m0;
        if (drawable2 != drawable) {
            float fB = B();
            this.m0 = drawable;
            float fB2 = B();
            P1(drawable2);
            w(this.m0);
            onStateChange(getState());
            if (fB != fB2) {
                S0();
            }
        }
    }

    public int[] m0() {
        return this.O0;
    }

    public void m1(@Nullable CharSequence charSequence) {
        if (this.o0 != charSequence) {
            this.o0 = BidiFormatter.getInstance().unicodeWrap(charSequence);
            invalidateSelf();
        }
    }

    public void n0(@NonNull RectF rectF) {
        if (O1()) {
            A(getBounds(), rectF);
            float fWidth = rectF.width();
            float f = this.I0;
            if (fWidth < f) {
                float fWidth2 = (f - rectF.width()) / 2.0f;
                rectF.left -= fWidth2;
                rectF.right += fWidth2;
            }
            float fHeight = rectF.height();
            float f2 = this.I0;
            if (fHeight < f2) {
                float fHeight2 = (f2 - rectF.height()) / 2.0f;
                rectF.top -= fHeight2;
                rectF.bottom += fHeight2;
            }
        }
    }

    public void n1(float f) {
        if (this.G0 != f) {
            this.G0 = f;
            if (O1() || H()) {
                invalidateSelf();
                S0();
            }
        }
    }

    public final float o0() {
        Drawable drawable;
        float f = this.x0;
        return (f > 0.0f || (drawable = this.l0) == null) ? f : Math.min(drawable.getIntrinsicHeight(), getIntrinsicHeight());
    }

    public void o1(float f) {
        if (this.y0 != f) {
            float fB = B();
            this.y0 = f;
            float fB2 = B();
            invalidateSelf();
            if (!O1() || fB == fB2) {
                return;
            }
            S0();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        Drawable drawable = this.k0;
        if (drawable != null) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(drawable, i);
        }
        if (N1()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.l0, i);
        }
        if (O1()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.m0, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        Drawable drawable = this.k0;
        if (drawable != null) {
            zOnLevelChange |= drawable.setLevel(i);
        }
        if (N1()) {
            zOnLevelChange |= this.l0.setLevel(i);
        }
        if (O1()) {
            zOnLevelChange |= this.m0.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        return T0(iArr, m0());
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    @SuppressLint({"RestrictedApi"})
    public void onTextSizeChange() {
        S0();
        invalidateSelf();
    }

    public final float p0() {
        Drawable drawable;
        float f = this.x0;
        return (f > 0.0f || (drawable = this.l0) == null) ? f : drawable.getIntrinsicWidth();
    }

    public void p1(float f) {
        if (this.F0 != f) {
            this.F0 = f;
            if (O1() || H()) {
                invalidateSelf();
                S0();
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void q0(int[] iArr) {
        iArr[0] = Math.min(Math.max(Math.round((N1() ? y() : this.z0) + this.D0 + B0() + this.E0 + (O1() ? B() : this.A0)), this.L0), this.M0);
        iArr[1] = getIntrinsicHeight();
    }

    public final boolean q1(@NonNull int[] iArr) {
        if (Arrays.equals(this.O0, iArr)) {
            return false;
        }
        this.O0 = iArr;
        if (O1()) {
            return T0(getState(), iArr);
        }
        return false;
    }

    public TextUtils.TruncateAt r0() {
        return this.P0;
    }

    public void r1(boolean z) {
        if (!O1() && !H()) {
            if (H()) {
                return;
            }
            this.t.reset();
        } else if (z) {
            this.t.a();
        } else {
            this.t.f();
        }
    }

    public float s0() {
        return this.L;
    }

    public void s1(boolean z) {
        t1(z, true);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.N0 != i) {
            this.N0 = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.k0;
        if (drawable != null) {
            visible |= drawable.setVisible(z, z2);
        }
        if (N1()) {
            visible |= this.l0.setVisible(z, z2);
        }
        if (O1()) {
            visible |= this.m0.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public float t0() {
        return this.M;
    }

    public void t1(boolean z, boolean z2) {
        if (this.u0 != z) {
            boolean zO1 = O1();
            this.u0 = z;
            boolean zO12 = O1();
            boolean z3 = zO1 != zO12;
            if (z2) {
                if (this.j0 == null && z) {
                    this.j0 = new C0173c();
                }
                if (z3) {
                    if (zO12) {
                        C0173c c0173c = this.j0;
                        if (c0173c != null) {
                            c0173c.a().x(10000.0f);
                        } else {
                            this.E = this.D;
                        }
                    } else {
                        C0173c c0173c2 = this.j0;
                        if (c0173c2 != null) {
                            c0173c2.a().x(0.0f);
                        } else {
                            this.E = this.C;
                        }
                    }
                    invalidateSelf();
                    if (this.D != this.C) {
                        S0();
                        if (this.u0 && !L0() && !S(this.H, this.I)) {
                            R0((int) (this.H - this.I), 0.0f);
                        } else if (this.u0 && L0() && !S(this.L, this.M)) {
                            R0((int) (this.L - this.M), 0.0f);
                        }
                    }
                }
            } else if (z3) {
                if (zO12) {
                    this.E = this.D;
                } else {
                    this.E = this.C;
                }
                invalidateSelf();
                if (this.D != this.C) {
                    S0();
                }
            }
            if (getCallback() == null) {
                setBounds(0, 0, getIntrinsicWidth(), getIntrinsicHeight());
            }
        }
    }

    public float u0() {
        return this.H;
    }

    public void u1(@Nullable a aVar) {
        this.T0 = new WeakReference<>(aVar);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public float v0() {
        return this.I;
    }

    public void v1(@Nullable TextUtils.TruncateAt truncateAt) {
        this.P0 = truncateAt;
    }

    public final void w(@Nullable Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        DrawableCompat.setLayoutDirection(drawable, DrawableCompat.getLayoutDirection(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.l0 && drawable.isStateful()) {
            drawable.setState(getState());
        }
        if (drawable == this.m0 && drawable.isStateful()) {
            drawable.setState(m0());
        }
    }

    @NonNull
    public CharSequence w0() {
        return this.n0;
    }

    public void w1(@Px int i) {
        this.M0 = i;
    }

    public final void x(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (N1()) {
            float f = this.B0;
            float fP0 = p0();
            if (L0()) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - fP0;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + fP0;
            }
            float fO0 = o0();
            float fExactCenterY = rect.exactCenterY() - (fO0 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fO0;
        }
    }

    @SuppressLint({"RestrictedApi"})
    public TextAppearance x0() {
        return this.S0;
    }

    public final void x1(boolean z) {
        if (this.f80r0 != z) {
            this.f80r0 = z;
            invalidateSelf();
        }
    }

    public float y() {
        if (N1()) {
            return this.B0 + p0() + this.C0;
        }
        return 0.0f;
    }

    public float y0() {
        return this.E0;
    }

    public void y1(boolean z) {
        this.v0 = z;
        if (z && this.Q0 == null) {
            this.Q0 = new gd2(this.w, null, com.support.reddot.R$styleable.COUIHintRedDot, 0, R$style.Widget_COUI_COUIHintRedDot_Small);
        }
        invalidateSelf();
    }

    public final void z(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (O1() || H()) {
            float f = this.G0;
            if (L0()) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + this.y0;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - this.y0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.y0;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    @Px
    public int z0() {
        return this.Z;
    }

    @SuppressLint({"RestrictedApi"})
    public void z1(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.n0, charSequence)) {
            return;
        }
        this.n0 = charSequence;
        this.i.setTextWidthDirty(true);
        invalidateSelf();
        S0();
    }
}
