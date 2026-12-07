package com.heytap.health.zxing.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.heytap.health.zxing.R$styleable;
import com.oplus.aiunit.vision.ec2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hw9;

/* loaded from: classes2.dex */
public class ScanBoxView extends FrameLayout implements hw9 {
    public int i;
    public float j;
    public View k;
    public ValueAnimator l;
    public int m;

    public ScanBoxView(Context context) {
        this(context, null);
    }

    @Override // com.oplus.aiunit.vision.hw9
    public void a() {
        g();
    }

    @Override // com.oplus.aiunit.vision.hw9
    public View b() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.hw9
    public void c() {
        f();
    }

    public final /* synthetic */ void e(float f, float f2, float f3, float f4, float f5, ValueAnimator valueAnimator) {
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

    public final void f() {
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
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.xph
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        this.i.e(f3, f, f2, f4, measuredHeight, valueAnimator2);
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ScanBoxView(Context context, @Nullable AttributeSet attributeSet, int i) {
        int resourceId;
        super(context, attributeSet, i);
        this.j = ec2.a(86);
        this.m = 2500;
        setBackgroundColor(0);
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScanBoxView);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ScanBoxView_camera_scanloading_res, -1);
            } catch (Throwable th) {
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
                throw th;
            }
        } catch (Exception e) {
            e = e;
            resourceId = -1;
        }
        try {
            this.j = typedArrayObtainStyledAttributes.getDimension(R$styleable.ScanBoxView_camera_scanloading_height, this.j);
        } catch (Exception e2) {
            e = e2;
            f2b.g("ScanBoxView", e.toString());
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            if (resourceId == -1) {
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId == -1) {
            ImageView imageView = new ImageView(context);
            this.k = imageView;
            imageView.setBackgroundResource(resourceId);
            this.k.setLayoutParams(new FrameLayout.LayoutParams(-1, (int) this.j));
            addView(this.k);
        }
    }
}
