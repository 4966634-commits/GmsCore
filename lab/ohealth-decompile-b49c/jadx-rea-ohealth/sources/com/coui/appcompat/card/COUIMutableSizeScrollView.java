package com.coui.appcompat.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.support.scrollview.R$styleable;

/* loaded from: classes9.dex */
public class COUIMutableSizeScrollView extends COUIScrollView {

    /* renamed from: r0, reason: collision with root package name */
    public int f79r0;
    public final int s0;
    public final PointF t0;
    public final PointF u0;

    public COUIMutableSizeScrollView(Context context) {
        this(context, null);
    }

    public boolean C(int i, int i2) {
        if (i == 0) {
            return false;
        }
        return canScrollVertically((int) (-Math.signum(i2)));
    }

    public int getMaxHeight() {
        return this.f79r0;
    }

    @Override // com.coui.appcompat.scrollview.COUIScrollView, android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.t0.x = motionEvent.getX();
            this.t0.y = motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.coui.appcompat.scrollview.COUIScrollView, android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getChildCount() != 1) {
            return;
        }
        int measuredHeight = getChildAt(0).getMeasuredHeight();
        int i3 = this.f79r0;
        if (i3 < 0 || measuredHeight <= i3) {
            return;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.f79r0);
    }

    @Override // com.coui.appcompat.scrollview.COUIScrollView, android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 2) {
            this.u0.x = motionEvent.getX();
            this.u0.y = motionEvent.getY();
            PointF pointF = this.u0;
            float f = pointF.x;
            PointF pointF2 = this.t0;
            float f2 = f - pointF2.x;
            float f3 = pointF.y - pointF2.y;
            float fAbs = Math.abs(f2) * 0.5f;
            float fAbs2 = Math.abs(f3);
            int i = this.s0;
            if (fAbs > i || fAbs2 > i) {
                if (fAbs > fAbs2) {
                    if (C(0, (int) f2)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                } else if (C(1, (int) f3)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setMaxHeight(int i) {
        this.f79r0 = i;
        requestLayout();
    }

    public COUIMutableSizeScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIMutableSizeScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.s0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.t0 = new PointF();
        this.u0 = new PointF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMaxHeightScrollView);
        this.f79r0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIMaxHeightScrollView_scrollViewMaxHeight, -1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
