package io.grpc.internal;

import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.s3h;
import com.oplus.aiunit.vision.yhm;
import io.grpc.Status;
import io.grpc.internal.z;
import io.grpc.internal.z.a;

/* loaded from: classes12.dex */
public final class z extends i58 {
    public static final fr0.c<b> e = fr0.c.a("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");
    public final kpc b;
    public final s3h c;
    public final yhm d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.this.refresh();
        }
    }

    public class b {
        public b() {
        }

        public void a(Status status) {
            if (status.p()) {
                z.this.c.reset();
            } else {
                z.this.c.a(z.this.new a());
            }
        }
    }

    public class c extends kpc.e {
        public kpc.e a;

        public c(kpc.e eVar) {
            this.a = eVar;
        }

        @Override // com.oplus.aiunit.vision.kpc.e, com.oplus.aiunit.vision.kpc.f
        public void b(Status status) {
            this.a.b(status);
            z.this.d.execute(new Runnable() { // from class: com.oplus.aiunit.vision.u3h
                @Override // java.lang.Runnable
                public final void run() {
                    z.c cVar = this.i;
                    io.grpc.internal.z.this.c.a(io.grpc.internal.z.this.new a());
                }
            });
        }

        @Override // com.oplus.aiunit.vision.kpc.e
        public void c(kpc.g gVar) {
            fr0 fr0VarB = gVar.b();
            fr0.c<b> cVar = z.e;
            if (fr0VarB.b(cVar) != null) {
                throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
            }
            this.a.c(gVar.e().d(gVar.b().d().d(cVar, z.this.new b()).a()).a());
        }

        @Override // com.oplus.aiunit.vision.kpc.e
        public Status d(kpc.g gVar) {
            Status statusD = this.a.d(gVar);
            if (statusD.p()) {
                z.this.c.reset();
                return statusD;
            }
            z.this.c.a(z.this.new a());
            return statusD;
        }
    }

    public z(kpc kpcVar, s3h s3hVar, yhm yhmVar) {
        super(kpcVar);
        this.b = kpcVar;
        this.c = s3hVar;
        this.d = yhmVar;
    }

    @Override // com.oplus.aiunit.vision.i58, com.oplus.aiunit.vision.kpc
    public void shutdown() {
        super.shutdown();
        this.c.reset();
    }

    @Override // com.oplus.aiunit.vision.i58, com.oplus.aiunit.vision.kpc
    public void start(kpc.e eVar) {
        super.start((kpc.e) new c(eVar));
    }
}
