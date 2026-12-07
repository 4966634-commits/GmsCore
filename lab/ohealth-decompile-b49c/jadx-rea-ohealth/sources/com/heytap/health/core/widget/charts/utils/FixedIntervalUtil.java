package com.heytap.health.core.widget.charts.utils;

import android.content.Context;
import android.util.DisplayMetrics;

/* loaded from: classes10.dex */
public class FixedIntervalUtil {
    public final float XINTERVAL;
    public final float YINTERVAL;
    private DisplayMetrics metrics;
    private float xBase;
    private float xInterval;
    private float yBase;
    private float yInterval;
    private float verticalDensity = 0.0f;
    private float horizonDensity = 0.0f;
    private float ratio = 1.0f;

    public FixedIntervalUtil(Context context) {
        this.metrics = context.getResources().getDisplayMetrics();
        float f = (float) (r7.xdpi / 25.4d);
        this.XINTERVAL = f;
        float f2 = (float) (r7.ydpi / 25.4d);
        this.YINTERVAL = f2;
        this.xInterval = f;
        this.yInterval = f2;
    }

    public float getDensity() {
        return this.metrics.density;
    }

    public float getHorizonalDensity() {
        return this.horizonDensity;
    }

    public float getIntervalScaleRatio() {
        return this.ratio;
    }

    public float getMaxPixel(float f, float f2, boolean z) {
        float fAbs;
        float yInterval;
        if (z) {
            fAbs = Math.abs(f2 - f);
            yInterval = getXInterval();
        } else {
            fAbs = Math.abs(f2 - f);
            yInterval = getYInterval();
        }
        return fAbs * yInterval;
    }

    public DisplayMetrics getMetrics() {
        return this.metrics;
    }

    public float getVerticalDensity() {
        return this.verticalDensity;
    }

    public float getXBase() {
        return this.xBase;
    }

    public float getXInterval() {
        return this.xInterval;
    }

    public float getYBase() {
        return this.yBase;
    }

    public float getYInterval() {
        return this.yInterval;
    }

    public void reset() {
        setIntervalScaleRatio(1.0f);
    }

    public void setHorizonDensity(float f) {
        this.horizonDensity = f;
    }

    public void setIntervalScaleRatio(float f) {
        this.ratio = f;
        this.xInterval = this.XINTERVAL * f;
        this.yInterval = this.YINTERVAL * f;
    }

    public void setMetrics(Context context) {
        this.metrics = context.getResources().getDisplayMetrics();
    }

    public void setVerticalDensity(float f) {
        this.verticalDensity = f;
    }

    public void setXBase(float f) {
        this.xBase = f;
    }

    public void setXInterval(float f) {
        this.xInterval = f;
    }

    public void setYBase(float f) {
        this.yBase = f;
    }

    public void setYInterval(float f) {
        this.yInterval = f;
    }

    public void tranValueToPx(float f, float f2, float[] fArr) {
        fArr[0] = f;
        fArr[1] = f2;
        for (int i = 2; i < fArr.length; i++) {
            if (i % 2 == 0) {
                fArr[i] = (fArr[i] * this.xInterval) + f;
            } else {
                fArr[i] = f2 - (fArr[i] * this.yInterval);
            }
        }
    }

    public void tranYValueToPx(float f, float f2, float[] fArr, float[] fArr2) {
        for (int i = 1; i < fArr.length; i += 2) {
            fArr[i] = f - ((fArr[i] - f2) * this.yInterval);
        }
        for (int i2 = 0; i2 < fArr2.length; i2 += 2) {
            float f3 = fArr2[i2];
            if (f3 == 0.0f) {
                return;
            }
            fArr[i2] = f3;
        }
    }

    public void tranValueToPx(float f, float[] fArr, boolean z) {
        float f2;
        if (z) {
            f2 = this.xInterval;
        } else {
            f2 = this.yInterval;
        }
        fArr[0] = f;
        for (int i = 1; i < fArr.length; i++) {
            if (z) {
                fArr[i] = (fArr[i] * f2) + f;
            } else {
                fArr[i] = f - (fArr[i] * f2);
            }
        }
    }
}
