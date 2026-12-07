package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import io.grpc.binder.AndroidComponentAddress;
import io.grpc.binder.internal.b;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class il1 extends t48<il1> {
    public final io.grpc.internal.q a;
    public final b.C0610b b;
    public boolean c;

    public il1(AndroidComponentAddress androidComponentAddress, String str, Context context, jl1 jl1Var) {
        b.C0610b c0610bC = new b.C0610b().f(context).c(jl1Var);
        this.b = c0610bC;
        if (androidComponentAddress != null) {
            this.a = new io.grpc.internal.q(androidComponentAddress, androidComponentAddress.getAuthority(), c0610bC, null);
        } else {
            this.a = new io.grpc.internal.q(str, c0610bC, null);
        }
        b(60L, TimeUnit.SECONDS);
    }

    public static il1 f(String str, Context context) {
        return new il1(null, (String) jse.t(str, TypedValues.AttributesType.S_TARGET), context, jl1.a());
    }

    @Override // com.oplus.aiunit.vision.s48, com.oplus.aiunit.vision.o8b
    public n8b a() {
        this.b.d(this.a.g());
        return super.a();
    }

    @Override // com.oplus.aiunit.vision.t48, com.oplus.aiunit.vision.s48
    public o8b<?> c() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.o8b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public il1 b(long j, TimeUnit timeUnit) {
        jse.z(!this.c, "Idle timeouts are not supported when strict lifecycle management is enabled");
        super.d(j, timeUnit);
        return this;
    }

    public il1 h(avh avhVar) {
        this.b.e(avhVar);
        return this;
    }
}
