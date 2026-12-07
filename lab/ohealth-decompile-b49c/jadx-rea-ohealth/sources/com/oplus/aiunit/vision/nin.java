package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.TonePolarity;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class nin {
    public final wm6 a;
    public final wm6 b;
    public final double c;
    public final TonePolarity d;
    public final boolean e;

    public nin(@NonNull wm6 wm6Var, @NonNull wm6 wm6Var2, double d, @NonNull TonePolarity tonePolarity, boolean z) {
        this.a = wm6Var;
        this.b = wm6Var2;
        this.c = d;
        this.d = tonePolarity;
        this.e = z;
    }

    public double a() {
        return this.c;
    }

    @NonNull
    public TonePolarity b() {
        return this.d;
    }

    @NonNull
    public wm6 c() {
        return this.a;
    }

    @NonNull
    public wm6 d() {
        return this.b;
    }

    public boolean e() {
        return this.e;
    }
}
