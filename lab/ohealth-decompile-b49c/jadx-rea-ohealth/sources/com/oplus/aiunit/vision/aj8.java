package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientType;

/* loaded from: classes9.dex */
public class aj8 implements r64 {
    public final GradientType a;
    public final Path.FillType b;
    public final kd0 c;
    public final md0 d;
    public final sd0 e;
    public final sd0 f;
    public final String g;

    @Nullable
    public final id0 h;

    @Nullable
    public final id0 i;
    public final boolean j;

    public aj8(String str, GradientType gradientType, Path.FillType fillType, kd0 kd0Var, md0 md0Var, sd0 sd0Var, sd0 sd0Var2, id0 id0Var, id0 id0Var2, boolean z) {
        this.a = gradientType;
        this.b = fillType;
        this.c = kd0Var;
        this.d = md0Var;
        this.e = sd0Var;
        this.f = sd0Var2;
        this.g = str;
        this.h = id0Var;
        this.i = id0Var2;
        this.j = z;
    }

    @Override // com.oplus.aiunit.vision.r64
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new cj8(lottieDrawable, x3bVar, aVar, this);
    }

    public sd0 b() {
        return this.f;
    }

    public Path.FillType c() {
        return this.b;
    }

    public kd0 d() {
        return this.c;
    }

    public GradientType e() {
        return this.a;
    }

    public String f() {
        return this.g;
    }

    public md0 g() {
        return this.d;
    }

    public sd0 h() {
        return this.e;
    }

    public boolean i() {
        return this.j;
    }
}
