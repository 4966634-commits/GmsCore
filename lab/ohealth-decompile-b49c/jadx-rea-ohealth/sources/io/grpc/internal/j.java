package io.grpc.internal;

import com.oplus.aiunit.vision.jse;
import io.grpc.internal.a;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class j implements io.grpc.internal.a {
    public Random a = new Random();
    public long b = TimeUnit.SECONDS.toNanos(1);
    public long c = TimeUnit.MINUTES.toNanos(2);
    public double d = 1.6d;
    public double e = 0.2d;
    public long f = this.b;

    public static final class a implements a.InterfaceC0612a {
        @Override // io.grpc.internal.a.InterfaceC0612a
        public io.grpc.internal.a get() {
            return new j();
        }
    }

    @Override // io.grpc.internal.a
    public long a() {
        long j = this.f;
        double d = j;
        this.f = Math.min((long) (this.d * d), this.c);
        double d2 = this.e;
        return j + b((-d2) * d, d2 * d);
    }

    public final long b(double d, double d2) {
        jse.d(d2 >= d);
        return (long) ((this.a.nextDouble() * (d2 - d)) + d);
    }
}
