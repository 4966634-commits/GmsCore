package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.qz0;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class zw0 extends qz0 {
    public final Iterable<i07> a;
    public final byte[] b;

    public static final class b extends qz0.a {
        public Iterable<i07> a;
        public byte[] b;

        @Override // com.oplus.aiunit.vision.qz0.a
        public qz0 a() {
            String str = "";
            if (this.a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new zw0(this.a, this.b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.oplus.aiunit.vision.qz0.a
        public qz0.a b(Iterable<i07> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.a = iterable;
            return this;
        }

        @Override // com.oplus.aiunit.vision.qz0.a
        public qz0.a c(@Nullable byte[] bArr) {
            this.b = bArr;
            return this;
        }
    }

    @Override // com.oplus.aiunit.vision.qz0
    public Iterable<i07> b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.qz0
    @Nullable
    public byte[] c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qz0) {
            qz0 qz0Var = (qz0) obj;
            if (this.a.equals(qz0Var.b())) {
                if (Arrays.equals(this.b, qz0Var instanceof zw0 ? ((zw0) qz0Var).b : qz0Var.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "BackendRequest{events=" + this.a + ", extras=" + Arrays.toString(this.b) + "}";
    }

    public zw0(Iterable<i07> iterable, @Nullable byte[] bArr) {
        this.a = iterable;
        this.b = bArr;
    }
}
