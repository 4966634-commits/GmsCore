package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes2.dex */
public class bqh {
    public int a;
    public int b;
    public RectF c = null;
    public Rect d = null;

    public bqh a(int i) {
        this.a = i;
        return this;
    }

    public bqh b(int i) {
        this.b = i;
        return this;
    }

    public void c(RectF rectF) {
        this.c = rectF;
        this.d = null;
    }

    public bqh d(Rect rect) {
        this.d = rect;
        return this;
    }
}
