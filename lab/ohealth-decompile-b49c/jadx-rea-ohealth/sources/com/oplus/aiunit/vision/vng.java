package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class vng implements r64 {
    public final String a;
    public final me0<PointF, PointF> b;
    public final me0<PointF, PointF> c;
    public final id0 d;
    public final boolean e;

    public vng(String str, me0<PointF, PointF> me0Var, me0<PointF, PointF> me0Var2, id0 id0Var, boolean z) {
        this.a = str;
        this.b = me0Var;
        this.c = me0Var2;
        this.d = id0Var;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.r64
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new tng(lottieDrawable, aVar, this);
    }

    public id0 b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public me0<PointF, PointF> d() {
        return this.b;
    }

    public me0<PointF, PointF> e() {
        return this.c;
    }

    public boolean f() {
        return this.e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
