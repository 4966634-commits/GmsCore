package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;

/* loaded from: classes9.dex */
public class n6h implements r64 {
    public final String a;
    public final me0<Float, Float> b;

    public n6h(String str, me0<Float, Float> me0Var) {
        this.a = str;
        this.b = me0Var;
    }

    @Override // com.oplus.aiunit.vision.r64
    @Nullable
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new p6h(lottieDrawable, aVar, this);
    }

    public me0<Float, Float> b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }
}
