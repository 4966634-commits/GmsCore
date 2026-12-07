package com.oplus.anim.model.content;

import android.graphics.PointF;
import com.oplus.aiunit.vision.dre;
import com.oplus.aiunit.vision.et6;
import com.oplus.aiunit.vision.hd0;
import com.oplus.aiunit.vision.le0;
import com.oplus.aiunit.vision.q64;
import com.oplus.aiunit.vision.r54;
import com.oplus.anim.EffectiveAnimationDrawable;

/* loaded from: classes7.dex */
public class PolystarShape implements q64 {
    public final String a;
    public final Type b;
    public final hd0 c;
    public final le0<PointF, PointF> d;
    public final hd0 e;
    public final hd0 f;
    public final hd0 g;
    public final hd0 h;
    public final hd0 i;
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

    public PolystarShape(String str, Type type, hd0 hd0Var, le0<PointF, PointF> le0Var, hd0 hd0Var2, hd0 hd0Var3, hd0 hd0Var4, hd0 hd0Var5, hd0 hd0Var6, boolean z, boolean z2) {
        this.a = str;
        this.b = type;
        this.c = hd0Var;
        this.d = le0Var;
        this.e = hd0Var2;
        this.f = hd0Var3;
        this.g = hd0Var4;
        this.h = hd0Var5;
        this.i = hd0Var6;
        this.j = z;
        this.k = z2;
    }

    @Override // com.oplus.aiunit.vision.q64
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new dre(effectiveAnimationDrawable, aVar, this);
    }

    public hd0 b() {
        return this.f;
    }

    public hd0 c() {
        return this.h;
    }

    public String d() {
        return this.a;
    }

    public hd0 e() {
        return this.g;
    }

    public hd0 f() {
        return this.i;
    }

    public hd0 g() {
        return this.c;
    }

    public le0<PointF, PointF> h() {
        return this.d;
    }

    public hd0 i() {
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
