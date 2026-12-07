package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableSet;
import io.grpc.Status;
import java.util.Collection;
import java.util.Set;

/* loaded from: classes12.dex */
public final class lb9 {
    public final int a;
    public final long b;
    public final Set<Status.Code> c;

    public lb9(int i, long j, Set<Status.Code> set) {
        this.a = i;
        this.b = j;
        this.c = ImmutableSet.copyOf((Collection) set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lb9.class == obj.getClass()) {
            lb9 lb9Var = (lb9) obj;
            if (this.a == lb9Var.a && this.b == lb9Var.b && jcd.a(this.c, lb9Var.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return jcd.b(Integer.valueOf(this.a), Long.valueOf(this.b), this.c);
    }

    public String toString() {
        return com.google.common.base.a.c(this).b("maxAttempts", this.a).c("hedgingDelayNanos", this.b).d("nonFatalStatusCodes", this.c).toString();
    }
}
