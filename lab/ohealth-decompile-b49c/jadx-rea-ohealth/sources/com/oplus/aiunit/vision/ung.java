package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.anim.EffectiveAnimationDrawable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class ung implements q64 {
    public final String a;
    public final le0<PointF, PointF> b;
    public final le0<PointF, PointF> c;
    public final hd0 d;
    public final boolean e;

    public ung(String str, le0<PointF, PointF> le0Var, le0<PointF, PointF> le0Var2, hd0 hd0Var, boolean z) {
        this.a = str;
        this.b = le0Var;
        this.c = le0Var2;
        this.d = hd0Var;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.q64
    public r54 a(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar) {
        return new sng(effectiveAnimationDrawable, aVar, this);
    }

    public hd0 b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public le0<PointF, PointF> d() {
        return this.b;
    }

    public le0<PointF, PointF> e() {
        return this.c;
    }

    public boolean f() {
        return this.e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
