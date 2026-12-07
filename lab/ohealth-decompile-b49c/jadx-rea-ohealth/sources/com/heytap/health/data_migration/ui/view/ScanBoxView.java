package com.heytap.health.data_migration.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.heytap.health.data_migration.R$styleable;

/* loaded from: classes10.dex */
public class ScanBoxView extends FrameLayout {
    public int i;
    public float j;
    public View k;
    public ValueAnimator l;
    public int m;

    public ScanBoxView(Context context) {
        this(context, null);
    }

    public final float b(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public final /* synthetic */ void c(float f, float f2, float f3, float f4, float f5, ValueAnimator valueAnimator) {
        float f6;
        float fAbs;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (f > fFloatValue) {
            fAbs = Math.abs(f2 - fFloatValue);
        } else {
            if (f4 >= fFloatValue) {
                f6 = 1.0f;
                this.k.setAlpha(f6);
                this.k.setTranslationY(fFloatValue);
            }
            fAbs = Math.abs(f5 - fFloatValue);
        }
        f6 = fAbs / f3;
        this.k.setAlpha(f6);
        this.k.setTranslationY(fFloatValue);
    }

    public void d() {
        e();
    }

    public final void e() {
        final ScanBoxView scanBoxView;
        ValueAnimator valueAnimator = this.l;
        if ((valueAnimator == null || !valueAnimator.isRunning()) && getMeasuredHeight() != 0) {
            if (this.l == null) {
                final float measuredHeight = getMeasuredHeight() - this.j;
                final float f = 0.0f;
                final float f2 = (measuredHeight - 0.0f) / 3.0f;
                final float f3 = f2 + 0.0f;
                final float f4 = measuredHeight - f2;
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, measuredHeight).setDuration(this.m);
                this.l = duration;
                scanBoxView = this;
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.yph
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        this.i.c(f3, f, f2, f4, measuredHeight, valueAnimator2);
                    }
                });
                scanBoxView.l.setRepeatCount(2147483646);
                scanBoxView.l.setInterpolator(new LinearInterpolator());
                scanBoxView.l.setRepeatMode(1);
            } else {
                scanBoxView = this;
            }
            scanBoxView.l.start();
        }
    }

    public void f() {
        g();
    }

    public final void g() {
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.i = getMeasuredWidth();
    }

    public ScanBoxView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ScanBoxView(Context context, @Nullable AttributeSet attributeSet, int i) {
        int resourceId;
        super(context, attributeSet, i);
        this.j = b(86.0f);
        this.m = 2500;
        setBackgroundColor(0);
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScanBoxView);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ScanBoxView_camera_scanloading_res, -1);
                try {
                    this.j = typedArrayObtainStyledAttributes.getDimension(R$styleable.ScanBoxView_camera_scanloading_height, this.j);
                } catch (Exception unused) {
                    if (typedArrayObtainStyledAttributes != null) {
                        typedArrayObtainStyledAttributes.recycle();
                    }
                    if (resourceId == -1) {
                    }
                }
            } catch (Exception unused2) {
                resourceId = -1;
            }
            typedArrayObtainStyledAttributes.recycle();
            if (resourceId == -1) {
                ImageView imageView = new ImageView(context);
                this.k = imageView;
                imageView.setBackgroundResource(resourceId);
                this.k.setLayoutParams(new FrameLayout.LayoutParams(-1, (int) this.j));
                addView(this.k);
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }
}
