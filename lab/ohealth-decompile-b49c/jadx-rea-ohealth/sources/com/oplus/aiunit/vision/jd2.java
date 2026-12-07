package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;

/* loaded from: classes9.dex */
public interface jd2 {
    int a();

    void abortAnimation();

    int b();

    int c();

    boolean computeScrollOffset();

    int d();

    void e(int i);

    boolean f();

    void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    float g();

    float h();

    void i(float f);

    void j(float f);

    void k(Interpolator interpolator);

    void notifyHorizontalEdgeReached(int i, int i2, int i3);

    void notifyVerticalEdgeReached(int i, int i2, int i3);

    boolean springBack(int i, int i2, int i3, int i4, int i5, int i6);

    void startScroll(int i, int i2, int i3, int i4);

    void startScroll(int i, int i2, int i3, int i4, int i5);
}
