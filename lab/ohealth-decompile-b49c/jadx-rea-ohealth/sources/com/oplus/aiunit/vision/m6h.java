package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.anim.EffectiveAnimationDrawable;

/* loaded from: classes7.dex */
public class m6h implements q64 {
    public final String a;
    public final le0<Float, Float> b;

    public m6h(String str, le0<Float, Float> le0Var) {
        this.a = str;
        this.b = le0Var;
    }

    @Override // com.oplus.aiunit.vision.q64
    @Nullable
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new o6h(effectiveAnimationDrawable, aVar, this);
    }

    public le0<Float, Float> b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }
}
