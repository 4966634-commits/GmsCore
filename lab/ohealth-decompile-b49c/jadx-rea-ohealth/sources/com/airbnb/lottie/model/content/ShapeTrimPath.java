package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.oplus.aiunit.vision.awn;
import com.oplus.aiunit.vision.id0;
import com.oplus.aiunit.vision.r64;
import com.oplus.aiunit.vision.s54;
import com.oplus.aiunit.vision.x3b;

/* loaded from: classes9.dex */
public class ShapeTrimPath implements r64 {
    public final String a;
    public final Type b;
    public final id0 c;
    public final id0 d;
    public final id0 e;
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

    public ShapeTrimPath(String str, Type type, id0 id0Var, id0 id0Var2, id0 id0Var3, boolean z) {
        this.a = str;
        this.b = type;
        this.c = id0Var;
        this.d = id0Var2;
        this.e = id0Var3;
        this.f = z;
    }

    @Override // com.oplus.aiunit.vision.r64
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new awn(aVar, this);
    }

    public id0 b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public id0 d() {
        return this.e;
    }

    public id0 e() {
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
