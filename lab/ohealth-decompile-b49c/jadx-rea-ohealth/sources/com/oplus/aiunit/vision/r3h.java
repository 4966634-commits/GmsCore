package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableSet;
import io.grpc.Status;
import java.util.Collection;
import java.util.Set;

/* loaded from: classes12.dex */
public final class r3h {
    public final int a;
    public final long b;
    public final long c;
    public final double d;
    public final Long e;
    public final Set<Status.Code> f;

    public r3h(int i, long j, long j2, double d, Long l, Set<Status.Code> set) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = d;
        this.e = l;
        this.f = ImmutableSet.copyOf((Collection) set);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r3h)) {
            return false;
        }
        r3h r3hVar = (r3h) obj;
        return this.a == r3hVar.a && this.b == r3hVar.b && this.c == r3hVar.c && Double.compare(this.d, r3hVar.d) == 0 && jcd.a(this.e, r3hVar.e) && jcd.a(this.f, r3hVar.f);
    }

    public int hashCode() {
        return jcd.b(Integer.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Double.valueOf(this.d), this.e, this.f);
    }

    public String toString() {
        return com.google.common.base.a.c(this).b("maxAttempts", this.a).c("initialBackoffNanos", this.b).c("maxBackoffNanos", this.c).a("backoffMultiplier", this.d).d("perAttemptRecvTimeoutNanos", this.e).d("retryableStatusCodes", this.f).toString();
    }
}
