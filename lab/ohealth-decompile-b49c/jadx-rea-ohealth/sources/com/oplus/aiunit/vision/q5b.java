package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class q5b<V> {

    @Nullable
    public final V a;

    @Nullable
    public final Throwable b;

    public q5b(V v) {
        this.a = v;
        this.b = null;
    }

    @Nullable
    public Throwable a() {
        return this.b;
    }

    @Nullable
    public V b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q5b)) {
            return false;
        }
        q5b q5bVar = (q5b) obj;
        if (b() != null && b().equals(q5bVar.b())) {
            return true;
        }
        if (a() == null || q5bVar.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public q5b(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
