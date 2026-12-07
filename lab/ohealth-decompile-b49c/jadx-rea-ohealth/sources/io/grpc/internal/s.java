package io.grpc.internal;

import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.t93;
import io.grpc.Status;

/* loaded from: classes12.dex */
public interface s extends t93 {

    public interface a {
        void a(Status status);

        void b();

        default fr0 c(fr0 fr0Var) {
            return fr0Var;
        }

        void d();

        void e(boolean z);
    }

    Runnable d(a aVar);

    void e(Status status);

    void g(Status status);
}
