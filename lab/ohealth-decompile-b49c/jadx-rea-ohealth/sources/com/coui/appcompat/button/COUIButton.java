package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.appcompat.R;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.button.COUIButton;
import com.oplus.aiunit.vision.bo5;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.dh2;
import com.oplus.aiunit.vision.jf2;
import com.oplus.aiunit.vision.lgd;
import com.oplus.aiunit.vision.o8i;
import com.oplus.aiunit.vision.og2;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.sgd;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.wd2;
import com.oplus.aiunit.vision.yg2;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$styleable;

/* loaded from: classes9.dex */
public class COUIButton extends AppCompatButton {
    public static String m0 = "COUIButton";
    public float A;
    public float B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public Rect L;
    public RectF M;
    public RectF Q;
    public float[] R;
    public boolean W;
    public boolean d0;
    public boolean e0;
    public String f0;
    public String g0;
    public int h0;
    public final Path i;
    public boolean i0;
    public Path j;
    public OplusOutlineAdapter j0;
    public boolean k;
    public Rect k0;
    public yg2 l;
    public float l0;
    public vd2 m;
    public dh2 n;
    public wd2 o;
    public boolean p;
    public int q;
    public int r;
    public final Paint s;
    public int t;
    public int u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            COUIButton.this.j0 = new OplusOutlineAdapter(outline, 1);
            COUIButton.this.k0.left = (int) COUIButton.this.M.left;
            COUIButton.this.k0.top = (int) COUIButton.this.M.top;
            COUIButton.this.k0.right = (int) COUIButton.this.M.right;
            COUIButton.this.k0.bottom = (int) COUIButton.this.M.bottom;
            COUIButton.this.j0.setSmoothRoundRect(COUIButton.this.k0, COUIButton.this.getDrawableRadius());
        }
    }

    public COUIButton(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(COUIButton cOUIButton, CharSequence charSequence, TextView.BufferType bufferType) {
        cOUIButton.getClass();
        super.setText(cOUIButton.i(charSequence.toString()), bufferType);
    }

    private int getAnimatorColor() {
        return !isEnabled() ? this.u : ColorUtils.compositeColors(this.m.z(), this.t);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            this.m.c();
        }
        if (motionEvent.getActionMasked() == 10 && isHovered()) {
            this.m.h();
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        v();
        super.draw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        vd2 vd2Var = this.m;
        if (vd2Var != null) {
            vd2Var.setState(getDrawableState());
        }
        dh2 dh2Var = this.n;
        if (dh2Var != null) {
            dh2Var.setState(getDrawableState());
        }
    }

    public final void f(TypedArray typedArray) {
        Context context = getContext();
        int i = R$attr.couiColorDisable;
        int iF = zb2.f(context, i, 0);
        int i2 = R$styleable.COUIButton_disabledColor;
        int resourceId = typedArray.getResourceId(i2, 0);
        if (iF == 0 || iF != resourceId) {
            this.u = typedArray.getColor(i2, 0);
        } else {
            this.u = zb2.a(getContext(), i);
        }
    }

    public final void g(Canvas canvas) {
        if (this.p) {
            int iSave = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.s.setStyle(Paint.Style.FILL);
            this.s.setAntiAlias(true);
            if (this.q == 1) {
                this.s.setColor(isEnabled() ? this.t : this.u);
            } else {
                this.s.setColor(l(this.t));
            }
            if (this.r == 1) {
                float drawableRadius = getDrawableRadius();
                canvas.drawRoundRect(this.M, drawableRadius, drawableRadius, this.s);
                if (this.q != 1) {
                    float fK = (k(this.Q) + this.A) - this.z;
                    this.s.setColor(isEnabled() ? this.C : this.u);
                    this.s.setStrokeWidth(this.z);
                    this.s.setStyle(Paint.Style.STROKE);
                    canvas.drawRoundRect(this.Q, fK, fK, this.s);
                }
            } else if (o()) {
                canvas.drawRect(this.L, this.s);
                if (this.q == 0) {
                    canvas.save();
                    Path path = this.j;
                    RectF rectF = this.Q;
                    og2.c(path, rectF, k(rectF), this.l0);
                    canvas.clipOutPath(this.j);
                    canvas.drawColor(isEnabled() ? this.C : this.u);
                    canvas.restore();
                }
            } else {
                canvas.drawPath(this.i, this.s);
                if (this.q != 1) {
                    this.s.setColor(isEnabled() ? this.C : this.u);
                    this.s.setStrokeWidth(this.z);
                    this.s.setStyle(Paint.Style.STROKE);
                    jf2 jf2VarA = jf2.a();
                    RectF rectF2 = this.Q;
                    canvas.drawPath(jf2VarA.c(rectF2, (k(rectF2) + this.A) - this.z), this.s);
                }
            }
            canvas.restoreToCount(iSave);
        }
    }

    public String getDescText() {
        return this.g0;
    }

    public int getDrawableColor() {
        return this.t;
    }

    public float getDrawableRadius() {
        return j(this.L);
    }

    public int getMeasureMaxHeight() {
        return this.G;
    }

    public int getMeasureMaxWidth() {
        return this.F;
    }

    public int getRoundType() {
        return this.r;
    }

    @Override // android.view.View
    public int getSolidColor() {
        return (this.p && this.q == 1) ? getAnimatorColor() : super.getSolidColor();
    }

    public float getStrokeWidth() {
        return this.z;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        return n() ? this.f0 : super.getText();
    }

    public final void h(Canvas canvas) {
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        this.m.draw(canvas);
        this.n.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    public final SpannableString i(String str) {
        bo5 bo5Var = new bo5(getContext(), str, this.g0, (this.F - getPaddingStart()) - getPaddingRight(), (this.I - getPaddingStart()) - getPaddingRight(), (this.H - getPaddingBottom()) - getPaddingTop(), getCurrentTextColor(), getPaint(), isLayoutRTL());
        SpannableString spannableString = new SpannableString("  ");
        spannableString.setSpan(bo5Var, spannableString.length() - 1, spannableString.length(), 33);
        return spannableString;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        invalidate();
    }

    public final boolean isLayoutRTL() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    public final float j(@NonNull Rect rect) {
        if (this.v < 0.0f && u()) {
            return rect.height() / 2.0f;
        }
        float f = this.v;
        return f < 0.0f ? (rect.height() / 2.0f) - this.A : f;
    }

    public final float k(@NonNull RectF rectF) {
        if (this.v < 0.0f && u()) {
            return rectF.height() / 2.0f;
        }
        float f = this.v;
        return f < 0.0f ? (rectF.height() / 2.0f) - this.A : f;
    }

    public final int l(int i) {
        return 0;
    }

    public final void m(Context context) {
        this.B = context.getResources().getDimension(R$dimen.default_focus_stroke_radius);
        Drawable background = getBackground();
        vd2 vd2Var = new vd2(context, 0);
        this.m = vd2Var;
        vd2Var.C(this.i);
        this.m.setCallback(this);
        dh2 dh2Var = new dh2(context);
        this.n = dh2Var;
        dh2Var.v(this.i);
        this.n.setCallback(this);
        wd2 wd2Var = new wd2(context);
        this.o = wd2Var;
        wd2Var.v();
        this.o.w(this.i);
        if (background == null) {
            background = new ColorDrawable(0);
        }
        this.l = new yg2(new Drawable[]{background, this.o});
        setScaleEnable(this.k);
        super.setBackground(this.l);
        setAnimType(this.q);
    }

    public boolean n() {
        return (!this.d0 || TextUtils.isEmpty(this.f0) || TextUtils.isEmpty(this.g0)) ? false : true;
    }

    public final boolean o() {
        return d6h.a() == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        g(canvas);
        h(canvas);
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            this.n.i();
            this.m.i();
        } else {
            this.n.b();
            this.m.b();
        }
        ViewParent parent = getParent();
        if (this.q == 1 && (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren()) {
            sd2.g(m0, "Button parent view should set clip children false to make drawing focused stroke effect works.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.L.right = getWidth();
        this.L.bottom = getHeight();
        this.M.set(this.L);
        if (u()) {
            RectF rectF = this.Q;
            float f = this.L.top;
            float f2 = this.z;
            rectF.top = f + f2;
            rectF.left = r2.left + f2;
            rectF.right = r2.right - f2;
            rectF.bottom = r2.bottom - f2;
            return;
        }
        RectF rectF2 = this.Q;
        float f3 = this.L.top;
        float f4 = this.z;
        rectF2.top = f3 + (f4 / 2.0f);
        rectF2.left = r2.left + (f4 / 2.0f);
        rectF2.right = r2.right - (f4 / 2.0f);
        rectF2.bottom = r2.bottom - (f4 / 2.0f);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        this.F = View.MeasureSpec.getSize(i);
        this.G = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        if (mode2 == 1073741824) {
            this.I = this.F;
        } else {
            this.I = 0;
        }
        if (mode == 1073741824) {
            this.H = this.G;
        } else {
            this.H = 0;
        }
        int iP = p(mode2);
        if (iP != 0) {
            i = iP;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (n()) {
            setText(this.f0);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.p) {
            int action = motionEvent.getAction();
            if (action == 0) {
                q();
                this.m.a();
                this.l.h(true);
            } else if (action == 1 || action == 3) {
                q();
                this.m.f();
                this.l.h(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final int p(int i) {
        if (!this.i0 || i == 0 || getLayoutParams() == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i2 = this.F;
        int i3 = this.h0;
        if (i2 <= i3) {
            return 0;
        }
        layoutParams.width = i3;
        return View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
    }

    public final void q() {
        if (this.W) {
            performHapticFeedback(302);
        }
    }

    public void r(boolean z, String str) throws Resources.NotFoundException {
        if (!z || TextUtils.isEmpty(getText()) || TextUtils.isEmpty(str)) {
            return;
        }
        this.d0 = true;
        this.g0 = str;
        s();
        setText(getText());
    }

    public final void s() throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_padding_horizontal);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_padding_vertical);
        setPaddingRelative(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        setGravity(17);
        int iE = (int) ua2.e(getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_height_min), getResources().getConfiguration().fontScale);
        setMinHeight(iE);
        setMinimumHeight(iE);
        setMinWidth(0);
        setMinimumWidth(0);
        requestLayout();
    }

    public void setAnimEnable(boolean z) {
        this.p = z;
    }

    public void setAnimType(int i) {
        this.q = i;
        if (i == 1 || i == 0) {
            this.m.r(true);
            this.m.E(0);
            this.n.r(true);
            this.o.p(false);
        } else if (i == 2) {
            this.m.r(true);
            this.m.E(1);
            this.n.r(false);
            this.o.p(false);
        }
        v();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        yg2 yg2Var = this.l;
        if (yg2Var == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            yg2Var.i(new ColorDrawable(0));
        } else {
            yg2Var.i(drawable);
        }
    }

    public void setDescText(String str) {
        this.g0 = str;
        if (n()) {
            setText(getText());
        }
    }

    public void setDisabledColor(int i) {
        this.u = i;
    }

    public void setDrawableColor(int i) {
        this.t = i;
    }

    public void setDrawableRadius(int i) {
        this.v = i;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        if (z != isEnabled() && n()) {
            setText(this.f0);
        }
        super.setEnabled(z);
    }

    public void setIsNeedVibrate(boolean z) {
        this.W = z;
    }

    public void setLimitHeight(boolean z) {
        this.e0 = z;
    }

    public void setMaxBrightness(int i) {
        this.w = i;
    }

    @Override // android.widget.TextView
    public void setMinHeight(int i) {
        int dimensionPixelSize;
        if (n() && i < (dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_btn_large_height_min))) {
            i = dimensionPixelSize;
        }
        super.setMinHeight(i);
    }

    public void setNeedLimitMaxWidth(boolean z) {
        this.i0 = z;
    }

    public void setOnSizeChangeListener(lgd lgdVar) {
    }

    public void setOnTextChangeListener(sgd sgdVar) {
    }

    public void setRoundType(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("Invalid roundType" + i);
        }
        if (this.r != i) {
            this.r = i;
            invalidate();
        }
    }

    public void setScaleEnable(boolean z) {
        this.k = z;
        yg2 yg2Var = this.l;
        if (yg2Var != null) {
            if (z) {
                yg2Var.c(this, 2);
            } else {
                yg2Var.a();
            }
        }
    }

    public void setStrokeColor(int i) {
        this.C = i;
    }

    public void setStrokeWidth(@Px float f) {
        this.z = f;
    }

    @Override // android.widget.TextView
    public void setText(final CharSequence charSequence, final TextView.BufferType bufferType) {
        if (!this.d0 || TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(this.g0)) {
            super.setText(charSequence, bufferType);
        } else {
            post(new Runnable() { // from class: com.oplus.aiunit.vision.ja2
                @Override // java.lang.Runnable
                public final void run() {
                    COUIButton.a(this.i, charSequence, bufferType);
                }
            });
        }
        this.f0 = charSequence == null ? null : charSequence.toString();
    }

    public final void t() {
        if (this.q == 1) {
            setBackgroundDrawable(null);
        }
    }

    public final boolean u() {
        return o() && this.r == 0;
    }

    public final void v() {
        og2.a(this.i, this.M, getDrawableRadius());
    }

    public COUIButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public COUIButton(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        boolean z;
        super(context, attributeSet, i);
        this.i = new Path();
        this.j = new Path();
        this.k = true;
        this.s = new Paint(1);
        this.v = 21.0f;
        this.x = 1.0f;
        this.y = 1.0f;
        this.E = 0;
        this.L = new Rect();
        this.M = new RectF();
        this.Q = new RectF();
        this.R = new float[3];
        this.e0 = true;
        this.i0 = false;
        this.k0 = new Rect();
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.D = attributeSet.getStyleAttribute();
        } else {
            this.D = i;
        }
        cc2.c(this, false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButton, i, 0);
        this.p = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_animEnable, false);
        this.q = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_animType, 1);
        this.r = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_couiRoundType, 0);
        this.W = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_needVibrate, true);
        this.k = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_scaleEnable, this.k);
        if (this.p) {
            this.w = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIButton_brightness, 0.8f);
            this.v = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButton_drawableRadius, -1.0f);
            f(typedArrayObtainStyledAttributes);
            this.t = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButton_drawableColor, 0);
            this.C = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButton_strokeColor, 0);
            this.E = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_pressColor, 0);
            z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_closeLimitTextSize, false);
            t();
        } else {
            z = false;
        }
        this.z = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButton_strokeWidth, context.getResources().getDimension(R$dimen.coui_bordless_btn_stroke_width));
        this.h0 = getResources().getDimensionPixelSize(R$dimen.coui_single_larger_btn_width);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_isDescType, false);
        this.d0 = z2;
        if (z2 && !TextUtils.isEmpty(getText())) {
            this.g0 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIButton_descText);
            this.f0 = getText().toString();
            if (n()) {
                r(this.d0, this.g0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.A = getResources().getDimension(R$dimen.coui_button_radius_offset);
        if (!z) {
            ua2.c(this, 4);
        }
        m(context);
        if (u()) {
            setOutlineProvider(new a());
            setClipToOutline(true);
            o8i.b(this);
            this.l0 = zb2.e(getContext(), R$attr.couiRoundCornerXXLWeight);
        }
    }
}
