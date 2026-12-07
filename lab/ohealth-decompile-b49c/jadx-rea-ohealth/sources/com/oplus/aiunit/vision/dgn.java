package com.oplus.aiunit.vision;

import com.google.firebase.encoders.proto.Protobuf;

/* loaded from: classes9.dex */
public final class dgn {
    public static final dgn c = new a().a();
    public final long a;
    public final long b;

    public static final class a {
        public long a = 0;
        public long b = 0;

        public dgn a() {
            return new dgn(this.a, this.b);
        }

        public a b(long j) {
            this.b = j;
            return this;
        }

        public a c(long j) {
            this.a = j;
            return this;
        }
    }

    public dgn(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 2)
    public long a() {
        return this.b;
    }

    @Protobuf(tag = 1)
    public long b() {
        return this.a;
    }
}
