package com.coui.appcompat.checkbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewDebug;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.content.res.ResourcesCompat;
import com.oplus.aiunit.vision.ai2;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.wd2;
import com.oplus.aiunit.vision.yg2;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$string;
import com.support.appcompat.R$styleable;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class COUICheckBox extends AppCompatButton implements Checkable {
    public static final boolean u;
    public static final int[] v;
    public static final int[] w;
    public static final Rect x;
    public int i;
    public int j;
    public int k;
    public yg2 l;
    public wd2 m;
    public final AtomicBoolean n;
    public boolean o;
    public Drawable p;
    public c q;
    public int r;
    public AccessibilityManager s;
    public int t;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int mState;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public String toString() {
            return "CompoundButton.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " state=" + this.mState + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.mState));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.mState = 0;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.mState = 0;
            this.mState = ((Integer) parcel.readValue(null)).intValue();
        }
    }

    public static class b implements Runnable {
        public final WeakReference<COUICheckBox> i;
        public final AttributeSet j;
        public final int k;

        public b(COUICheckBox cOUICheckBox, AttributeSet attributeSet, int i) {
            this.i = new WeakReference<>(cOUICheckBox);
            this.j = attributeSet;
            this.k = i;
        }

        public final void b(final COUICheckBox cOUICheckBox, final Drawable drawable) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                cOUICheckBox.f(drawable);
            } else {
                cOUICheckBox.postOnAnimation(new Runnable() { // from class: com.oplus.aiunit.vision.wa2
                    @Override // java.lang.Runnable
                    public final void run() {
                        cOUICheckBox.f(drawable);
                    }
                });
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            COUICheckBox cOUICheckBox = this.i.get();
            if (cOUICheckBox != null && cOUICheckBox.k()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (COUICheckBox.u) {
                    Log.d("COUICheckBox", "runnable run, current thread = " + Thread.currentThread() + " start time = " + jCurrentTimeMillis);
                }
                TypedArray typedArrayObtainStyledAttributes = cOUICheckBox.getContext().obtainStyledAttributes(this.j, R$styleable.COUICheckBox, this.k, 0);
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUICheckBox_couiButton);
                if (drawable != null) {
                    b(cOUICheckBox, drawable);
                }
                if (COUICheckBox.u) {
                    Log.d("COUICheckBox", "end time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    public interface c {
        void a(COUICheckBox cOUICheckBox, int i);
    }

    static {
        u = sd2.b || sd2.e("COUICheckBox", 3);
        v = new int[]{R$attr.coui_state_allSelect};
        w = new int[]{R$attr.coui_state_partSelect};
        x = new Rect();
    }

    public COUICheckBox(Context context) {
        this(context, null);
    }

    private CharSequence getButtonStateDescription() {
        int i = this.i;
        return i == 2 ? getContext().getResources().getString(R$string.coui_accessibility_checked) : i == 0 ? getContext().getResources().getString(R$string.coui_accessibility_unchecked) : getContext().getResources().getString(R$string.coui_accessibility_partchecked);
    }

    private void i() {
        wd2 wd2Var = new wd2(getContext());
        this.m = wd2Var;
        wd2Var.u(wd2.s(getContext(), 1));
        yg2 yg2Var = new yg2(new Drawable[]{getBackground() == null ? new ColorDrawable(0) : getBackground(), this.m});
        this.l = yg2Var;
        super.setBackground(yg2Var);
        cc2.c(this, false);
    }

    public final void d(Runnable runnable) {
        ai2.e().i(runnable);
        postDelayed(runnable, 100L);
        g(this.j);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            setHovered(true);
        }
        if (motionEvent.getActionMasked() == 10 && isHovered()) {
            setHovered(false);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        l();
        e();
        h();
        super.draw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.p != null) {
            this.p.setState(getDrawableState());
            invalidate();
        }
    }

    public final void e() {
        if (isFocusable() || isClickable()) {
            this.m.p(true);
        } else {
            this.m.p(false);
        }
    }

    public final void f(@NonNull Drawable drawable) {
        setButtonDrawable(drawable);
        j(drawable, this.j);
        int i = this.j;
        this.j = -1;
        setState(i);
    }

    public final void g(int i) {
        int i2 = i != 0 ? i != 1 ? i != 2 ? -1 : isEnabled() ? R$drawable.coui_btn_check_on_normal : R$drawable.coui_btn_check_on_disabled : isEnabled() ? R$drawable.coui_btn_part_check_on_normal : R$drawable.coui_btn_part_check_on_disabled : isEnabled() ? R$drawable.coui_btn_check_off_normal : R$drawable.coui_btn_check_off_disabled;
        if (i2 != -1) {
            setButtonDrawable(i2);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "android.widget.CompoundButton";
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        Drawable drawable;
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        if (ViewUtils.isLayoutRtl(this) || (drawable = this.p) == null) {
            return compoundPaddingLeft;
        }
        int intrinsicWidth = compoundPaddingLeft + drawable.getIntrinsicWidth();
        return !TextUtils.isEmpty(getText()) ? intrinsicWidth + this.t : intrinsicWidth;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Drawable drawable;
        int compoundPaddingRight = super.getCompoundPaddingRight();
        if (!ViewUtils.isLayoutRtl(this) || (drawable = this.p) == null) {
            return compoundPaddingRight;
        }
        int intrinsicWidth = compoundPaddingRight + drawable.getIntrinsicWidth();
        return !TextUtils.isEmpty(getText()) ? intrinsicWidth + this.t : intrinsicWidth;
    }

    @ViewDebug.ExportedProperty
    public int getState() {
        return this.i;
    }

    public final void h() {
        this.l.setBounds(x);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return getState() == 2;
    }

    public final void j(Drawable drawable, int i) {
        if (i == 1) {
            drawable.setState(w);
        } else if (i == 2) {
            drawable.setState(v);
        }
        drawable.jumpToCurrentState();
    }

    @Override // android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final boolean k() {
        return this.n.compareAndSet(false, true);
    }

    public final void l() {
        Drawable drawable = this.p;
        if (drawable != null) {
            int gravity = getGravity() & 112;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int height = gravity != 16 ? gravity != 80 ? 0 : getHeight() - intrinsicHeight : (getHeight() - intrinsicHeight) / 2;
            x.set(ViewUtils.isLayoutRtl(this) ? (getWidth() - intrinsicWidth) - getPaddingRight() : getPaddingLeft(), height, ViewUtils.isLayoutRtl(this) ? getWidth() - getPaddingRight() : intrinsicWidth + getPaddingLeft(), intrinsicHeight + height);
        }
    }

    public final void m() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        if (this.s == null) {
            this.s = (AccessibilityManager) getContext().getSystemService("accessibility");
        }
        if (this.s.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(2048);
            accessibilityEventObtain.setContentChangeTypes(64);
            sendAccessibilityEventUnchecked(accessibilityEventObtain);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (getState() == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, w);
        }
        if (getState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, v);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Drawable drawable = this.p;
        if (drawable != null) {
            Rect rect = x;
            drawable.setBounds(rect);
            drawable.draw(canvas);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (this.i == 2) {
            accessibilityEvent.setChecked(true);
        } else {
            accessibilityEvent.setChecked(false);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCheckable(true);
        if (this.i == 2) {
            accessibilityNodeInfo.setChecked(true);
        } else {
            accessibilityNodeInfo.setChecked(false);
        }
        accessibilityNodeInfo.setClassName("android.widget.CompoundButton");
        if (Build.VERSION.SDK_INT >= 30) {
            accessibilityNodeInfo.setStateDescription(getButtonStateDescription());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setState(savedState.mState);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mState = getState();
        return savedState;
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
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

    public void setButtonDrawable(int i) {
        if (i == 0 || i != this.k) {
            this.k = i;
            setButtonDrawable(i != 0 ? ResourcesCompat.getDrawable(getResources(), this.k, getContext().getTheme()) : null);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (z) {
            setState(2);
        } else {
            setState(0);
        }
    }

    public void setOnStateChangeListener(c cVar) {
        this.q = cVar;
    }

    public void setState(int i) {
        if (this.j != -1) {
            this.j = i;
            g(i);
            return;
        }
        if (this.i != i) {
            this.i = i;
            refreshDrawableState();
            if (this.o) {
                return;
            }
            this.o = true;
            c cVar = this.q;
            if (cVar != null) {
                cVar.a(this, this.i);
            }
            this.o = false;
            m();
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setState(this.i >= 2 ? 0 : 2);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.p;
    }

    public COUICheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiCheckBoxStyle);
    }

    public COUICheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = new AtomicBoolean(false);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.r = attributeSet.getStyleAttribute();
        } else {
            this.r = i;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBox, i, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICheckBox_couiAsyncLoad, false);
        int i2 = R$styleable.COUICheckBox_couiButton;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i2, -1);
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICheckBox_couiCheckBoxState, 0);
        this.j = integer;
        if (u) {
            StringBuilder sb = new StringBuilder();
            sb.append("asyncLoad = ");
            sb.append(z);
            sb.append(" drawable check = ");
            sb.append(resourceId == R$drawable.coui_checkbox_state);
            sb.append(" thread check = ");
            sb.append(Looper.getMainLooper() == Looper.myLooper());
            Log.d("COUICheckBox", sb.toString());
        }
        if (z && resourceId == R$drawable.coui_checkbox_state && Looper.getMainLooper() == Looper.myLooper()) {
            d(new b(this, attributeSet, i));
        } else {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(i2);
            if (drawable != null) {
                setButtonDrawable(drawable);
                this.j = -1;
                setState(integer);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            this.r = styleAttribute;
            if (styleAttribute == 0) {
                this.r = i;
            }
        } else {
            this.r = i;
        }
        i();
        this.t = getContext().getResources().getDimensionPixelSize(R$dimen.coui_checkbox_margin_between_text_drawable);
    }

    public void setButtonDrawable(Drawable drawable) {
        if (drawable != null) {
            Drawable drawable2 = this.p;
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.p);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
            this.p = drawable;
            drawable.setState(null);
            setMinHeight(this.p.getIntrinsicHeight());
        }
        refreshDrawableState();
    }
}
