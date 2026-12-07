package com.heytap.sporthealth.blib.weiget.player;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.kd2;
import com.support.seekbar.R$attr;
import com.support.seekbar.R$styleable;
import java.util.List;

/* loaded from: classes10.dex */
public class MSeekBar extends COUISeekBar {
    public static final int k2 = Color.argb(12, 0, 0, 0);
    public static final int l2 = Color.parseColor("#FF2AD181");
    public static final int m2 = Color.argb(76, 255, 255, 255);
    public int F1;
    public float G1;
    public COUISeekBar.l H1;
    public int I1;
    public int J1;
    public int K1;
    public boolean L1;
    public boolean M1;
    public ColorStateList N1;
    public int O1;
    public int P1;
    public ColorStateList Q1;
    public ColorStateList R1;
    public ColorStateList S1;
    public float T1;
    public float U1;
    public float V1;
    public float W1;
    public float X1;
    public RectF Y1;
    public RectF Z1;
    public RectF a2;
    public float b2;
    public Paint c2;
    public ValueAnimator d2;
    public int e2;
    public PatternExploreByTouchHelper f2;
    public AccessibilityEventSender g2;
    public AccessibilityManager h2;
    public RectF i2;
    public boolean j2;

    public class AccessibilityEventSender implements Runnable {
        public final /* synthetic */ MSeekBar i;

        @Override // java.lang.Runnable
        public void run() {
            this.i.announceForAccessibility(this.i.I1 + "");
        }
    }

    public final class PatternExploreByTouchHelper extends ExploreByTouchHelper {
        public Rect i;

        public PatternExploreByTouchHelper(View view) {
            super(view);
            this.i = new Rect();
        }

        private Rect getBoundsForVirtualView(int i) {
            Rect rect = this.i;
            rect.left = 0;
            rect.top = 0;
            rect.right = MSeekBar.this.getWidth();
            rect.bottom = MSeekBar.this.getHeight();
            return rect;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            return (f < 0.0f || f > ((float) MSeekBar.this.getWidth()) || f2 < 0.0f || f2 > ((float) MSeekBar.this.getHeight())) ? -1 : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            list.add(0);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper, androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            if (MSeekBar.this.isEnabled()) {
                int progress = MSeekBar.this.getProgress();
                if (progress > 0) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
                if (progress < MSeekBar.this.getMax()) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            sendEventForVirtualView(i, 4);
            return false;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.getText().add("MSeekBar");
            accessibilityEvent.setItemCount(MSeekBar.this.K1);
            accessibilityEvent.setCurrentItemIndex(MSeekBar.this.I1);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setContentDescription(MSeekBar.this.I1 + "");
            accessibilityNodeInfoCompat.setBoundsInParent(getBoundsForVirtualView(i));
        }
    }

    public MSeekBar(Context context) {
        this(context, null);
    }

    @SuppressLint({"WrongConstant"})
    private void o0() {
        this.F1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        PatternExploreByTouchHelper patternExploreByTouchHelper = new PatternExploreByTouchHelper(this);
        this.f2 = patternExploreByTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, patternExploreByTouchHelper);
        ViewCompat.setImportantForAccessibility(this, 1);
        this.f2.invalidateRoot();
        this.h2 = (AccessibilityManager) getContext().getSystemService("accessibility");
        Paint paint = new Paint();
        this.c2 = paint;
        paint.setAntiAlias(true);
        this.c2.setDither(true);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void B0() {
        if (this.d2 == null) {
            this.d2 = new ValueAnimator();
        }
        this.d2.cancel();
        this.d2.setValues(PropertyValuesHolder.ofFloat("radius", this.X1, this.O1), PropertyValuesHolder.ofFloat("progress", this.W1, this.U1));
        this.d2.setDuration(120L);
        this.d2.setInterpolator(new kd2());
        this.d2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.heytap.sporthealth.blib.weiget.player.MSeekBar.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator == null) {
                    return;
                }
                MSeekBar.this.W1 = ((Float) valueAnimator.getAnimatedValue("progress")).floatValue();
                MSeekBar.this.X1 = ((Float) valueAnimator.getAnimatedValue("radius")).floatValue();
                MSeekBar.this.invalidate();
            }
        });
        this.d2.start();
    }

    public int U(int i) {
        return Math.max(0, Math.min(i, this.K1));
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void U0() {
        if (this.d2 == null) {
            this.d2 = new ValueAnimator();
        }
        this.d2.cancel();
        this.d2.setValues(PropertyValuesHolder.ofFloat("radius", this.X1, this.P1), PropertyValuesHolder.ofFloat("progress", this.W1, this.V1));
        this.d2.setDuration(150L);
        this.d2.setInterpolator(new kd2());
        this.d2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.heytap.sporthealth.blib.weiget.player.MSeekBar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator == null) {
                    return;
                }
                MSeekBar.this.W1 = ((Float) valueAnimator.getAnimatedValue("progress")).floatValue();
                MSeekBar.this.X1 = ((Float) valueAnimator.getAnimatedValue("radius")).floatValue();
                MSeekBar.this.invalidate();
            }
        });
        this.d2.start();
    }

    public void W0(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float f = x - this.b2;
        if (r0()) {
            f = -f;
        }
        int iU = U(this.I1 + Math.round((f / (((getWidth() - getEnd()) - (this.V1 * 2.0f)) - getStart())) * this.K1));
        int i = this.I1;
        this.I1 = iU;
        invalidate();
        int i2 = this.I1;
        if (i != i2) {
            this.b2 = x;
            COUISeekBar.l lVar = this.H1;
            if (lVar != null) {
                lVar.X6(this, i2, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void X0(MotionEvent motionEvent) {
        int paddingLeft;
        int iRound = Math.round(motionEvent.getX());
        Math.round(motionEvent.getY());
        int width = getWidth();
        int iRound2 = Math.round(((width - getEnd()) - (this.V1 * 2.0f)) - getStart());
        float f = 1.0f;
        if (r0()) {
            if (iRound > width - getPaddingRight()) {
                f = 0.0f;
            } else if (iRound >= getPaddingLeft()) {
                paddingLeft = (iRound2 - iRound) + getPaddingLeft();
                f = paddingLeft / iRound2;
            }
        } else if (iRound >= getPaddingLeft()) {
            if (iRound <= width - getPaddingRight()) {
                paddingLeft = iRound - getPaddingLeft();
                f = paddingLeft / iRound2;
            }
        }
        int i = this.I1;
        this.I1 = U(Math.round(0.0f + (f * getMax())));
        invalidate();
        int i2 = this.I1;
        if (i != i2) {
            this.b2 = iRound;
            COUISeekBar.l lVar = this.H1;
            if (lVar != null) {
                lVar.X6(this, i2, true);
            }
        }
    }

    public final float g1(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public int getEnd() {
        return getPaddingRight();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.ProgressBar
    public int getMax() {
        return this.K1;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.ProgressBar
    public int getProgress() {
        return this.I1;
    }

    @Override // android.widget.ProgressBar
    public int getSecondaryProgress() {
        return this.J1;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public int getStart() {
        return getPaddingLeft();
    }

    public final void h1() {
        int i = this.P1;
        int i2 = this.O1;
        if (i < i2) {
            this.P1 = i2;
        }
        float f = this.V1;
        float f2 = this.U1;
        if (f < f2) {
            this.V1 = f2;
        }
        this.W1 = f2;
        this.X1 = i2;
    }

    public final int i1(ColorStateList colorStateList, int i) {
        return colorStateList == null ? i : colorStateList.getColorForState(getDrawableState(), i);
    }

    public final void j1(MotionEvent motionEvent) {
        COUISeekBar.l lVar;
        this.L1 = false;
        this.M1 = false;
        this.G1 = motionEvent.getX();
        this.b2 = motionEvent.getX();
        int i = this.I1;
        float width = ((getWidth() - getEnd()) - (this.V1 * 2.0f)) - getStart();
        if (r0()) {
            int i2 = this.K1;
            this.I1 = i2 - Math.round((i2 * ((motionEvent.getX() - getStart()) - this.V1)) / width);
        } else {
            this.I1 = Math.round((this.K1 * ((motionEvent.getX() - getStart()) - this.V1)) / width);
        }
        this.I1 = U(this.I1);
        m1(motionEvent);
        U0();
        int i3 = this.I1;
        if (i == i3 || (lVar = this.H1) == null) {
            return;
        }
        lVar.X6(this, i3, true);
    }

    public void k1() {
        this.L1 = true;
        this.M1 = true;
        COUISeekBar.l lVar = this.H1;
        if (lVar != null) {
            lVar.z9(this);
        }
    }

    public void l1() {
        this.L1 = false;
        this.M1 = false;
        COUISeekBar.l lVar = this.H1;
        if (lVar != null) {
            lVar.y6(this);
        }
        this.j2 = false;
        postDelayed(new Runnable() { // from class: com.heytap.sporthealth.blib.weiget.player.MSeekBar.3
            @Override // java.lang.Runnable
            public void run() {
                MSeekBar.this.j2 = true;
            }
        }, 150L);
    }

    public final void m1(MotionEvent motionEvent) {
        setPressed(true);
        k1();
        t();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.ProgressBar, android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void onDetachedFromWindow() {
        AccessibilityEventSender accessibilityEventSender = this.g2;
        if (accessibilityEventSender != null) {
            removeCallbacks(accessibilityEventSender);
        }
        ValueAnimator valueAnimator = this.d2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.d2.cancel();
            this.d2 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        float start;
        float f;
        float f2;
        this.c2.setColor(i1(this.S1, k2));
        float start2 = (getStart() + this.V1) - this.T1;
        float width = ((getWidth() - getEnd()) - this.V1) + this.T1;
        float width2 = ((getWidth() - getEnd()) - (this.V1 * 2.0f)) - getStart();
        this.Y1.set(start2, (getHeight() >> 1) - this.T1, width, (getHeight() >> 1) + this.T1);
        RectF rectF = this.Y1;
        float f3 = this.T1;
        canvas.drawRoundRect(rectF, f3, f3, this.c2);
        if (r0()) {
            start = getStart() + this.V1 + width2;
            int i = this.K1;
            f = start - ((this.I1 * width2) / i);
            f2 = start - ((this.J1 * width2) / i);
        } else {
            start = getStart() + this.V1;
            int i2 = this.K1;
            f = ((this.I1 * width2) / i2) + start;
            f2 = start + ((this.J1 * width2) / i2);
        }
        float f4 = start;
        float fMax = Math.max(getStart() + this.V1, Math.min(getStart() + this.V1 + width2, f));
        this.c2.setColor(i1(this.R1, m2));
        RectF rectF2 = this.a2;
        RectF rectF3 = this.Y1;
        rectF2.set(f4, rectF3.top, f2, rectF3.bottom);
        canvas.drawRect(this.a2, this.c2);
        if (r0()) {
            RectF rectF4 = this.i2;
            float f5 = width - (this.T1 * 2.0f);
            RectF rectF5 = this.Y1;
            rectF4.set(f5, rectF5.top, width, rectF5.bottom);
            canvas.drawArc(this.i2, -90.0f, 180.0f, true, this.c2);
            if (this.J1 == this.K1) {
                RectF rectF6 = this.i2;
                RectF rectF7 = this.Y1;
                rectF6.set(start2, rectF7.top, (this.T1 * 2.0f) + start2, rectF7.bottom);
                canvas.drawArc(this.i2, 90.0f, 180.0f, true, this.c2);
            }
        } else {
            RectF rectF8 = this.i2;
            RectF rectF9 = this.Y1;
            rectF8.set(start2, rectF9.top, (this.T1 * 2.0f) + start2, rectF9.bottom);
            canvas.drawArc(this.i2, 90.0f, 180.0f, true, this.c2);
            if (this.J1 == this.K1) {
                RectF rectF10 = this.i2;
                float f6 = width - (this.T1 * 2.0f);
                RectF rectF11 = this.Y1;
                rectF10.set(f6, rectF11.top, width, rectF11.bottom);
                canvas.drawArc(this.i2, -90.0f, 180.0f, true, this.c2);
            }
        }
        Paint paint = this.c2;
        int i3 = l2;
        paint.setColor(i3);
        this.Z1.set(f4, (getHeight() >> 1) - this.W1, fMax, (getHeight() >> 1) + this.W1);
        RectF rectF12 = this.Z1;
        float f7 = this.W1;
        canvas.drawRoundRect(rectF12, f7, f7, this.c2);
        if (r0()) {
            RectF rectF13 = this.i2;
            float f8 = this.T1;
            float f9 = this.W1;
            RectF rectF14 = this.Z1;
            rectF13.set((width - f8) - f9, rectF14.top, (width - f8) + f9, rectF14.bottom);
            RectF rectF15 = this.i2;
            float f10 = this.W1;
            canvas.drawRoundRect(rectF15, f10, f10, this.c2);
        } else {
            RectF rectF16 = this.i2;
            float f11 = this.W1;
            RectF rectF17 = this.Z1;
            rectF16.set(f4 - f11, rectF17.top, f4 + (f11 * 2.0f), rectF17.bottom);
            RectF rectF18 = this.i2;
            float f12 = this.W1;
            canvas.drawRoundRect(rectF18, f12, f12, this.c2);
        }
        if (this.X1 != this.O1) {
            canvas.drawCircle(fMax, getHeight() >> 1, this.X1, this.c2);
            this.c2.setColor(i3);
            canvas.drawCircle(fMax, getHeight() >> 1, this.O1, this.c2);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int iRound = Math.round(this.P1 * 2.0f) + getPaddingTop() + getPaddingBottom();
        if (1073741824 != mode || size < iRound) {
            size = iRound;
        }
        setMeasuredDimension(size2, size);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.M1 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || !this.j2) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            j1(motionEvent);
        } else if (action == 1) {
            if (this.L1) {
                l1();
                setPressed(false);
            }
            B0();
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (this.L1 && this.M1) {
            int i = this.e2;
            if (i == 0) {
                W0(motionEvent);
            } else if (i == 1) {
                X0(motionEvent);
            }
        } else if (Math.abs(motionEvent.getX() - this.G1) > this.F1) {
            m1(motionEvent);
            this.b2 = motionEvent.getX();
        }
        return true;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i != this.K1) {
            this.K1 = i;
            if (this.I1 > i) {
                this.I1 = i;
            }
        }
        invalidate();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void setOnSeekBarChangeListener(COUISeekBar.l lVar) {
        this.H1 = lVar;
        super.setOnSeekBarChangeListener(lVar);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.ProgressBar
    public void setProgress(int i) {
        COUISeekBar.l lVar;
        if (i >= 0) {
            int i2 = this.I1;
            int iMax = Math.max(0, Math.min(i, this.K1));
            this.I1 = iMax;
            if (i2 != iMax && (lVar = this.H1) != null) {
                lVar.X6(this, iMax, false);
            }
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public void setSecondaryProgress(int i) {
        if (i >= 0) {
            this.J1 = Math.max(0, Math.min(i, this.K1));
            invalidate();
        }
    }

    public final void t() {
        if (getParent() instanceof ViewGroup) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    public MSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSeekBarStyle);
    }

    public MSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j2 = true;
        this.F1 = 0;
        this.I1 = 0;
        this.J1 = 0;
        this.K1 = 100;
        this.L1 = false;
        this.M1 = false;
        this.Y1 = new RectF();
        this.Z1 = new RectF();
        this.a2 = new RectF();
        this.i2 = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISeekBar, i, 0);
        this.N1 = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarThumbColor);
        int i2 = R$styleable.COUISeekBar_couiSeekBarProgressColor;
        this.Q1 = typedArrayObtainStyledAttributes.getColorStateList(i2);
        this.S1 = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarBackgroundColor);
        this.R1 = typedArrayObtainStyledAttributes.getColorStateList(i2);
        this.P1 = (int) g1(8.0f);
        this.V1 = (int) g1(4.0f);
        this.O1 = (int) g1(5.0f);
        this.U1 = (int) g1(2.0f);
        this.T1 = (int) g1(2.0f);
        typedArrayObtainStyledAttributes.recycle();
        o0();
        h1();
    }
}
