package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.oplus.anim.EffectiveAnimationDrawable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class v8i implements q64 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;

    @Nullable
    public final fd0 d;

    @Nullable
    public final ld0 e;
    public final boolean f;

    public v8i(String str, boolean z, Path.FillType fillType, @Nullable fd0 fd0Var, @Nullable ld0 ld0Var, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = fd0Var;
        this.e = ld0Var;
        this.f = z2;
    }

    @Override // com.oplus.aiunit.vision.q64
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new op7(effectiveAnimationDrawable, aVar, this);
    }

    @Nullable
    public fd0 b() {
        return this.d;
    }

    public Path.FillType c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    @Nullable
    public ld0 e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }
}
