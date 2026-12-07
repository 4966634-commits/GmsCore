package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class w8i implements r64 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;

    @Nullable
    public final gd0 d;

    @Nullable
    public final md0 e;
    public final boolean f;

    public w8i(String str, boolean z, Path.FillType fillType, @Nullable gd0 gd0Var, @Nullable md0 md0Var, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = gd0Var;
        this.e = md0Var;
        this.f = z2;
    }

    @Override // com.oplus.aiunit.vision.r64
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new pp7(lottieDrawable, aVar, this);
    }

    @Nullable
    public gd0 b() {
        return this.d;
    }

    public Path.FillType c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    @Nullable
    public md0 e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }
}
