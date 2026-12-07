package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ro2;

/* loaded from: classes12.dex */
public abstract class p93 extends wgl {
    public static final ro2.c<Long> a = ro2.c.b("io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED");

    public static abstract class a {
        public p93 a(b bVar, io.grpc.g gVar) {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    public static final class b {
        public final ro2 a;
        public final int b;
        public final boolean c;

        public static final class a {
            public ro2 a = ro2.l;
            public int b;
            public boolean c;

            public b a() {
                return new b(this.a, this.b, this.c);
            }

            public a b(ro2 ro2Var) {
                this.a = (ro2) jse.t(ro2Var, "callOptions cannot be null");
                return this;
            }

            public a c(boolean z) {
                this.c = z;
                return this;
            }

            public a d(int i) {
                this.b = i;
                return this;
            }
        }

        public b(ro2 ro2Var, int i, boolean z) {
            this.a = (ro2) jse.t(ro2Var, "callOptions");
            this.b = i;
            this.c = z;
        }

        public static a a() {
            return new a();
        }

        public String toString() {
            return com.google.common.base.a.c(this).d("callOptions", this.a).b("previousAttempts", this.b).e("isTransparentRetry", this.c).toString();
        }
    }

    public void j() {
    }

    public void k() {
    }

    public void l(io.grpc.g gVar) {
        k();
    }

    public void m(io.grpc.g gVar) {
    }

    public void n() {
    }

    public void o(fr0 fr0Var, io.grpc.g gVar) {
    }
}
