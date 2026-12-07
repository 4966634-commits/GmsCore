package com.oplus.aiunit.vision;

import io.grpc.Status;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes12.dex */
public abstract class sp0 extends avh {
    public abstract dwa<Status> a(int i);

    @Override // com.oplus.aiunit.vision.avh
    @Deprecated
    public final Status checkAuthorization(int i) {
        try {
            return a(i).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return Status.f.q(e);
        } catch (CancellationException e2) {
            return Status.f.q(e2);
        } catch (ExecutionException e3) {
            return Status.l(e3);
        }
    }
}
