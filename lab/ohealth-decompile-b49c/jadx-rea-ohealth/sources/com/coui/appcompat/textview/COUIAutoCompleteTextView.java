package com.coui.appcompat.textview;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.core.view.ViewCompat;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.coui.appcompat.edittext.a;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.vision.kd2;
import com.oplus.aiunit.vision.md2;
import com.oplus.aiunit.vision.yd2;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$style;
import com.support.appcompat.R$styleable;
import com.support.textview.R$color;

/* loaded from: classes9.dex */
public class COUIAutoCompleteTextView extends AppCompatAutoCompleteTextView {
    public ColorStateList A;
    public ColorStateList B;
    public int C;
    public int D;
    public int E;
    public boolean F;
    public boolean G;
    public ValueAnimator H;
    public ValueAnimator I;
    public ValueAnimator L;
    public boolean M;
    public boolean Q;
    public Paint R;
    public Paint W;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public final a.C0174a i;
    public int i0;
    public Interpolator j;
    public Interpolator k;
    public CharSequence l;
    public boolean m;
    public CharSequence n;
    public boolean o;
    public GradientDrawable p;
    public int q;
    public int r;
    public float s;
    public float t;
    public float u;
    public float v;
    public int w;
    public int x;
    public int y;
    public RectF z;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIAutoCompleteTextView.this.e0 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            COUIAutoCompleteTextView.this.invalidate();
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIAutoCompleteTextView.this.d0 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            COUIAutoCompleteTextView.this.invalidate();
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIAutoCompleteTextView.this.i.T(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public COUIAutoCompleteTextView(Context context) {
        this(context, null);
    }

    private void A() {
        if (this.r == 0 || this.p == null || getRight() == 0) {
            return;
        }
        this.p.setBounds(0, getBoundsTop(), getWidth(), getHeight());
        g();
    }

    private void B() {
        int i;
        if (this.p == null || (i = this.r) == 0 || i != 2) {
            return;
        }
        if (!isEnabled()) {
            this.y = this.E;
        } else if (hasFocus()) {
            this.y = this.D;
        } else {
            this.y = this.C;
        }
        g();
    }

    private void d(float f) {
        if (this.i.x() == f) {
            return;
        }
        if (this.H == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.H = valueAnimator;
            valueAnimator.setInterpolator(this.j);
            this.H.setDuration(200L);
            this.H.addUpdateListener(new c());
        }
        this.H.setFloatValues(this.i.x(), f);
        this.H.start();
    }

    private void e() {
        if (this.L == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.L = valueAnimator;
            valueAnimator.setInterpolator(this.k);
            this.L.setDuration(250L);
            this.L.addUpdateListener(new b());
        }
        this.L.setIntValues(255, 0);
        this.L.start();
        this.Q = false;
    }

    private void f() {
        if (this.I == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.I = valueAnimator;
            valueAnimator.setInterpolator(this.k);
            this.I.setDuration(250L);
            this.I.addUpdateListener(new a());
        }
        this.d0 = 255;
        this.I.setIntValues(0, getWidth());
        this.I.start();
        this.Q = true;
    }

    private void g() {
        int i;
        if (this.p == null) {
            return;
        }
        t();
        int i2 = this.w;
        if (i2 > -1 && (i = this.y) != 0) {
            this.p.setStroke(i2, i);
        }
        this.p.setCornerRadii(getCornerRadiiAsArray());
        invalidate();
    }

    private int getBoundsTop() {
        int i = this.r;
        if (i == 1) {
            return this.g0;
        }
        if (i != 2) {
            return 0;
        }
        return (int) (this.i.q() / 2.0f);
    }

    private Drawable getBoxBackground() {
        int i = this.r;
        if (i == 1 || i == 2) {
            return this.p;
        }
        return null;
    }

    private float[] getCornerRadiiAsArray() {
        float f = this.t;
        float f2 = this.s;
        float f3 = this.v;
        float f4 = this.u;
        return new float[]{f, f, f2, f2, f3, f3, f4, f4};
    }

    private int getModePaddingTop() {
        int iY;
        int iQ;
        int i = this.r;
        if (i == 1) {
            iY = this.g0 + ((int) this.i.y());
            iQ = this.h0;
        } else {
            if (i != 2) {
                return 0;
            }
            iY = this.f0;
            iQ = (int) (this.i.q() / 2.0f);
        }
        return iY + iQ;
    }

    private void h(RectF rectF) {
        float f = rectF.left;
        int i = this.q;
        rectF.left = f - i;
        rectF.top -= i;
        rectF.right += i;
        rectF.bottom += i;
    }

    private void i() {
        int i = this.r;
        if (i == 0) {
            this.p = null;
            return;
        }
        if (i == 2 && this.m && !(this.p instanceof com.coui.appcompat.edittext.a)) {
            this.p = new com.coui.appcompat.edittext.a();
        } else if (this.p == null) {
            this.p = new GradientDrawable();
        }
    }

    private int j() {
        int i = this.r;
        return i != 1 ? i != 2 ? getPaddingTop() : getBoxBackground().getBounds().top - k() : getBoxBackground().getBounds().top;
    }

    private void l() {
        if (n()) {
            ((com.coui.appcompat.edittext.a) this.p).e();
        }
    }

    private void m(boolean z) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.H.cancel();
        }
        if (z && this.G) {
            d(1.0f);
        } else {
            this.i.T(1.0f);
        }
        this.F = false;
        if (n()) {
            s();
        }
    }

    private boolean n() {
        return this.m && !TextUtils.isEmpty(this.n) && (this.p instanceof com.coui.appcompat.edittext.a);
    }

    private void o(boolean z) {
        if (this.p != null) {
            Log.d("AutoCompleteTextView", "mBoxBackground: " + this.p.getBounds());
        }
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.H.cancel();
        }
        if (z && this.G) {
            d(0.0f);
        } else {
            this.i.T(0.0f);
        }
        if (n() && ((com.coui.appcompat.edittext.a) this.p).b()) {
            l();
        }
        this.F = true;
    }

    private void p(Context context, AttributeSet attributeSet, int i) {
        this.i.a0(new md2());
        this.i.X(new md2());
        this.i.O(8388659);
        this.j = new yd2();
        this.k = new kd2();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIEditText, i, R$style.Widget_COUI_EditText_HintAnim_Line);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiHintEnabled, false);
        this.m = z;
        if (!z) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        setBackgroundDrawable(null);
        setTopHint(typedArrayObtainStyledAttributes.getText(R$styleable.COUIEditText_android_hint));
        this.G = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiHintAnimationEnabled, true);
        this.f0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIEditText_rectModePaddingTop, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIEditText_cornerRadius, 0.0f);
        this.s = dimension;
        this.t = dimension;
        this.u = dimension;
        this.v = dimension;
        int i2 = R$styleable.COUIEditText_couiStrokeColor;
        this.D = typedArrayObtainStyledAttributes.getColor(i2, -16711936);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIEditText_couiStrokeWidth, 0);
        this.w = dimensionPixelOffset;
        this.x = dimensionPixelOffset;
        this.q = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_label_cutout_padding);
        this.g0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_top);
        this.h0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_middle);
        this.i0 = context.getResources().getDimensionPixelOffset(com.support.textview.R$dimen.coui_textview_rect_padding_middle);
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIEditText_couiBackgroundMode, 0);
        setBoxBackgroundMode(i3);
        int i4 = R$styleable.COUIEditText_android_textColorHint;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(i4);
            this.B = colorStateList;
            this.A = colorStateList;
        }
        this.C = context.getResources().getColor(R$color.coui_textview_stroke_color_default);
        this.E = context.getResources().getColor(com.support.appcompat.R$color.coui_textinput_stroke_color_disabled);
        u(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEditText_collapsedTextSize, 0), typedArrayObtainStyledAttributes.getColorStateList(i2));
        if (i3 == 2) {
            this.i.b0(Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.W = paint;
        paint.setColor(this.C);
        this.W.setStrokeWidth(this.w);
        Paint paint2 = new Paint();
        this.R = paint2;
        paint2.setColor(this.D);
        this.R.setStrokeWidth(this.w);
        v();
    }

    private boolean q() {
        return getLayoutDirection() == 1;
    }

    private void r() {
        i();
        A();
    }

    private void s() {
        if (n()) {
            RectF rectF = this.z;
            this.i.n(rectF);
            h(rectF);
            ((com.coui.appcompat.edittext.a) this.p).h(rectF);
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.n)) {
            return;
        }
        this.n = charSequence;
        this.i.Z(charSequence);
        if (this.F) {
            return;
        }
        s();
    }

    private void t() {
        int i = this.r;
        if (i == 1) {
            this.w = 0;
        } else if (i == 2 && this.D == 0) {
            this.D = this.B.getColorForState(getDrawableState(), this.B.getDefaultColor());
        }
    }

    private void v() {
        r();
        this.i.S(getTextSize());
        int gravity = getGravity();
        this.i.O((gravity & ErrorInfo.OC_OPTION_ERROR_DIR) | 48);
        this.i.R(gravity);
        if (this.A == null) {
            this.A = getHintTextColors();
        }
        if (this.m) {
            setHint((CharSequence) null);
            if (TextUtils.isEmpty(this.n)) {
                CharSequence hint = getHint();
                this.l = hint;
                setTopHint(hint);
                setHint((CharSequence) null);
            }
            this.o = true;
        }
        x(false, true);
        z();
    }

    private void x(boolean z, boolean z2) {
        ColorStateList colorStateList;
        boolean zIsEnabled = isEnabled();
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        ColorStateList colorStateList2 = this.A;
        if (colorStateList2 != null) {
            this.i.N(colorStateList2);
            this.i.Q(this.A);
        }
        if (!zIsEnabled) {
            this.i.N(ColorStateList.valueOf(this.E));
            this.i.Q(ColorStateList.valueOf(this.E));
        } else if (hasFocus() && (colorStateList = this.B) != null) {
            this.i.N(colorStateList);
        }
        if (!zIsEmpty || (isEnabled() && hasFocus())) {
            if (z2 || this.F) {
                m(z);
                return;
            }
            return;
        }
        if (z2 || !this.F) {
            o(z);
        }
    }

    private void y() {
        if (this.r != 1) {
            return;
        }
        if (!isEnabled()) {
            this.e0 = 0;
            return;
        }
        if (hasFocus()) {
            if (this.Q) {
                return;
            }
            f();
        } else if (this.Q) {
            e();
        }
    }

    private void z() {
        ViewCompat.setPaddingRelative(this, q() ? getPaddingRight() : getPaddingLeft(), getModePaddingTop(), q() ? getPaddingLeft() : getPaddingRight(), getPaddingBottom());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Canvas canvas2;
        if (this.m) {
            int iSave = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.i.k(canvas);
            if (this.p != null && this.r == 2) {
                if (getScrollX() != 0) {
                    A();
                }
                this.p.draw(canvas);
            }
            if (this.r == 1) {
                float height = getHeight() - ((int) ((this.x / 2.0d) + 0.5d));
                canvas2 = canvas;
                canvas2.drawLine(0.0f, height, getWidth(), height, this.W);
                this.R.setAlpha(this.d0);
                canvas2.drawLine(0.0f, height, this.e0, height, this.R);
            } else {
                canvas2 = canvas;
            }
            canvas2.restoreToCount(iSave);
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
    }

    @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        if (!this.m) {
            super.drawableStateChanged();
            return;
        }
        if (this.M) {
            return;
        }
        this.M = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        w(ViewCompat.isLaidOut(this) && isEnabled());
        y();
        A();
        B();
        a.C0174a c0174a = this.i;
        if (c0174a != null ? c0174a.Y(drawableState) : false) {
            invalidate();
        }
        this.M = false;
    }

    public int getBoxStrokeColor() {
        return this.D;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        if (this.m) {
            return this.n;
        }
        return null;
    }

    public final int k() {
        return (int) (this.i.q() / 2.0f);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.m) {
            if (this.p != null) {
                A();
            }
            z();
            int compoundPaddingLeft = getCompoundPaddingLeft();
            int width = getWidth() - getCompoundPaddingRight();
            int iJ = j();
            this.i.P(compoundPaddingLeft, getCompoundPaddingTop(), width, getHeight() - getCompoundPaddingBottom());
            this.i.L(compoundPaddingLeft, iJ, width, getHeight() - getCompoundPaddingBottom());
            this.i.J();
            if (!n() || this.F) {
                return;
            }
            s();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.r) {
            return;
        }
        this.r = i;
        r();
    }

    public void setBoxStrokeColor(int i) {
        if (this.D != i) {
            this.D = i;
            B();
        }
    }

    public void setHintEnabled(boolean z) {
        if (z != this.m) {
            this.m = z;
            if (!z) {
                this.o = false;
                if (!TextUtils.isEmpty(this.n) && TextUtils.isEmpty(getHint())) {
                    setHint(this.n);
                }
                setHintInternal(null);
                return;
            }
            CharSequence hint = getHint();
            if (!TextUtils.isEmpty(hint)) {
                if (TextUtils.isEmpty(this.n)) {
                    setTopHint(hint);
                }
                setHint((CharSequence) null);
            }
            this.o = true;
        }
    }

    public void setTopHint(CharSequence charSequence) {
        if (this.m) {
            setHintInternal(charSequence);
        }
    }

    public void setmHintAnimationEnabled(boolean z) {
        this.G = z;
    }

    public void u(int i, ColorStateList colorStateList) {
        this.i.M(i, colorStateList);
        this.B = this.i.o();
        w(false);
    }

    public void w(boolean z) {
        x(z, false);
    }

    public COUIAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }

    public COUIAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new a.C0174a(this);
        this.w = 3;
        this.z = new RectF();
        p(context, attributeSet, i);
    }
}
