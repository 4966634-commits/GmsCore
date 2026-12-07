package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;

/* loaded from: classes9.dex */
public class z63 implements r64 {
    public final String a;
    public final me0<PointF, PointF> b;
    public final sd0 c;
    public final boolean d;
    public final boolean e;

    public z63(String str, me0<PointF, PointF> me0Var, sd0 sd0Var, boolean z, boolean z2) {
        this.a = str;
        this.b = me0Var;
        this.c = sd0Var;
        this.d = z;
        this.e = z2;
    }

    @Override // com.oplus.aiunit.vision.r64
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new fv6(lottieDrawable, aVar, this);
    }

    public String b() {
        return this.a;
    }

    public me0<PointF, PointF> c() {
        return this.b;
    }

    public sd0 d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.d;
    }
}
