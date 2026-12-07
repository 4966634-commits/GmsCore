package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class kw6 {
    public final hx6 a;
    public final byte[] b;

    public kw6(@NonNull hx6 hx6Var, @NonNull byte[] bArr) {
        if (hx6Var == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.a = hx6Var;
        this.b = bArr;
    }

    public byte[] a() {
        return this.b;
    }

    public hx6 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw6)) {
            return false;
        }
        kw6 kw6Var = (kw6) obj;
        if (this.a.equals(kw6Var.a)) {
            return Arrays.equals(this.b, kw6Var.b);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
