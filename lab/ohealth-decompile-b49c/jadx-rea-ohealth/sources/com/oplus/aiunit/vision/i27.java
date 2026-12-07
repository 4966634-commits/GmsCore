package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class i27 implements yd7<Executor> {

    public static final class a {
        public static final i27 a = new i27();
    }

    public static i27 a() {
        return a.a;
    }

    public static Executor b() {
        return (Executor) hse.c(h27.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
