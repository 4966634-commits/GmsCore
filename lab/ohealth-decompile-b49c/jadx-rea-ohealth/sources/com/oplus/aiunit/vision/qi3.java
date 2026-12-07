package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public abstract class qi3 {
    public static qi3 compile(String str) {
        return com.google.common.base.b.a(str);
    }

    public static boolean isPcreLike() {
        return com.google.common.base.b.f();
    }

    public abstract int flags();

    public abstract ki3 matcher(CharSequence charSequence);

    public abstract String pattern();

    public abstract String toString();
}
