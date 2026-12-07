package com.coui.appcompat.edittext;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.coui.appcompat.edittext.a;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.vision.kd2;
import com.oplus.aiunit.vision.md2;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$string;
import com.support.appcompat.R$style;
import com.support.appcompat.R$styleable;
import java.util.List;
import java.util.Locale;

/* loaded from: classes9.dex */
public class COUIEditText extends AppCompatEditText {
    public boolean A;
    public int A0;
    public GradientDrawable B;
    public int B0;
    public int C;
    public boolean C0;
    public int D;
    public boolean D0;
    public float E;
    public String E0;
    public float F;
    public int F0;
    public float G;
    public View.OnFocusChangeListener G0;
    public float H;
    public View.OnTouchListener H0;
    public int I;
    public boolean I0;
    public boolean J0;
    public com.coui.appcompat.edittext.b K0;
    public int L;
    public Runnable L0;
    public int M;
    public Runnable M0;
    public RectF Q;
    public ColorStateList R;
    public ColorStateList W;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public boolean h0;
    public final a.C0174a i;
    public boolean i0;
    public Interpolator j;
    public ValueAnimator j0;
    public Interpolator k;
    public ValueAnimator k0;
    public int l;
    public ValueAnimator l0;
    public Drawable m;
    public boolean m0;
    public Drawable n;
    public boolean n0;
    public boolean o;
    public boolean o0;
    public boolean p;
    public Paint p0;
    public boolean q;
    public Paint q0;
    public int r;

    /* renamed from: r0, reason: collision with root package name */
    public Paint f84r0;
    public Context s;
    public Paint s0;
    public boolean t;
    public TextPaint t0;
    public AccessibilityTouchHelper u;
    public int u0;
    public String v;
    public float v0;
    public f w;
    public int w0;
    public CharSequence x;
    public int x0;
    public boolean y;
    public int y0;
    public CharSequence z;
    public int z0;

    public class AccessibilityTouchHelper extends ExploreByTouchHelper implements View.OnClickListener {
        public View i;
        public Rect j;
        public Rect k;

        public AccessibilityTouchHelper(View view) {
            super(view);
            this.j = null;
            this.k = null;
            this.i = view;
        }

        public final Rect a(int i) {
            if (i != 0) {
                return new Rect();
            }
            if (this.j == null) {
                b();
            }
            return this.j;
        }

        public final void b() {
            Rect rect = new Rect();
            this.j = rect;
            rect.left = COUIEditText.this.getDeleteButtonLeft();
            this.j.right = COUIEditText.this.getWidth();
            Rect rect2 = this.j;
            rect2.top = 0;
            rect2.bottom = COUIEditText.this.getHeight();
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            if (this.j == null) {
                b();
            }
            Rect rect = this.j;
            return (f < ((float) rect.left) || f > ((float) rect.right) || f2 < ((float) rect.top) || f2 > ((float) rect.bottom) || !COUIEditText.this.z()) ? Integer.MIN_VALUE : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            if (COUIEditText.this.z()) {
                list.add(0);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            if (i != 0 || !COUIEditText.this.z()) {
                return true;
            }
            COUIEditText.this.I();
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setContentDescription(COUIEditText.this.v);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (i == 0) {
                accessibilityNodeInfoCompat.setContentDescription(COUIEditText.this.v);
                accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                accessibilityNodeInfoCompat.addAction(16);
            }
            accessibilityNodeInfoCompat.setBoundsInParent(a(i));
        }
    }

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new a();
        String mText;

        public class a implements Parcelable.Creator<COUISavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public COUISavedState createFromParcel(Parcel parcel) {
                return new COUISavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public COUISavedState[] newArray(int i) {
                return new COUISavedState[i];
            }
        }

        public /* synthetic */ COUISavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            this.mText = parcel.readString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.mText);
        }

        public COUISavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private COUISavedState(Parcel parcel) {
            super(parcel);
            this.mText = parcel.readString();
        }
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIEditText.this.setCompoundDrawables(null, null, null, null);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIEditText cOUIEditText = COUIEditText.this;
            cOUIEditText.setCompoundDrawables(null, null, cOUIEditText.m, null);
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIEditText.this.v0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            COUIEditText.this.invalidate();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIEditText.this.u0 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            COUIEditText.this.invalidate();
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIEditText.this.i.T(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public class f implements TextWatcher {
        public f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            COUIEditText cOUIEditText = COUIEditText.this;
            cOUIEditText.P(cOUIEditText.hasFocus());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public /* synthetic */ f(COUIEditText cOUIEditText, a aVar) {
            this();
        }
    }

    public interface g {
    }

    public interface h {
        void a(boolean z);

        void b(boolean z);
    }

    public interface i {
    }

    public interface j {
    }

    public COUIEditText(Context context) {
        this(context, null);
    }

    private boolean F() {
        return getLayoutDirection() == 1;
    }

    private int getBoundsTop() {
        int i2 = this.D;
        if (i2 == 1) {
            return this.x0;
        }
        if (i2 == 2 || i2 == 3) {
            return (int) (this.i.q() / 2.0f);
        }
        return 0;
    }

    private Drawable getBoxBackground() {
        int i2 = this.D;
        if (i2 == 1 || i2 == 2) {
            return this.B;
        }
        return null;
    }

    private float[] getCornerRadiiAsArray() {
        float f2 = this.F;
        float f3 = this.E;
        float f4 = this.H;
        float f5 = this.G;
        return new float[]{f2, f2, f3, f3, f4, f4, f5, f5};
    }

    private int getModePaddingTop() {
        int iY;
        int iQ;
        int i2 = this.D;
        if (i2 == 1) {
            iY = this.x0 + ((int) this.i.y());
            iQ = this.z0;
        } else {
            if (i2 != 2 && i2 != 3) {
                return 0;
            }
            iY = this.w0;
            iQ = (int) (this.i.q() / 2.0f);
        }
        return iY + iQ;
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.z)) {
            return;
        }
        if (Locale.getDefault().getLanguage().equals("my")) {
            this.z = charSequence;
            super.setHint(charSequence);
            this.i.Z(null);
            return;
        }
        this.z = charSequence;
        this.i.Z(charSequence);
        if (!this.h0) {
            J();
        }
        com.coui.appcompat.edittext.b bVar = this.K0;
        if (bVar != null) {
            bVar.I(this.i);
        }
        setContentDescription(charSequence);
    }

    private boolean x(Rect rect) {
        int compoundPaddingLeft = F() ? (getCompoundPaddingLeft() - this.A0) - getCompoundDrawablePadding() : (getWidth() - getCompoundPaddingRight()) + getCompoundDrawablePadding();
        int i2 = this.A0 + compoundPaddingLeft;
        int height = ((((getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom()) - this.A0) / 2) + getCompoundPaddingTop();
        rect.set(compoundPaddingLeft, height, i2, this.A0 + height);
        return true;
    }

    public final boolean A(String str) {
        if (str == null) {
            return false;
        }
        return TextUtils.isEmpty(str);
    }

    public boolean B() {
        return this.K0.u();
    }

    public boolean C() {
        return this.p;
    }

    public final boolean D() {
        return (getGravity() & 7) == 1;
    }

    public boolean E() {
        return this.y;
    }

    public boolean G() {
        return this.I0;
    }

    public final void H() {
        r();
        U();
    }

    public void I() {
        Editable text = getText();
        text.delete(0, text.length());
    }

    public final void J() {
        if (v()) {
            RectF rectF = this.Q;
            this.i.n(rectF);
            q(rectF);
            ((com.coui.appcompat.edittext.a) this.B).h(rectF);
        }
    }

    public void K() throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes;
        Drawable drawable;
        String resourceTypeName = getResources().getResourceTypeName(this.l);
        if ("attr".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIEditText, this.l, 0);
        } else if (!"style".equals(resourceTypeName)) {
            return;
        } else {
            typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIEditText, 0, this.l);
        }
        int i2 = R$styleable.COUIEditText_android_textColorHint;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(i2);
            this.R = colorStateList;
            this.W = colorStateList;
            if (colorStateList == null) {
                this.R = getHintTextColors();
            }
        }
        this.g0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIEditText_couiEditTextErrorColor, zb2.a(getContext(), R$attr.couiColorErrorTextBg));
        this.e0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIEditText_couiStrokeColor, zb2.b(getContext(), R$attr.couiColorPrimary, 0));
        this.d0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIEditText_couiDefaultStrokeColor, 0);
        this.f0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIEditText_couiDisabledStrokeColor, 0);
        this.K0.B(this.g0);
        this.q0.setColor(this.d0);
        this.f84r0.setColor(this.f0);
        this.p0.setColor(this.e0);
        this.m = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconNormal);
        this.n = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconPressed);
        Drawable drawable2 = this.m;
        if (drawable2 != null) {
            this.A0 = drawable2.getIntrinsicWidth();
            int intrinsicHeight = this.m.getIntrinsicHeight();
            this.B0 = intrinsicHeight;
            this.m.setBounds(0, 0, this.A0, intrinsicHeight);
        }
        Drawable drawable3 = this.n;
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, this.A0, this.B0);
        }
        if (this.p && this.I0 && !TextUtils.isEmpty(getText()) && hasFocus() && this.q && (drawable = this.m) != null) {
            setCompoundDrawables(null, null, drawable, null);
        }
        V();
        typedArrayObtainStyledAttributes.recycle();
        invalidate();
    }

    public final void L() {
        if (this.D == 2 && this.e0 == 0) {
            this.e0 = this.W.getColorForState(getDrawableState(), this.W.getDefaultColor());
        }
    }

    public void M(int i2, ColorStateList colorStateList) {
        this.i.M(i2, colorStateList);
        this.W = this.i.o();
        Q(false);
        this.K0.A(i2, colorStateList);
    }

    public final void N() {
        H();
        this.i.S(getTextSize());
        int gravity = getGravity();
        this.i.O((gravity & ErrorInfo.OC_OPTION_ERROR_DIR) | 48);
        this.i.R(gravity);
        if (this.R == null) {
            this.R = getHintTextColors();
        }
        boolean zEquals = Locale.getDefault().getLanguage().equals("my");
        if (!zEquals) {
            setHint(this.y ? null : "");
        }
        if (TextUtils.isEmpty(this.z) && !zEquals) {
            CharSequence hint = getHint();
            this.x = hint;
            setTopHint(hint);
            setHint(this.y ? null : "");
        }
        this.A = !zEquals;
        R(false, true);
        if (this.y) {
            T();
        }
    }

    public final void O() {
        if (isFocused()) {
            if (this.C0) {
                setText(this.E0);
                setSelection(this.F0 >= getSelectionEnd() ? getSelectionEnd() : this.F0);
            }
            this.C0 = false;
            return;
        }
        if (this.t0.measureText(String.valueOf(getText())) <= getWidth() || this.C0) {
            return;
        }
        this.E0 = String.valueOf(getText());
        this.C0 = true;
        setText(TextUtils.ellipsize(getText(), this.t0, getWidth(), TextUtils.TruncateAt.END));
        if (this.n0) {
            setErrorState(true);
        }
    }

    public final void P(boolean z) {
        if (TextUtils.isEmpty(getText().toString())) {
            if (D()) {
                setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
            }
            if (this.q) {
                setCompoundDrawables(null, null, null, null);
            } else {
                post(this.L0);
            }
            this.q = false;
            return;
        }
        if (!z) {
            if (this.q) {
                if (D()) {
                    setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
                }
                post(this.L0);
                this.q = false;
                return;
            }
            return;
        }
        if (this.m == null || this.q) {
            return;
        }
        if (D()) {
            setPaddingRelative(this.A0 + getCompoundDrawablePadding(), getPaddingTop(), getPaddingEnd(), getPaddingBottom());
        }
        if (C() && this.I0) {
            post(this.M0);
        }
        this.q = true;
    }

    public void Q(boolean z) {
        R(z, false);
    }

    public final void R(boolean z, boolean z2) {
        a.C0174a c0174a;
        ColorStateList colorStateList;
        boolean zIsEnabled = isEnabled();
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (this.R != null) {
            this.R = getHintTextColors();
            a.C0174a c0174a2 = this.i;
            if (c0174a2 != null) {
                c0174a2.N(this.W);
                this.i.Q(this.R);
            }
        }
        a.C0174a c0174a3 = this.i;
        if (c0174a3 != null) {
            if (!zIsEnabled) {
                c0174a3.N(ColorStateList.valueOf(this.f0));
                this.i.Q(ColorStateList.valueOf(this.f0));
            } else if (hasFocus() && (colorStateList = this.W) != null) {
                this.i.N(colorStateList);
            }
        }
        if (!zIsEmpty || (isEnabled() && hasFocus())) {
            if (z2 || this.h0) {
                u(z);
            }
        } else if ((z2 || !this.h0) && E()) {
            w(z);
        }
        com.coui.appcompat.edittext.b bVar = this.K0;
        if (bVar == null || (c0174a = this.i) == null) {
            return;
        }
        bVar.K(c0174a);
    }

    public final void S() {
        if (this.D != 1) {
            return;
        }
        if (!isEnabled()) {
            this.v0 = 0.0f;
            return;
        }
        if (hasFocus()) {
            if (this.o0) {
                return;
            }
            o();
        } else if (this.o0) {
            n();
        }
    }

    public final void T() {
        ViewCompat.setPaddingRelative(this, F() ? getPaddingRight() : getPaddingLeft(), getModePaddingTop(), F() ? getPaddingLeft() : getPaddingRight(), getPaddingBottom());
    }

    public final void U() {
        if (this.D == 0 || this.B == null || getRight() == 0) {
            return;
        }
        this.B.setBounds(0, getBoundsTop(), getWidth(), getHeight());
        p();
    }

    public final void V() {
        int i2;
        if (this.B == null || (i2 = this.D) == 0 || i2 != 2) {
            return;
        }
        if (!isEnabled()) {
            this.M = this.f0;
        } else if (hasFocus()) {
            this.M = this.e0;
        } else {
            this.M = this.d0;
        }
        p();
    }

    public void addOnErrorStateChangedListener(h hVar) {
        this.K0.addOnErrorStateChangedListener(hVar);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        AccessibilityTouchHelper accessibilityTouchHelper;
        if (z() && (accessibilityTouchHelper = this.u) != null && accessibilityTouchHelper.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void dispatchStartTemporaryDetach() {
        super.dispatchStartTemporaryDetach();
        if (this.t) {
            onStartTemporaryDetach();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (getMaxLines() < 2 && this.D0) {
            O();
        }
        if (getHintTextColors() != this.R) {
            Q(false);
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.y || getText().length() == 0) {
            this.i.k(canvas);
        } else {
            canvas.drawText(" ", 0.0f, 0.0f, this.s0);
        }
        if (this.B != null && this.D == 2) {
            if (getScrollX() != 0) {
                U();
            }
            if (this.K0.u()) {
                this.K0.n(canvas, this.B, this.M);
            } else {
                this.B.draw(canvas);
            }
        }
        if (this.D == 1) {
            int height = getHeight();
            this.p0.setAlpha(this.u0);
            if (isEnabled()) {
                if (this.K0.u()) {
                    this.K0.m(canvas, height, getWidth(), (int) (this.v0 * getWidth()), this.q0, this.p0);
                } else {
                    if (!this.J0) {
                        canvas.drawRect(0.0f, height - this.I, getWidth(), height, this.q0);
                    }
                    if (hasFocus()) {
                        canvas.drawRect(0.0f, height - this.L, this.v0 * getWidth(), height, this.p0);
                    }
                }
            } else if (!this.J0) {
                canvas.drawRect(0.0f, height - this.I, getWidth(), height, this.f84r0);
            }
        }
        canvas.restoreToCount(iSave);
        super.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawableStateChanged() {
        boolean zY;
        if (this.m0) {
            return;
        }
        this.m0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        if (this.y) {
            Q(ViewCompat.isLaidOut(this) && isEnabled());
        } else {
            Q(false);
        }
        S();
        if (this.y) {
            U();
            V();
            a.C0174a c0174a = this.i;
            if (c0174a != null) {
                zY = c0174a.Y(drawableState);
                this.K0.o(drawableState);
            } else {
                zY = false;
            }
        }
        if (zY) {
            invalidate();
        }
        this.m0 = false;
    }

    public Rect getBackgroundRect() {
        int i2 = this.D;
        if ((i2 == 1 || i2 == 2 || i2 == 3) && getBoxBackground() != null) {
            getBoxBackground().getBounds();
        }
        return null;
    }

    public int getBoxStrokeColor() {
        return this.e0;
    }

    public String getCouiEditTexttNoEllipsisText() {
        return this.C0 ? this.E0 : String.valueOf(getText());
    }

    public int getDeleteButtonLeft() {
        Drawable drawable = this.m;
        return ((getRight() - getLeft()) - getPaddingRight()) - (drawable != null ? drawable.getIntrinsicWidth() : 0);
    }

    public int getDeleteIconWidth() {
        return this.A0;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        if (this.y) {
            return this.z;
        }
        return null;
    }

    public int getLabelMarginTop() {
        if (this.y) {
            return (int) (this.i.q() / 2.0f);
        }
        return 0;
    }

    public j getTextDeleteListener() {
        return null;
    }

    public final void m(float f2) {
        if (this.i.x() == f2) {
            return;
        }
        if (this.j0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.j0 = valueAnimator;
            valueAnimator.setInterpolator(this.j);
            this.j0.setDuration(200L);
            this.j0.addUpdateListener(new e());
        }
        this.j0.setFloatValues(this.i.x(), f2);
        this.j0.start();
    }

    public final void n() {
        if (this.l0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.l0 = valueAnimator;
            valueAnimator.setInterpolator(this.k);
            this.l0.setDuration(250L);
            this.l0.addUpdateListener(new d());
        }
        this.l0.setIntValues(255, 0);
        this.l0.start();
        this.o0 = false;
    }

    public final void o() {
        if (this.k0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.k0 = valueAnimator;
            valueAnimator.setInterpolator(this.k);
            this.k0.setDuration(250L);
            this.k0.addUpdateListener(new c());
        }
        this.u0 = 255;
        this.k0.setFloatValues(0.0f, 1.0f);
        ValueAnimator valueAnimator2 = this.l0;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.l0.cancel();
        }
        this.k0.start();
        this.o0 = true;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    @Nullable
    public InputConnection onCreateInputConnection(@NonNull EditorInfo editorInfo) {
        return super.onCreateInputConnection(editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.K0.w(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        if (this.p) {
            P(z);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.G0;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z);
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (!this.p || i2 != 67) {
            return super.onKeyDown(i2, keyEvent);
        }
        super.onKeyDown(i2, keyEvent);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.B != null) {
            U();
        }
        if (this.y) {
            T();
        }
        int compoundPaddingLeft = getCompoundPaddingLeft();
        int width = getWidth() - getCompoundPaddingRight();
        int iS = s();
        this.i.P(compoundPaddingLeft, getCompoundPaddingTop(), width, getHeight() - getCompoundPaddingBottom());
        this.i.L(compoundPaddingLeft, iS, width, getHeight() - getCompoundPaddingBottom());
        this.i.J();
        if (v() && !this.h0) {
            J();
        }
        this.K0.x(this.i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        String str;
        if (getMaxLines() < 2 && this.D0 && (parcelable instanceof COUISavedState) && (str = ((COUISavedState) parcelable).mText) != null) {
            setText(str);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (getMaxLines() >= 2 || !this.D0 || isFocused()) {
            return parcelableOnSaveInstanceState;
        }
        COUISavedState cOUISavedState = new COUISavedState(parcelableOnSaveInstanceState);
        cOUISavedState.mText = getCouiEditTexttNoEllipsisText();
        return cOUISavedState;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.I0 && this.p && !TextUtils.isEmpty(getText()) && hasFocus()) {
            Rect rect = new Rect();
            boolean z = x(rect) && rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
            if (this.q && z) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.o = true;
                    return true;
                }
                if (action != 1) {
                    if (action == 2 && this.o) {
                        return true;
                    }
                } else if (this.o) {
                    I();
                    this.o = false;
                    return true;
                }
            }
        }
        View.OnTouchListener onTouchListener = this.H0;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, motionEvent);
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        this.F0 = getSelectionEnd();
        return zOnTouchEvent;
    }

    public final void p() {
        int i2;
        if (this.B == null) {
            return;
        }
        L();
        int i3 = this.I;
        if (i3 > -1 && (i2 = this.M) != 0) {
            this.B.setStroke(i3, i2);
        }
        this.B.setCornerRadii(getCornerRadiiAsArray());
        invalidate();
    }

    public final void q(RectF rectF) {
        float f2 = rectF.left;
        int i2 = this.C;
        rectF.left = f2 - i2;
        rectF.top -= i2;
        rectF.right += i2;
        rectF.bottom += i2;
    }

    public final void r() {
        int i2 = this.D;
        if (i2 == 0) {
            this.B = null;
            return;
        }
        if (i2 == 2 && this.y && !(this.B instanceof com.coui.appcompat.edittext.a)) {
            this.B = new com.coui.appcompat.edittext.a();
        } else if (this.B == null) {
            this.B = new GradientDrawable();
        }
    }

    public void removeOnErrorStateChangedListener(h hVar) {
        this.K0.removeOnErrorStateChangedListener(hVar);
    }

    public final int s() {
        int i2 = this.D;
        if (i2 == 1) {
            if (getBoxBackground() != null) {
                return getBoxBackground().getBounds().top;
            }
            return 0;
        }
        if (i2 != 2 && i2 != 3) {
            return getPaddingTop();
        }
        if (getBoxBackground() != null) {
            return getBoxBackground().getBounds().top - getLabelMarginTop();
        }
        return 0;
    }

    public void setBoxBackgroundMode(int i2) {
        if (i2 == this.D) {
            return;
        }
        this.D = i2;
        H();
    }

    public void setBoxStrokeColor(int i2) {
        if (this.e0 != i2) {
            this.e0 = i2;
            this.p0.setColor(i2);
            V();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        if (drawable3 != null) {
            this.r = drawable3.getBounds().width();
        } else {
            this.r = 0;
        }
    }

    public void setCouiEditTexttNoEllipsisText(String str) {
        this.E0 = str;
        setText(str);
    }

    public void setCustomEditTextOnTouchListener(View.OnTouchListener onTouchListener) {
        this.H0 = onTouchListener;
    }

    public void setDefaultStrokeColor(int i2) {
        if (this.d0 != i2) {
            this.d0 = i2;
            this.q0.setColor(i2);
            V();
        }
    }

    public void setDisabledStrokeColor(int i2) {
        if (this.f0 != i2) {
            this.f0 = i2;
            this.f84r0.setColor(i2);
            V();
        }
    }

    public void setEditFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.G0 = onFocusChangeListener;
    }

    public void setEditTextColor(int i2) {
        setTextColor(i2);
        this.K0.J(getTextColors());
    }

    public void setEditTextDeleteIconNormal(Drawable drawable) {
        if (drawable != null) {
            this.m = drawable;
            this.A0 = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.m.getIntrinsicHeight();
            this.B0 = intrinsicHeight;
            this.m.setBounds(0, 0, this.A0, intrinsicHeight);
            invalidate();
        }
    }

    public void setEditTextDeleteIconPressed(Drawable drawable) {
        if (drawable != null) {
            this.n = drawable;
            drawable.setBounds(0, 0, this.A0, this.B0);
            invalidate();
        }
    }

    public void setEditTextErrorColor(int i2) {
        if (i2 != this.g0) {
            this.g0 = i2;
            this.K0.B(i2);
            invalidate();
        }
    }

    public void setErrorState(boolean z) {
        this.n0 = z;
        this.K0.C(z);
    }

    public void setFastDeletable(boolean z) {
        if (this.p != z) {
            this.p = z;
            if (z && this.w == null) {
                f fVar = new f(this, null);
                this.w = fVar;
                addTextChangedListener(fVar);
            }
        }
    }

    public void setHintEnabled(boolean z) {
        if (z != this.y) {
            this.y = z;
            if (!z) {
                this.A = false;
                if (!TextUtils.isEmpty(this.z) && TextUtils.isEmpty(getHint())) {
                    setHint(this.z);
                }
                setHintInternal(null);
                return;
            }
            CharSequence hint = getHint();
            if (!TextUtils.isEmpty(hint)) {
                if (TextUtils.isEmpty(this.z)) {
                    setTopHint(hint);
                }
                setHint((CharSequence) null);
            }
            this.A = true;
        }
    }

    public void setInputConnectionListener(g gVar) {
    }

    public void setIsEllipsisEnabled(boolean z) {
        this.D0 = z;
    }

    public void setJustShowFocusLine(boolean z) {
        this.J0 = z;
    }

    public void setOnTextDeletedListener(j jVar) {
    }

    public void setShowDeleteIcon(boolean z) {
        this.I0 = z;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        Selection.setSelection(getText(), length());
    }

    public void setTextDeletedListener(i iVar) {
    }

    public void setTopHint(CharSequence charSequence) {
        setHintInternal(charSequence);
    }

    public void setmHintAnimationEnabled(boolean z) {
        this.i0 = z;
    }

    public final void t() {
        if (v()) {
            ((com.coui.appcompat.edittext.a) this.B).e();
        }
    }

    public final void u(boolean z) {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.j0.cancel();
        }
        if (z && this.i0) {
            m(1.0f);
        } else {
            this.i.T(1.0f);
        }
        this.h0 = false;
        if (v()) {
            J();
        }
    }

    public final boolean v() {
        return this.y && !TextUtils.isEmpty(this.z) && (this.B instanceof com.coui.appcompat.edittext.a);
    }

    public final void w(boolean z) {
        if (this.B != null) {
            Log.d("COUIEditText", "mBoxBackground: " + this.B.getBounds());
        }
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.j0.cancel();
        }
        if (z && this.i0) {
            m(0.0f);
        } else {
            this.i.T(0.0f);
        }
        if (v() && ((com.coui.appcompat.edittext.a) this.B).b()) {
            t();
        }
        this.h0 = true;
    }

    public final void y(Context context, AttributeSet attributeSet, int i2) {
        this.i.a0(new md2());
        this.i.X(new md2());
        this.i.O(8388659);
        this.j = new yd2();
        this.k = new kd2();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIEditText, i2, R$style.Widget_COUI_EditText_HintAnim_Line);
        this.y = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiHintEnabled, false);
        setTopHint(typedArrayObtainStyledAttributes.getText(R$styleable.COUIEditText_android_hint));
        if (this.y) {
            this.i0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiHintAnimationEnabled, true);
        }
        this.w0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIEditText_rectModePaddingTop, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIEditText_cornerRadius, 0.0f);
        this.E = dimension;
        this.F = dimension;
        this.G = dimension;
        this.H = dimension;
        this.e0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIEditText_couiStrokeColor, zb2.b(context, R$attr.couiColorPrimary, 0));
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEditText_couiStrokeWidth, 0);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEditText_couiFocusStrokeWidth, this.L);
        this.y0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding);
        if (this.y) {
            this.C = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_label_cutout_padding);
            this.x0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_top);
            this.z0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_middle);
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIEditText_couiBackgroundMode, 0);
        setBoxBackgroundMode(i3);
        if (this.D != 0) {
            setBackgroundDrawable(null);
        }
        int i4 = R$styleable.COUIEditText_android_textColorHint;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(i4);
            this.R = colorStateList;
            this.W = colorStateList;
        }
        this.d0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIEditText_couiDefaultStrokeColor, 0);
        this.f0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIEditText_couiDisabledStrokeColor, 0);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUIEditText_couiEditTextNoEllipsisText);
        this.E0 = string;
        setText(string);
        M(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEditText_collapsedTextSize, 0), typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIEditText_collapsedTextColor));
        if (i3 == 2) {
            this.i.b0(Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.s0 = new Paint();
        TextPaint textPaint = new TextPaint();
        this.t0 = textPaint;
        textPaint.setTextSize(getTextSize());
        Paint paint = new Paint();
        this.q0 = paint;
        paint.setColor(this.d0);
        Paint paint2 = new Paint();
        this.f84r0 = paint2;
        paint2.setColor(this.f0);
        Paint paint3 = new Paint();
        this.p0 = paint3;
        paint3.setColor(this.e0);
        N();
    }

    public boolean z() {
        return this.p && !A(getText().toString()) && hasFocus();
    }

    public COUIEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    @SuppressLint({"WrongConstant"})
    public COUIEditText(Context context, AttributeSet attributeSet, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i2);
        a.C0174a c0174a = new a.C0174a(this);
        this.i = c0174a;
        this.o = false;
        this.p = false;
        this.q = false;
        this.t = false;
        this.v = null;
        this.w = null;
        this.I = 1;
        this.L = 3;
        this.Q = new RectF();
        this.C0 = false;
        this.D0 = false;
        this.E0 = "";
        this.F0 = 0;
        this.I0 = true;
        this.J0 = false;
        this.L0 = new a();
        this.M0 = new b();
        if (attributeSet != null) {
            this.l = attributeSet.getStyleAttribute();
        }
        if (this.l == 0) {
            this.l = i2;
        }
        this.s = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIEditText, i2, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_quickDelete, false);
        this.g0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIEditText_couiEditTextErrorColor, zb2.a(context, R$attr.couiColorErrorTextBg));
        this.m = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconNormal);
        this.n = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconPressed);
        this.D0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiEditTextIsEllipsis, true);
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIEditText_couiEditTextHintLines, 1);
        c0174a.U(i3);
        typedArrayObtainStyledAttributes.recycle();
        setFastDeletable(z);
        Drawable drawable = this.m;
        if (drawable != null) {
            this.A0 = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.m.getIntrinsicHeight();
            this.B0 = intrinsicHeight;
            this.m.setBounds(0, 0, this.A0, intrinsicHeight);
        }
        Drawable drawable2 = this.n;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.A0, this.B0);
        }
        c0174a.V(context.getResources().getDimensionPixelSize(R$dimen.coui_edit_text_hint_start_padding));
        AccessibilityTouchHelper accessibilityTouchHelper = new AccessibilityTouchHelper(this);
        this.u = accessibilityTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, accessibilityTouchHelper);
        ViewCompat.setImportantForAccessibility(this, 1);
        this.v = this.s.getString(R$string.coui_slide_delete);
        this.u.invalidateRoot();
        this.K0 = new com.coui.appcompat.edittext.b(this, i3);
        y(context, attributeSet, i2);
        this.K0.s(this.g0, this.L, this.D, getCornerRadiiAsArray(), c0174a);
    }
}
