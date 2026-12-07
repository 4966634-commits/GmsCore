package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;

/* loaded from: classes9.dex */
public class swg implements r64 {
    public final String a;
    public final id0 b;
    public final id0 c;
    public final ie0 d;
    public final boolean e;

    public swg(String str, id0 id0Var, id0 id0Var2, ie0 ie0Var, boolean z) {
        this.a = str;
        this.b = id0Var;
        this.c = id0Var2;
        this.d = ie0Var;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.r64
    @Nullable
    public s54 a(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar) {
        return new uwg(lottieDrawable, aVar, this);
    }

    public id0 b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public id0 d() {
        return this.c;
    }

    public ie0 e() {
        return this.d;
    }

    public boolean f() {
        return this.e;
    }
}
