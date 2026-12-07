package io.grpc.internal;

import com.oplus.aiunit.vision.s3h;
import com.oplus.aiunit.vision.yhm;
import io.grpc.internal.a;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class b implements s3h {
    public static final Logger f = Logger.getLogger(b.class.getName());
    public final ScheduledExecutorService a;
    public final yhm b;
    public final a.InterfaceC0612a c;
    public a d;
    public yhm.d e;

    public b(a.InterfaceC0612a interfaceC0612a, ScheduledExecutorService scheduledExecutorService, yhm yhmVar) {
        this.c = interfaceC0612a;
        this.a = scheduledExecutorService;
        this.b = yhmVar;
    }

    public static /* synthetic */ void b(b bVar) {
        yhm.d dVar = bVar.e;
        if (dVar != null && dVar.b()) {
            bVar.e.a();
        }
        bVar.d = null;
    }

    @Override // com.oplus.aiunit.vision.s3h
    public void a(Runnable runnable) {
        this.b.e();
        if (this.d == null) {
            this.d = this.c.get();
        }
        yhm.d dVar = this.e;
        if (dVar == null || !dVar.b()) {
            long jA = this.d.a();
            this.e = this.b.c(runnable, jA, TimeUnit.NANOSECONDS, this.a);
            f.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jA));
        }
    }

    @Override // com.oplus.aiunit.vision.s3h
    public void reset() {
        this.b.e();
        this.b.execute(new Runnable() { // from class: com.oplus.aiunit.vision.a01
            @Override // java.lang.Runnable
            public final void run() {
                io.grpc.internal.b.b(this.i);
            }
        });
    }
}
