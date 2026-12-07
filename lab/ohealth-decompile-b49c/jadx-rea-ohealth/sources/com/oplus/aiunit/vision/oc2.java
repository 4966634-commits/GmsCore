package com.oplus.aiunit.vision;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class oc2 extends ScaleAnimation {
    public WeakReference<View> i;
    public final float j;
    public final float k;
    public float l;
    public float m;
    public int n;

    public oc2(float f, float f2, float f3, float f4) {
        super(f, f2, f, f2, f3, f4);
        this.n = 0;
        this.j = f;
        this.k = f2;
    }

    public final int a(int i, float f) {
        float[] fArr = new float[3];
        ColorUtils.colorToHSL(i, fArr);
        fArr[2] = fArr[2] * f;
        int iHSLToColor = ColorUtils.HSLToColor(fArr);
        return Color.argb(Color.alpha(i), Math.min(255, Color.red(iHSLToColor)), Math.min(255, Color.green(iHSLToColor)), Math.min(255, Color.blue(iHSLToColor)));
    }

    @Override // android.view.animation.ScaleAnimation, android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        super.applyTransformation(f, transformation);
        float f2 = this.j;
        this.l = f2 + ((this.k - f2) * f);
        WeakReference<View> weakReference = this.i;
        if (weakReference != null) {
            View view = weakReference.get();
            ColorStateList backgroundTintList = view.getBackgroundTintList();
            int defaultColor = backgroundTintList != null ? backgroundTintList.getDefaultColor() : view.getBackground() instanceof ColorDrawable ? ((ColorDrawable) view.getBackground()).getColor() : Integer.MIN_VALUE;
            if (defaultColor != Integer.MIN_VALUE) {
                float fB = b(f);
                this.m = fB;
                this.n = a(defaultColor, fB);
                view.getBackground().setTint(this.n);
            }
        }
    }

    public final float b(float f) {
        float f2 = this.j;
        float f3 = this.k;
        if (f2 > f3) {
            return (f * (-0.19999999f)) + 1.0f;
        }
        if (f2 < f3) {
            return (f * 0.19999999f) + 0.8f;
        }
        return 1.0f;
    }

    public void c(@NonNull View view) {
        this.i = new WeakReference<>(view);
    }

    @Override // android.view.animation.Animation
    public int getBackgroundColor() {
        return this.n;
    }
}
