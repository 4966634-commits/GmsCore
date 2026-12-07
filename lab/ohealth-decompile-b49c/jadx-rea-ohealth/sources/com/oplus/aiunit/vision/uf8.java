package com.oplus.aiunit.vision;

import com.google.firebase.encoders.proto.Protobuf;

/* loaded from: classes9.dex */
public final class uf8 {
    public static final uf8 b = new a().a();
    public final qfl a;

    public static final class a {
        public qfl a = null;

        public uf8 a() {
            return new uf8(this.a);
        }

        public a b(qfl qflVar) {
            this.a = qflVar;
            return this;
        }
    }

    public uf8(qfl qflVar) {
        this.a = qflVar;
    }

    public static a b() {
        return new a();
    }

    @Protobuf(tag = 1)
    public qfl a() {
        return this.a;
    }
}
