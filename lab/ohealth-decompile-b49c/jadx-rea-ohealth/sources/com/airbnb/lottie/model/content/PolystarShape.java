package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.oplus.aiunit.vision.cre;
import com.oplus.aiunit.vision.id0;
import com.oplus.aiunit.vision.me0;
import com.oplus.aiunit.vision.r64;
import com.oplus.aiunit.vision.s54;
import com.oplus.aiunit.vision.x3b;

/* loaded from: classes9.dex */
public class PolystarShape implements r64 {
    public final String a;
    public final Type b;
    public final id0 c;
    public final me0<PointF, PointF> d;
    public final id0 e;
    public final id0 f;
    public final id0 g;
    public final id0 h;
    public final id0 i;
    public final boolean j;
    public final boolean k;

    public enum Type {
        STAR(1),
        POLYGON(2);

        private final int value;

        Type(int i) {
            this.value = i;
        }

        public static Type forValue(int i) {
            for (Type type : values()) {
                if (type.value == i) {
                    return type;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, Type type, id0 id0Var, me0<PointF, PointF> me0Var, id0 id0Var2, id0 id0Var3, id0 id0Var4, id0 id0Var5, id0 id0Var6, boolean z, boolean z2) {
        this.a = str;
        this.b = type;
        this.c = id0Var;
        this.d = me0Var;
        this.e = id0Var2;
        this.f = id0Var3;
        this.g = id0Var4;
        this.h = id0Var5;
        this.i = id0Var6;
        this.j = z;
        this.k = z2;
    }

    @Override // com.oplus.aiunit.vision.r64
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new cre(lottieDrawable, aVar, this);
    }

    public id0 b() {
        return this.f;
    }

    public id0 c() {
        return this.h;
    }

    public String d() {
        return this.a;
    }

    public id0 e() {
        return this.g;
    }

    public id0 f() {
        return this.i;
    }

    public id0 g() {
        return this.c;
    }

    public me0<PointF, PointF> h() {
        return this.d;
    }

    public id0 i() {
        return this.e;
    }

    public Type j() {
        return this.b;
    }

    public boolean k() {
        return this.j;
    }

    public boolean l() {
        return this.k;
    }
}
