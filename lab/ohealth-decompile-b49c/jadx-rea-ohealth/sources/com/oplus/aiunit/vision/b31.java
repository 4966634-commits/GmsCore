package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class b31 {
    public final int a;
    public final boolean b;

    @Nullable
    public final Executor c;

    public static class a {
        public int a = 0;
        public boolean b;

        @Nullable
        public Executor c;

        @NonNull
        public b31 a() {
            return new b31(this.a, this.b, this.c, null, null);
        }

        @NonNull
        public a b(int i, @NonNull int... iArr) {
            this.a = i;
            if (iArr != null) {
                for (int i2 : iArr) {
                    this.a = i2 | this.a;
                }
            }
            return this;
        }
    }

    public /* synthetic */ b31(int i, boolean z, Executor executor, h2q h2qVar, ohq ohqVar) {
        this.a = i;
        this.b = z;
        this.c = executor;
    }

    public final int a() {
        return this.a;
    }

    @Nullable
    public final h2q b() {
        return null;
    }

    @Nullable
    public final Executor c() {
        return this.c;
    }

    public final boolean d() {
        return this.b;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b31)) {
            return false;
        }
        b31 b31Var = (b31) obj;
        return this.a == b31Var.a && this.b == b31Var.b && icd.a(this.c, b31Var.c) && icd.a(null, null);
    }

    public int hashCode() {
        return icd.b(Integer.valueOf(this.a), Boolean.valueOf(this.b), this.c, null);
    }
}
