package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.anim.EffectiveAnimationDrawable;

/* loaded from: classes7.dex */
public class rwg implements q64 {
    public final String a;
    public final hd0 b;
    public final hd0 c;
    public final he0 d;
    public final boolean e;

    public rwg(String str, hd0 hd0Var, hd0 hd0Var2, he0 he0Var, boolean z) {
        this.a = str;
        this.b = hd0Var;
        this.c = hd0Var2;
        this.d = he0Var;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.q64
    @Nullable
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new twg(effectiveAnimationDrawable, aVar, this);
    }

    public hd0 b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public hd0 d() {
        return this.c;
    }

    public he0 e() {
        return this.d;
    }

    public boolean f() {
        return this.e;
    }
}
