package com.oplus.aiunit.vision;

import com.airbnb.lottie.LottieDrawable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class l9i implements r64 {
    public final String a;
    public final int b;
    public final wd0 c;
    public final boolean d;

    public l9i(String str, int i, wd0 wd0Var, boolean z) {
        this.a = str;
        this.b = i;
        this.c = wd0Var;
        this.d = z;
    }

    @Override // com.oplus.aiunit.vision.r64
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new q8i(lottieDrawable, aVar, this);
    }

    public String b() {
        return this.a;
    }

    public wd0 c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
