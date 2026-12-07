package com.oplus.anim.model.content;

import com.oplus.aiunit.vision.et6;
import com.oplus.aiunit.vision.hd0;
import com.oplus.aiunit.vision.q64;
import com.oplus.aiunit.vision.r54;
import com.oplus.aiunit.vision.zvn;
import com.oplus.anim.EffectiveAnimationDrawable;

/* loaded from: classes7.dex */
public class ShapeTrimPath implements q64 {
    public final String a;
    public final Type b;
    public final hd0 c;
    public final hd0 d;
    public final hd0 e;
    public final boolean f;

    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public ShapeTrimPath(String str, Type type, hd0 hd0Var, hd0 hd0Var2, hd0 hd0Var3, boolean z) {
        this.a = str;
        this.b = type;
        this.c = hd0Var;
        this.d = hd0Var2;
        this.e = hd0Var3;
        this.f = z;
    }

    @Override // com.oplus.aiunit.vision.q64
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new zvn(aVar, this);
    }

    public hd0 b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public hd0 d() {
        return this.e;
    }

    public hd0 e() {
        return this.c;
    }

    public Type f() {
        return this.b;
    }

    public boolean g() {
        return this.f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.c + ", end: " + this.d + ", offset: " + this.e + "}";
    }
}
