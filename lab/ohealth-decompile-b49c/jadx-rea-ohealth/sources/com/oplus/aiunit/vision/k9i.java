package com.oplus.aiunit.vision;

import com.oplus.anim.EffectiveAnimationDrawable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class k9i implements q64 {
    public final String a;
    public final int b;
    public final vd0 c;
    public final boolean d;

    public k9i(String str, int i, vd0 vd0Var, boolean z) {
        this.a = str;
        this.b = i;
        this.c = vd0Var;
        this.d = z;
    }

    @Override // com.oplus.aiunit.vision.q64
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new p8i(effectiveAnimationDrawable, aVar, this);
    }

    public String b() {
        return this.a;
    }

    public vd0 c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
