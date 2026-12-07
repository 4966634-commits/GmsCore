package com.heytap.health.daily.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.heytap.health.daily.R$drawable;
import com.heytap.health.daily.R$styleable;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;

/* loaded from: classes10.dex */
public class CardProgressView extends View {
    public int i;
    public int j;
    public Paint k;
    public Path l;
    public int m;
    public int n;
    public int o;
    public Drawable p;
    public float q;
    public ObjectAnimator r;

    public CardProgressView(Context context) {
        super(context);
        this.i = 0;
        this.j = 2400;
        this.k = new Paint();
        this.l = new Path();
        this.m = ViewCompat.MEASURED_STATE_MASK;
        this.n = -7829368;
        this.o = -16711936;
        this.q = 0.0f;
        e(context, null);
    }

    public final float a(float f) {
        return oth.a(getContext(), f);
    }

    public final void b(Canvas canvas) {
        float fMin = Math.min(getMeasuredWidth() * (this.i / this.j), getMeasuredWidth()) * this.q;
        float fSqrt = (float) ((2.0d / Math.sqrt(3.0d)) * getMeasuredHeight() * 0.33333334f);
        if (f()) {
            fMin = getMeasuredWidth() - fMin;
        }
        float fMax = Math.max(0.0f, Math.min(fMin - (fSqrt / 2.0f), getMeasuredWidth() - fSqrt));
        this.p.setBounds((int) fMax, 0, (int) (fMax + r1.getIntrinsicWidth()), this.p.getIntrinsicHeight());
        this.p.draw(canvas);
    }

    public final void c(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        this.k.setColor(this.n);
        this.k.setStyle(Paint.Style.FILL);
        canvas.drawRoundRect(new RectF(0.0f, getMeasuredHeight() * 0.33333334f, measuredWidth, getMeasuredHeight()), a(3.0f), a(3.0f), this.k);
    }

    public final void d(Canvas canvas) {
        float measuredWidth = getMeasuredWidth() * (this.i / this.j);
        if (measuredWidth > getMeasuredWidth()) {
            measuredWidth = getMeasuredWidth();
        }
        float measuredWidth2 = measuredWidth * this.q;
        float measuredHeight = getMeasuredHeight() * 0.33333334f;
        this.k.setColor(this.o);
        this.k.setStyle(Paint.Style.FILL);
        float measuredWidth3 = f() ? getMeasuredWidth() - measuredWidth2 : 0.0f;
        if (f()) {
            measuredWidth2 = getMeasuredWidth();
        }
        canvas.drawRoundRect(measuredWidth3, measuredHeight, measuredWidth2, getMeasuredHeight(), a(3.0f), a(3.0f), this.k);
    }

    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.health_daily_CardProgressView, 0, 0);
        try {
            this.n = typedArrayObtainStyledAttributes.getColor(R$styleable.health_daily_CardProgressView_health_daily__bg_color, -7829368);
            this.m = typedArrayObtainStyledAttributes.getColor(R$styleable.health_daily_CardProgressView_health_daily__arrow_color, ViewCompat.MEASURED_STATE_MASK);
            this.o = typedArrayObtainStyledAttributes.getColor(R$styleable.health_daily_CardProgressView_health_daily__value_color, -16711936);
            this.p = context.getDrawable(R$drawable.health_daily_ic_arrow);
            typedArrayObtainStyledAttributes.recycle();
            this.k.setAntiAlias(true);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final boolean f() {
        return getLayoutDirection() == 1;
    }

    public void g(int i, int i2) {
        this.i = i;
        this.j = i2;
        invalidate();
        h();
    }

    public float getPhaseX() {
        return this.q;
    }

    public void h() {
        ObjectAnimator objectAnimator = this.r;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.r.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseX", 0.0f, 1.0f);
        this.r = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(667L);
        this.r.start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        f2b.o("CardProgressView", "onDraw,value:" + this.i + ",targetValue:" + this.j);
        c(canvas);
        d(canvas);
        b(canvas);
    }

    public void setPhaseX(float f) {
        f2b.c("CardProgressView", "setPhaseX:" + f);
        this.q = f;
        invalidate();
    }

    public CardProgressView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 0;
        this.j = 2400;
        this.k = new Paint();
        this.l = new Path();
        this.m = ViewCompat.MEASURED_STATE_MASK;
        this.n = -7829368;
        this.o = -16711936;
        this.q = 0.0f;
        e(context, attributeSet);
    }

    public CardProgressView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0;
        this.j = 2400;
        this.k = new Paint();
        this.l = new Path();
        this.m = ViewCompat.MEASURED_STATE_MASK;
        this.n = -7829368;
        this.o = -16711936;
        this.q = 0.0f;
        e(context, attributeSet);
    }
}
