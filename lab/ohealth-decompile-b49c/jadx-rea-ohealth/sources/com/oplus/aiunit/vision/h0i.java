package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qx0;

/* loaded from: classes9.dex */
public abstract class h0i {

    public static abstract class a {
        public abstract h0i a();

        public abstract a b(hx6 hx6Var);

        public abstract a c(b07<?> b07Var);

        public abstract a d(ltn<?, byte[]> ltnVar);

        public abstract a e(eun eunVar);

        public abstract a f(String str);
    }

    public static a a() {
        return new qx0.b();
    }

    public abstract hx6 b();

    public abstract b07<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    public abstract ltn<?, byte[]> e();

    public abstract eun f();

    public abstract String g();
}
